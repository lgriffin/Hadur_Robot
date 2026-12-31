"""Fit of extra readings on the span gun's own bank (GUN-64): what the enemy has seen of our own firing.

Needs dumps made with SpanDump's third argument (<robot>.<n>.aim beside <robot>.<n>.bin). The first space's fitted
readings are the start; the new readings are added to its recall and fitted on the robots outside --hold.
--score-held scores a saved table once on the held-out robots; without it they are never read.
"""
import os, sys, time, json, random, argparse, math
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import numpy as np
import spanfit
from spanfit import *

NEW = ["lastAim", "aim4", "lastMiss", "lastHit", "sinceHit", "hits10", "centre4"]
BASE = list(spanfit.NAMES)
spanfit.NAMES = BASE + NEW; NAMES = spanfit.NAMES


def load_ctx(path):
    d = load(path, aimed=False)
    a = np.fromfile(path, dtype=">f4").reshape(-1, spanfit.COLS).astype(np.float64)[:spanfit.MAXROWS]
    aim = np.fromfile(path[:-4] + ".aim", dtype=">f4").astype(np.float64)[:spanfit.MAXROWS]
    gf = a[:, 0].astype(np.int64) * 100000 + a[:, 1].astype(np.int64)
    gb = a[:, 0].astype(np.int64) * 100000 + a[:, 2].astype(np.int64)
    real = ~np.isnan(aim)
    aim = np.clip(np.nan_to_num(aim, nan=0.0, posinf=1.0, neginf=-1.0), -1.0, 1.0)
    ctx = np.zeros((len(a), len(NEW)), dtype=np.float32)
    ctx[:, 0] = ctx[:, 1] = ctx[:, 2] = ctx[:, 6] = 0.5; ctx[:, 4] = 1.0; ctx[:, 5] = 0.15
    if real.sum() > 0:
        # by fire time: where our bullets were aimed
        o = np.argsort(gf[real], kind="stable"); fk = gf[real][o]; fa = aim[real][o]
        n = np.searchsorted(fk, gf, side="left")          # bullets fired before this wave
        csum = np.concatenate([[0], np.cumsum(fa)])
        has = n > 0
        ctx[has, 0] = (fa[n[has] - 1] + 1) / 2
        m = np.minimum(n, 4)
        ctx[has, 1] = ((csum[n[has]] - csum[n[has] - m[has]]) / m[has] + 1) / 2
        # by break time: what came of them
        o = np.argsort(gb[real], kind="stable"); bk = gb[real][o]; ba = aim[real][o]
        lo = a[real, -2][o]; hi = a[real, -1][o]; ce = (lo + hi) / 2; ht = ((ba >= lo) & (ba <= hi)).astype(np.float64)
        n = np.searchsorted(bk, gf, side="right")         # bullets resolved by this wave's fire
        has = n > 0
        ctx[has, 2] = (np.clip(ba[n[has] - 1] - ce[n[has] - 1], -1, 1) + 1) / 2
        ctx[has, 3] = ht[n[has] - 1]
        hs = np.concatenate([[0], np.cumsum(ht)]); cs = np.concatenate([[0], np.cumsum(ce)])
        m = np.minimum(n, 10); ctx[has, 5] = (hs[n[has]] - hs[n[has] - m[has]]) / m[has]
        m = np.minimum(n, 4); ctx[has, 6] = ((cs[n[has]] - cs[n[has] - m[has]]) / m[has] + 1) / 2
        hk = bk[ht > 0]
        if len(hk):
            k = np.searchsorted(hk, gf, side="right"); hh = k > 0
            last = hk[np.maximum(k, 1) - 1]
            same = hh & (last // 100000 == gf // 100000)
            ctx[same, 4] = np.minimum(300, gf[same] - last[same]) / 300.0
    order = np.argsort(gb, kind="stable")
    d["R"] = torch.cat([d["R"], torch.from_numpy(ctx[order])], 1)
    return d


if __name__ == "__main__":
    ap = argparse.ArgumentParser()
    ap.add_argument("--dump", required=True); ap.add_argument("--tag", required=True); ap.add_argument("--out", default=".")
    ap.add_argument("--hold", type=int, default=8); ap.add_argument("--split", type=int, default=11); ap.add_argument("--dev", type=int, default=5)
    ap.add_argument("--new", default=",".join(NEW)); ap.add_argument("--gain", type=float, default=0.3); ap.add_argument("--freeze", type=int, default=1)
    ap.add_argument("--steps", type=int, default=1500); ap.add_argument("--lr", type=float, default=0.01); ap.add_argument("--tau", type=float, default=0.03)
    ap.add_argument("--batch", type=int, default=96); ap.add_argument("--seed", type=int, default=1); ap.add_argument("--score-held", default="")
    a = ap.parse_args()
    torch.set_num_threads(1); torch.manual_seed(a.seed); random.seed(a.seed)
    rb = robots(a.dump); names = sorted(rb); sh = names[:]; random.Random(a.split).shuffle(sh)
    held = sorted(sh[:a.hold]); fit = sorted(sh[a.hold:])
    own = Table.parse(bank_text(), "own")
    if a.score_held:
        t = Table.parse("\n".join(json.load(open(a.score_held))["lines"]), "own")
        data = {n: [load_ctx(p) for p in rb[n]] for n in held}
        A = score(data, own, held)[1]; B = score(data, t, held)[1]
        dd = [B[n] - A[n] for n in held]; m = sum(dd) / len(dd); se = math.sqrt(sum((x - m) ** 2 for x in dd) / (len(dd) - 1) / len(dd))
        for n in held: print("%-34s first %.2f new %.2f" % (n, A[n], B[n]))
        print("HELD first %.2f new %.2f diff %+.2f se %.2f, 95%% %+.2f..%+.2f (t 2.36), better on %d of %d" % (sum(A.values()) / len(A), sum(B.values()) / len(B), m, se, m - 2.36 * se, m + 2.36 * se, sum(x > 0 for x in dd), len(dd)))
        sys.exit(0)
    rs = random.Random(a.split + 100); fs = fit[:]; rs.shuffle(fs); dev = sorted(fs[:a.dev]); train = sorted(fs[a.dev:])
    data = {n: [load_ctx(p) for p in rb[n]] for n in fit}
    G = 101; grid = torch.linspace(-1, 1, G)
    for n in fit:
        for d in data[n]: d["cover"] = ((grid[None, :] >= d["low"][:, None]) & (grid[None, :] <= d["high"][:, None]))
    new = [n for n in a.new.split(",") if n]
    use = [u[0] for u in own.use] + new; idx = [NAMES.index(n) for n in use]; nb = len(own.use)
    g0 = [u[1] for u in own.use] + [a.gain] * len(new); s0 = [u[2] for u in own.use] + [0.1] * len(new); b0 = [u[3] for u in own.use] + [1.0] * len(new)
    lg = torch.tensor([math.log(max(g, 1e-4)) for g in g0], requires_grad=True)
    shr = torch.tensor([math.log(math.exp(max(s, 1e-3)) - 1) for s in s0], requires_grad=True)
    lb = torch.tensor([math.log(max(b, 1e-3)) for b in b0], requires_grad=True)
    opt = torch.optim.Adam([lg, shr, lb], lr=a.lr)
    zero_q = [i for i, n in enumerate(use) if n in ("virtuality", "hit", "met")]
    def table():
        g = lg.exp().tolist(); s = torch.nn.functional.softplus(shr).tolist(); b = lb.exp().tolist()
        return Table([(n, g[i], s[i], b[i]) for i, n in enumerate(use)], own.falloff, own.least, own.most, own.per)
    def place(X, query=False):
        if query and zero_q: X = X.clone(); X[:, zero_q] = 0
        return lg.exp() * torch.pow(1e-4 + torch.nn.functional.softplus(shr) + X, lb.exp())
    b_tr = score(data, own, train, qstep=3)[0]; b_dev = score(data, own, dev)[0]
    print(a.tag, "first space: train %.2f dev %.2f" % (b_tr, b_dev), flush=True)
    t0 = time.time(); best = (-1, None)
    for step in range(1, a.steps + 1):
        d = random.choice(data[random.choice(train)]); nq = len(d["q"])
        if nq < 50: continue
        sel = torch.randint(nq // 10, nq, (a.batch,)); qi = d["q"][sel]; hh = d["held"][sel]; nmax = int(hh.max())
        P = place(d["R"][:nmax, idx]); Q = place(d["R"][qi][:, idx], query=True)
        D = torch.cdist(Q, P, p=1).masked_fill(torch.arange(nmax)[None, :] >= hh[:, None], 1e9)
        K = min(own.most, nmax); dk, ik = torch.topk(D, K, dim=1, largest=False)
        want = torch.minimum(torch.clamp((hh.float() / own.per).floor().long(), own.least, own.most), hh)
        live = (torch.arange(K)[None, :] < want[:, None]) & (dk < 1e8)
        w = torch.exp(own.falloff * (dk - dk[:, :1].detach())) * live
        depth = (w[:, :, None] * d["cover"][ik].float()).sum(1) / (w.sum(1, keepdim=True) + 1e-9)
        hit = (torch.softmax(depth / a.tau, 1) * d["cover"][qi].float()).sum(1)
        opt.zero_grad(); (-hit.mean()).backward()
        if a.freeze:
            for p in (lg, shr, lb): p.grad[:nb] = 0
        opt.step()
        if step % 250 == 0 or step == a.steps:
            t = table(); mv = score(data, t, dev)[0]; mt = score(data, t, train, qstep=3)[0]
            print("%s step %d train %.2f (%+.2f) dev %.2f (%+.2f) t %.0f" % (a.tag, step, mt, mt - b_tr, mv, mv - b_dev, time.time() - t0), flush=True)
            if mv > best[0]:
                best = (mv, t); json.dump(dict(dev=mv, dev_first=b_dev, train=mt, train_first=b_tr, step=step, args=vars(a), lines=t.lines("own")), open(os.path.join(a.out, "%s.json" % a.tag), "w"), indent=1)
    print(a.tag, "best dev %.2f v first %.2f" % (best[0], b_dev)); print("\n".join(best[1].lines("own")[-len(new):]))
