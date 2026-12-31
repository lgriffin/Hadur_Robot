import os, sys, time, json, random, argparse, math
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from spanfit import *
ap = argparse.ArgumentParser()
ap.add_argument("--tag", required=True); ap.add_argument("--steps", type=int, default=3000)
ap.add_argument("--per", type=float, default=10.0); ap.add_argument("--most", type=int, default=100); ap.add_argument("--least", type=int, default=5)
ap.add_argument("--falloff", type=float, default=-4.0); ap.add_argument("--lr", type=float, default=0.03)
ap.add_argument("--tau", type=float, default=0.03); ap.add_argument("--l1", type=float, default=0.002)
ap.add_argument("--drop", default="power,hit,met"); ap.add_argument("--seed", type=int, default=1)
ap.add_argument("--split", type=int, default=7); ap.add_argument("--threads", type=int, default=1)
ap.add_argument("--dump", required=True); ap.add_argument("--robots", default=""); ap.add_argument("--hold", type=int, default=12); ap.add_argument("--base", default=""); ap.add_argument("--out", default="."); ap.add_argument("--init", default="even"); ap.add_argument("--batch", type=int, default=96)
a = ap.parse_args()
torch.set_num_threads(a.threads); torch.manual_seed(a.seed); random.seed(a.seed)
rb = robots(a.dump)
names = sorted(rb)
if a.robots:
    keep = set(l.strip() for l in open(a.robots) if l.strip())
    names = [n for n in names if n in keep]
    rb = {n: rb[n] for n in names}
rs = random.Random(a.split); sh = names[:]; rs.shuffle(sh)
val = sorted(sh[:a.hold]); train = sorted(sh[a.hold:])
data = {n: [load(p) for p in ps] for n, ps in rb.items()}
G = 101
grid = torch.linspace(-1, 1, G)
for n in names:
    for d in data[n]:
        d["qcover"] = ((grid[None, :] >= d["ql"][:, None]) & (grid[None, :] <= d["qh"][:, None]))
        d["cover"] = ((grid[None, :] >= d["low"][:, None]) & (grid[None, :] <= d["high"][:, None]))
drop = set(a.drop.split(",")) if a.drop else set()
use = [n for n in NAMES if n not in drop]
idx = [NAMES.index(n) for n in use]
txt = bank_text()
start = Table.parse(txt, "even")
if a.init == "even":
    st = {u[0]: u for u in start.use}
    g0 = [(st[n][1] if n in st else 0.05) * (-start.falloff / -a.falloff) for n in use]
else:
    g0 = [0.3 for n in use]
sh0 = [0.1] * len(use); b0 = [1.0] * len(use)
if a.init not in ("even", "flat"):
    # go on from a table of the bank: its gains (moved to this falloff), shifts and bends
    src = Table.parse(txt, a.init); st = {u[0]: u for u in src.use}
    g0 = [(st[n][1] if n in st else 0.1) * (src.falloff / a.falloff) for n in use]
    sh0 = [max(1e-3, st[n][2]) if n in st else 0.1 for n in use]; b0 = [st[n][3] if n in st else 1.0 for n in use]
lg = torch.tensor([math.log(max(g, 1e-3)) for g in g0], requires_grad=True)
shr = torch.tensor([math.log(math.expm1(x)) for x in sh0], requires_grad=True)
lb = torch.tensor([math.log(max(x, 1e-3)) for x in b0], requires_grad=True)
fo = torch.tensor(math.log(math.exp(-a.falloff) - 1) if -a.falloff < 20 else -a.falloff)
opt = torch.optim.Adam([lg, shr, lb], lr=a.lr)
zero_q = [i for i, n in enumerate(use) if n in ("virtuality", "hit", "met")]

def table():
    g = lg.exp().tolist(); s = torch.nn.functional.softplus(shr).tolist(); b = lb.exp().tolist()
    return Table([(n, g[i], s[i], b[i]) for i, n in enumerate(use)], -float(torch.nn.functional.softplus(fo)), a.least, a.most, a.per)

def place(X, query=False):
    if query and zero_q:
        X = X.clone(); X[:, zero_q] = 0
    return lg.exp() * torch.pow(1e-4 + torch.nn.functional.softplus(shr) + X, lb.exp())

for k in ('even', 'plain', 'own'):
    bt = Table.parse(txt, k)
    print(a.tag, 'baseline', k, 'train %.2f val %.2f' % (score(data, bt, train, qstep=6)[0], score(data, bt, val, qstep=2)[0]), flush=True)
# each robot one vote: sample robot then battle
t0 = time.time(); best = (-1, None); log = []
for step in range(1, a.steps + 1):
    d = random.choice(data[random.choice(train)])
    nq = len(d["q"])
    if nq < 50: continue
    sel = torch.randint(nq // 10, nq, (a.batch,))
    qi = d["q"][sel]; hh = d["held"][sel]
    nmax = int(hh.max())
    X = d["R"][:nmax, idx]
    P = place(X); Q = place(asked(d)[sel][:, idx], query=True)
    D = torch.cdist(Q, P, p=1)
    mask = torch.arange(nmax)[None, :] >= hh[:, None]
    D = D.masked_fill(mask, 1e9)
    K = min(a.most, nmax)
    dk, ik = torch.topk(D, K, dim=1, largest=False)
    want = torch.clamp((hh.float() / a.per).floor().long(), a.least, a.most)
    want = torch.minimum(want, hh)
    live = (torch.arange(K)[None, :] < want[:, None]) & (dk < 1e8)
    w = torch.exp(-torch.nn.functional.softplus(fo) * (dk - dk[:, :1].detach())) * live
    cov = d["cover"][ik].float()                       # B K G
    depth = (w[:, :, None] * cov).sum(1) / (w.sum(1, keepdim=True) + 1e-9)
    p = torch.softmax(depth / a.tau, 1)
    cq = d["qcover"][sel].float()
    hit = (p * cq).sum(1)
    loss = -hit.mean() + a.l1 * lg.exp().sum()
    opt.zero_grad(); loss.backward(); opt.step()
    log.append(float(hit.mean().detach()))
    if step % 500 == 0 or step == a.steps:
        t = table()
        mv, _ = score(data, t, val, qstep=2)
        mt, _ = score(data, t, train, qstep=6)
        print("%s step %d soft %.3f train %.2f val %.2f falloff %.2f t %.0f" % (a.tag, step, sum(log[-500:]) / len(log[-500:]), mt, mv, t.falloff, time.time() - t0), flush=True)
        if mv > best[0]:
            best = (mv, t)
            json.dump(dict(val=mv, train=mt, step=step, args=vars(a), lines=t.lines("own")), open(os.path.join(a.out, "%s.json" % a.tag), "w"), indent=1)
print(a.tag, "best val %.2f" % best[0])
print("\n".join(best[1].lines("own")))
