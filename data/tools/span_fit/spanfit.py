"""Replay scorer and fit for the span gun's bank, over wave dumps made by SpanDump."""
import glob, os, re, sys, math, json, random
import numpy as np
import torch

NAMES = ["power", "virtuality", "flight", "accel", "speed", "fullSpeed", "advance", "sinceTurn", "sinceBrake",
         "moved12", "moved20", "mirror", "reachAhead", "reachBehind", "stickAhead", "stickBehind",
         "headStickAhead", "headStickBehind", "stickAheadZero", "stickBehindZero", "shots", "hit", "met"]
NR = len(NAMES)
COLS = 5 + NR + 2
MAXROWS = 60000


def load(path, aimed=True):
    """A battle's waves; with `aimed`, each shot is asked for as the gun asks: a tick before it leaves, from `path`.q."""
    a = np.fromfile(path, dtype=">f4").reshape(-1, COLS).astype(np.float32)
    a = a[:MAXROWS]
    g_fire = a[:, 0].astype(np.int64) * 100000 + a[:, 1].astype(np.int64)
    g_break = a[:, 0].astype(np.int64) * 100000 + a[:, 2].astype(np.int64)
    firing = a[:, 3] > 0.5
    R = a[:, 5:5 + NR].copy()
    # shots so far in the battle when the wave left, as the gun counts them: by fire tick, not in the rows' order of passing
    R[:, 20] = np.searchsorted(np.sort(g_fire[firing]), g_fire, side="left") / 1000.0
    low, high = a[:, -2], a[:, -1]
    order = np.argsort(g_break, kind="stable")  # memory order = break order
    d = dict(R=torch.from_numpy(R[order]), aimed=aimed, low=torch.from_numpy(low[order].copy()), high=torch.from_numpy(high[order].copy()),
             gb=torch.from_numpy(g_break[order]), gf=torch.from_numpy(g_fire[order]), firing=torch.from_numpy(firing[order]))
    q = np.nonzero(firing[order])[0]
    d["q"] = torch.from_numpy(q)
    # points held when query j aims: those with break <= fire of j (sorted by break)
    d["held"] = torch.from_numpy(np.searchsorted(g_break[order], g_fire[order][q], side="right"))
    d["QR"], d["ql"], d["qh"] = None, d["low"][d["q"]], d["high"][d["q"]]
    if aimed:
        if not os.path.exists(path + ".q"):
            raise FileNotFoundError(path + ".q: made by SpanDump since 31 Dec; dump the battle again, or load with aimed=False")
        z = np.fromfile(path + ".q", dtype=">f4").reshape(-1, NR + 3).astype(np.float32)[:MAXROWS][order]
        q = np.nonzero(firing[order] & (z[:, -1] > 0.5))[0]
        d["q"] = torch.from_numpy(q)
        qr = z[q, :NR].copy()
        qr[:, 20] = R[order][q, 20]
        d["QR"], d["ql"], d["qh"] = torch.from_numpy(qr), torch.from_numpy(z[q, NR].copy()), torch.from_numpy(z[q, NR + 1].copy())
        d["held"] = torch.from_numpy(np.searchsorted(g_break[order], g_fire[order][q] - 1, side="right"))
    return d


def asked(d):
    """The readings each shot's aim asked with."""
    return d["R"][d["q"]] if d["QR"] is None else d["QR"]


def robots(dump_dir):
    out = {}
    for p in sorted(glob.glob(os.path.join(dump_dir, "*.bin"))):
        name = os.path.basename(p).rsplit(".", 2)[0]
        out.setdefault(name, []).append(p)
    return out


class Table:
    """One space: readings with gain/shift/bend, falloff, near least/most, per."""
    def __init__(self, use, falloff, least, most, per):
        self.use = use  # list of (name, gain, shift, bend)
        self.falloff, self.least, self.most, self.per = falloff, least, most, per

    @staticmethod
    def parse(text, space):
        use = []
        t = None
        for line in text.splitlines():
            w = line.split()
            if not w or w[0].startswith("#"):
                continue
            if w[0] == "space" and w[1] == space:
                kv = {w[i]: w[i + 1:] for i in range(2, len(w)) if w[i] in ("falloff", "near", "per", "cap")}
                t = (float(kv["falloff"][0]), int(kv["near"][0]), int(kv["near"][1]), float(kv["per"][0]))
            if w[0] == "use" and w[1] == space:
                use.append((w[2], float(w[3]), float(w[4]), float(w[5])))
        return Table(use, *t)

    def lines(self, space):
        out = ["space %s falloff %.4f near %d %d per %.1f cap 50000" % (space, self.falloff, self.least, self.most, self.per)]
        for n, g, s, b in self.use:
            out.append("use %s %s %.4f %.4f %.4f" % (space, n, g, s, b))
        return out

    def place(self, R, query=False):
        idx = [NAMES.index(u[0]) for u in self.use]
        X = R[:, idx]
        if query:
            X = X.clone()
            for c, u in enumerate(self.use):
                if u[0] in ("virtuality", "hit", "met"):
                    X[:, c] = 0
        g = torch.tensor([u[1] for u in self.use]); s = torch.tensor([u[2] for u in self.use]); b = torch.tensor([u[3] for u in self.use])
        return g * torch.pow(1e-4 + s + X, b)


def best_gf(frm, to, w):
    """Exact SpanShape.best for a batch: frm,to,w are B x K; w=0 entries must have frm=to=2."""
    B, K = frm.shape
    ends = torch.cat([frm, to], 1)
    sw = torch.cat([w, -w], 1)
    v, o = torch.sort(ends, dim=1, stable=True)
    run = torch.cumsum(torch.gather(sw, 1, o), 1)
    total = w.sum(1, keepdim=True)
    depth = torch.clamp(run, min=0) / total
    depth = depth[:, :-1]
    width = v[:, 1:] - v[:, :-1]
    top = depth.max(1, keepdim=True).values
    cand = depth >= top - 1e-6
    wsel = torch.where(cand, width, torch.full_like(width, -1))
    at = wsel.argmax(1, keepdim=True)
    return ((torch.gather(v, 1, at) + torch.gather(v, 1, at + 1)) / 2).squeeze(1)


@torch.no_grad()
def score_battle(d, table, chunk=256, qstep=1):
    """Hits and shots of the table's aim on a battle's real-shot waves."""
    P = table.place(d["R"])
    q = d["q"][::qstep]; held = d["held"][::qstep]
    Q = table.place(asked(d)[::qstep], query=True)
    low, high = d["low"], d["high"]
    ql, qh = d["ql"][::qstep], d["qh"][::qstep]
    hits = 0
    N = P.shape[0]
    for s in range(0, len(q), chunk):
        qq = Q[s:s + chunk]; hh = held[s:s + chunk]; qi = q[s:s + chunk]
        nmax = int(hh.max())
        gf = torch.zeros(len(qi))
        if nmax > 0:
            D = torch.cdist(qq, P[:nmax], p=1)
            mask = torch.arange(nmax)[None, :] >= hh[:, None]
            D = D.masked_fill(mask, float("inf"))
            K = min(table.most, nmax)
            dk, ik = torch.topk(D, K, dim=1, largest=False)
            want = torch.clamp((hh.float() / table.per).floor().long(), table.least, table.most)
            want = torch.minimum(want, hh)
            live = (torch.arange(K)[None, :] < want[:, None]) & torch.isfinite(dk)
            w = torch.exp(table.falloff * (dk - dk[:, :1])) * live
            w = torch.nan_to_num(w, nan=0.0)
            frm = torch.where(live, low[ik], torch.full_like(dk, 2.0))
            to = torch.where(live, high[ik], torch.full_like(dk, 2.0))
            ok = hh > 0
            if ok.any():
                gf[ok] = best_gf(frm[ok], to[ok], w[ok])
        hits += int(((gf >= ql[s:s + chunk]) & (gf <= qh[s:s + chunk])).sum())
    return hits, len(q)


def score(data, table, names, qstep=1):
    """Per robot hit rate, mean over robots (each robot one vote)."""
    per = {}
    for n in names:
        h = s = 0
        for d in data[n]:
            a, b = score_battle(d, table, qstep=qstep)
            h += a; s += b
        per[n] = 100.0 * h / max(1, s)
    return sum(per.values()) / len(per), per


def bank_text():
    src = open(os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "..", "..", "hadur-core/src/main/java/hadur117/core/gun/SpanBankText.java")).read()
    lines = re.findall(r'"((?:space|use|pick) [^"]*)"', src)
    return "\n".join(lines)
