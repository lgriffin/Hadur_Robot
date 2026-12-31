"""Replay of a small net that learns during the battle, beside the span gun's own bank (GUN-64), over SpanDump wave dumps."""
import os, sys, json, random, math, time, argparse
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from spanfit import *
torch.set_num_threads(1)
ap = argparse.ArgumentParser()
ap.add_argument('--dump', required=True); ap.add_argument('--hold', type=int, default=8); ap.add_argument('--split', type=int, default=11)
ap.add_argument('--set', default='train'); ap.add_argument('--n', type=int, default=0); ap.add_argument('--hid', type=int, default=32)
ap.add_argument('--bins', type=int, default=61); ap.add_argument('--lr', type=float, default=0.01); ap.add_argument('--rep', type=int, default=64)
ap.add_argument('--steps', type=int, default=1); ap.add_argument('--fw', type=float, default=1.0); ap.add_argument('--recent', type=float, default=0.0)
ap.add_argument('--layers', type=int, default=1); ap.add_argument('--win', type=int, default=60); ap.add_argument('--tag', default='x'); ap.add_argument('--seed', type=int, default=1)
a = ap.parse_args()
rb = robots(a.dump); names = sorted(rb); sh = names[:]; random.Random(a.split).shuffle(sh)
val = sorted(sh[:a.hold]); train = sorted(sh[a.hold:])
use = val if a.set == 'val' else train
if a.n: use = use[:a.n]
own = Table.parse(bank_text(), 'own')
centers = torch.linspace(-1, 1, a.bins)

def span_hits(d, table, chunk=256):
    P = table.place(d["R"]); q = d["q"]; held = d["held"]; Q = table.place(asked(d), query=True)
    low, high = d["low"], d["high"]; out = []
    for s in range(0, len(q), chunk):
        qq = Q[s:s + chunk]; hh = held[s:s + chunk]; qi = q[s:s + chunk]; nmax = int(hh.max()); gf = torch.zeros(len(qi))
        if nmax > 0:
            D = torch.cdist(qq, P[:nmax], p=1); D = D.masked_fill(torch.arange(nmax)[None, :] >= hh[:, None], float("inf"))
            K = min(table.most, nmax); dk, ik = torch.topk(D, K, dim=1, largest=False)
            want = torch.minimum(torch.clamp((hh.float() / table.per).floor().long(), table.least, table.most), hh)
            live = (torch.arange(K)[None, :] < want[:, None]) & torch.isfinite(dk)
            w = torch.nan_to_num(torch.exp(table.falloff * (dk - dk[:, :1])) * live, nan=0.0)
            frm = torch.where(live, low[ik], torch.full_like(dk, 2.0)); to = torch.where(live, high[ik], torch.full_like(dk, 2.0))
            ok = hh > 0
            if ok.any(): gf[ok] = best_gf(frm[ok], to[ok], w[ok])
        out.append((gf >= d["ql"][s:s + chunk]) & (gf <= d["qh"][s:s + chunk]))
    return torch.cat(out)

def net_hits(d, seed):
    torch.manual_seed(seed)
    R = d["R"]; low, high = d["low"], d["high"]; q = d["q"]; held = d["held"]; firing = d["firing"]
    X = R
    dims = [X.shape[1]] + [a.hid] * a.layers + [a.bins]
    Ws = []
    for i in range(len(dims) - 1):
        Ws.append((torch.randn(dims[i], dims[i + 1]) / math.sqrt(dims[i])).requires_grad_()); Ws.append(torch.zeros(dims[i + 1], requires_grad=True))
    opt = torch.optim.Adam(Ws, lr=a.lr)
    def fwd(x):
        for i in range(0, len(Ws) - 2, 2): x = torch.tanh(x @ Ws[i] + Ws[i + 1])
        return x @ Ws[-2] + Ws[-1]
    cover = ((centers[None, :] >= low[:, None]) & (centers[None, :] <= high[:, None])).float()
    wt = 1.0 + (a.fw - 1.0) * firing.float()
    hits = torch.zeros(len(q), dtype=torch.bool); prev = 0; tt = 0.0
    # in the order the shots were fired, so the waves known only grow; a shot's own outcome readings are not known as it aims
    XQ = asked(d).clone(); XQ[:, [NAMES.index('hit'), NAMES.index('met')]] = 0
    for j in torch.argsort(d["gf"][q], stable=True).tolist():
        h = int(held[j])
        if h > prev:
            t0 = time.perf_counter()
            for s in range(a.steps):
                new = torch.arange(prev, h) if s == 0 else torch.empty(0, dtype=torch.long)
                if len(new) > 256: new = new[-256:]
                lo = int(h * a.recent) if a.recent > 0 else 0
                rep = torch.randint(lo, h, (a.rep,))
                idx = torch.cat([new, rep])
                loss = (torch.nn.functional.binary_cross_entropy_with_logits(fwd(X[idx]), cover[idx], reduction='none').mean(1) * wt[idx]).mean()
                opt.zero_grad(); loss.backward(); opt.step()
            tt += time.perf_counter() - t0; prev = h
        with torch.no_grad():
            out = fwd(XQ[j][None, :])[0]
            gf = centers[int(out.argmax())]
        hits[j] = (gf >= d["ql"][j]) & (gf <= d["qh"][j])
    return hits, tt / max(1, len(q))

def choose(d, A, B, win):
    """Fire A (span) unless B's hits over the last `win` resolved shots beat A's."""
    q = d["q"]; gb = d["gb"][q]; gf = d["gf"][q]; out = torch.zeros(len(q), dtype=torch.bool); order = torch.argsort(gb)
    res = [];  k = 0; early = 1 if d["aimed"] else 0  # the aim is taken a tick before the shot leaves
    for j in torch.argsort(gf, stable=True).tolist():
        while k < len(order) and gb[order[k]] <= gf[j] - early: res.append(int(order[k])); k += 1
        r = res[-win:] if win else res
        sa = sum(int(A[i]) for i in r); sb = sum(int(B[i]) for i in r)
        out[j] = B[j] if sb > sa else A[j]
    return out

rows = []
for n in use:
    hs = hn = hc = sh_ = 0; ms = 0
    for bi, p in enumerate(rb[n]):
        d = load(p)
        if not len(d["q"]): continue
        A = span_hits(d, own); B, ms1 = net_hits(d, a.seed + bi); C = choose(d, A, B, a.win)
        hs += int(A.sum()); hn += int(B.sum()); hc += int(C.sum()); sh_ += len(A); ms = max(ms, ms1 * 1000)
    if not sh_: continue
    rows.append((n, 100 * hs / sh_, 100 * hn / sh_, 100 * hc / sh_, ms)); print(a.tag, '%-34s span %.2f net %.2f chosen %.2f  ms/shot %.3f' % rows[-1], flush=True)
def stat(i):
    dd = [r[i] - r[1] for r in rows]; m = sum(dd) / len(dd); se = math.sqrt(sum((x - m) ** 2 for x in dd) / max(1, len(dd) - 1) / len(dd)); return m, se
print(a.tag, vars(a)); print(a.tag, 'MEAN span %.2f net %.2f chosen %.2f | net-span %+.2f se %.2f | chosen-span %+.2f se %.2f' % (sum(r[1] for r in rows) / len(rows), sum(r[2] for r in rows) / len(rows), sum(r[3] for r in rows) / len(rows), *stat(2), *stat(3)))
