"""Fits a starting memory for the span gun (GUN-67) from SpanDump files of one opponent and writes SpanStarts.java.

    python3 start_fit.py --out SpanStarts.java 1 "NAME" DUMP_DIR [2 "OTHER" DUMP_DIR ...] [--hold SUBSTRING]

--hold keeps the battles whose file name holds SUBSTRING out of every fit and prints their score; use it before a table
is trusted, and never score a table on a battle it was fitted on. Give every table the file should hold: it is
written whole. Labels: 1 at each guess factor inside the shot's own span. Needs numpy and torch (CPU)."""
import glob
import os
import sys

import numpy as np
import torch

import spanfit as sf

sf.MAXROWS = 10 ** 9
G = np.linspace(-1, 1, 101)
USE = [0] + list(range(2, 20))  # every reading but virtuality, shots, hit and met
CH=''.join(chr(c) for c in range(35,127) if c!=92)   # 91 signs, no quote and no backslash
MID=45
def data(path):
    z=np.fromfile(path+'.q',dtype='>f4').reshape(-1,sf.NR+3).astype(np.float32); r=np.fromfile(path,dtype='>f4').reshape(-1,sf.COLS)[:,0]; k=z[:,-1]>.5
    return z[k][:,USE],z[k,sf.NR],z[k,sf.NR+1],r[k].astype(int)
def fit(D,hid=(96,96),ep=8,seed=1,lr=2e-3,bs_=512):
    torch.manual_seed(seed); X=np.concatenate([d[0] for d in D]); lo=torch.tensor(np.concatenate([d[1] for d in D])); hi=torch.tensor(np.concatenate([d[2] for d in D]))
    m,s=X.mean(0),X.std(0)+1e-6; X=torch.tensor(np.clip((X-m)/s,-5,5).astype(np.float32)); Gt=torch.tensor(G,dtype=torch.float32)
    L=torch.nn; w=[len(USE),*hid,101]; ls=[]
    for a,b in zip(w,w[1:]): ls+=[L.Linear(a,b),L.ReLU()]
    net=L.Sequential(*ls[:-1]); nb=(len(X)+bs_-1)//bs_; o=torch.optim.AdamW(net.parameters(),lr,weight_decay=1e-2); sch=torch.optim.lr_scheduler.OneCycleLR(o,lr*2,total_steps=nb*ep+1)
    for e in range(ep):
        p=torch.randperm(len(X))
        for i in range(0,len(p),bs_):
            q=p[i:i+bs_]; Y=((lo[q][:,None]<=Gt+.005)&(hi[q][:,None]>=Gt-.005)).float(); l=L.functional.binary_cross_entropy_with_logits(net(X[q]),Y); o.zero_grad(); l.backward(); o.step(); sch.step()
    return [(p.weight.detach().numpy(),p.bias.detach().numpy()) for p in net if hasattr(p,'weight')],m,s
def rounded(M):
    W,m,s=M; out=[]
    for w,b in W:
        a=np.concatenate([w,b[:,None]],1); f=np.abs(a).max(1)/MID; f=np.array([float('%.4g'%x) for x in f]); out.append((np.rint(a/f[:,None]).clip(-MID,MID).astype(int),f))
    return out,np.array([float('%.5g'%x) for x in m]),np.array([float('%.5g'%x) for x in s])
def score(R,Q):
    L,m,s=R; x=np.clip((Q-m)/s,-5,5)
    for i,(k,f) in enumerate(L):
        x=x@(k[:,:-1]*f[:,None]).T+k[:,-1]*f
        if i+1<len(L): x=np.maximum(x,0)
    return x
def text(R):
    L,m,s=R; o=['reads '+' '.join('%s %r %r'%(sf.NAMES[u],float(a),float(b)) for u,a,b in zip(USE,m,s))]
    for i,(k,f) in enumerate(L): o+=['row %d %r %s'%(i,float(g),''.join(CH[v+MID] for v in r)) for r,g in zip(k,f)]
    return o
def hit(S,d,k): g=G[S.argmax(1)]; return 100*((g>=d[1])&(g<=d[2]))[k].mean()
def java(tables,path):
    o=['package hadur117.core.gun;','','/**',' * GUN-67: the span gun\'s starting memories ({@link SpanStart}), by number. Every number in them was fitted by',' * {@code data/tools/span_fit/start_fit.py} on our own recorded battles against the opponent named beside it.',' */','final class SpanStarts {','','    private SpanStarts() { }','',
     '    /**','     * A starting memory.','     *','     * @param table its number, 0 for none','     * @return the memory, or null for 0 and for a number with no table','     */','    static SpanStart open(int table) {','        switch (table) {']
    for n,(who,t) in tables.items(): o+=['            case %d: return SpanStart.parse(TABLE_%d);'%(n,n)]
    o+=['            default: return null;','        }','    }']
    for n,(who,t) in tables.items():
        o+=['','    /** %s. */'%who,'    private static final String[] TABLE_%d = {'%n]+['        "%s",'%l for l in t]+['    };']
    open(path,'w').write('\n'.join(o+['}','']))


if __name__ == "__main__":
    args = sys.argv[1:]
    opt = {}
    for key in ("--out", "--hold"):
        if key in args:
            i = args.index(key); opt[key] = args[i + 1]; del args[i:i + 2]
    tables = {}
    for n, who, folder in zip(args[::3], args[1::3], args[2::3]):
        paths = sorted(glob.glob(os.path.join(folder, "*.bin")))
        held = [p for p in paths if "--hold" in opt and opt["--hold"] in os.path.basename(p)]
        D = [data(p) for p in paths if p not in held]
        R = rounded(fit(D))
        shots = sum(len(d[0]) for d in D)
        print(n, who, len(D), "battles", shots, "shots")
        for p in held:
            d = data(p)
            print("  held out", os.path.basename(p), "rounds 5 on %.2f%%" % hit(score(R, d[0]), d, d[3] >= 5))
        tables[int(n)] = ("%s: %d battles, %d shots" % (who, len(D), shots), text(R))
    if "--out" in opt:
        java(tables, opt["--out"])
