/*
 * Hadak comparison simulation. Three exact k-nearest-neighbour engines on the same samples:
 *   tree   a textbook bucketed kd-tree, filled one sample at a time (Bentley 1975; Friedman, Bentley and Finkel 1977)
 *   scan   a column store scanned whole, axis by axis, with a bounded heap for the k best (what Hadak does with no directory)
 *   block  blocks of nearby samples with a box each, opened nearest first and passed by when the box cannot hold
 *          a closer one (Roussopoulos et al 1995; Moerkotte 1998; what Hadak's directory does)
 * These are JavaScript models of the methods, not the robot's Java. Counts are exact for the model; times are this browser's.
 * The tree here is a generic textbook tree. It is not the library Hadur used before and holds none of its code.
 */
(function (root) {
  "use strict";

  function rng(seed) {
    var a = seed >>> 0;
    return function () {
      a = (a + 0x6D2B79F5) >>> 0;
      var t = a;
      t = Math.imul(t ^ (t >>> 15), t | 1);
      t ^= t + Math.imul(t ^ (t >>> 7), t | 61);
      return ((t ^ (t >>> 14)) >>> 0) / 4294967296;
    };
  }
  function gauss(r) {
    var u = 1 - r(), v = r();
    return Math.sqrt(-2 * Math.log(u)) * Math.cos(2 * Math.PI * v);
  }

  /** Samples shaped like a robot's: a third of the axes spread out, a third clumped on a few values, a third drifting. */
  function makeData(n, dims, shape, seed) {
    var r = rng(seed), x = [];
    for (var i = 0; i < n; i++) {
      var p = new Float64Array(dims);
      for (var a = 0; a < dims; a++) {
        if (shape === "uniform") p[a] = r();
        else if (shape === "clumped") p[a] = Math.floor(r() * 5) * 0.25 + r() * 0.02;
        else if (shape === "robot") {
          var m = a % 3;
          if (m === 0) p[a] = r();
          else if (m === 1) p[a] = Math.floor(r() * 5) * 0.25 + r() * 0.02;
          else p[a] = Math.min(1, Math.max(0, (i % 500) / 500 + gauss(r) * 0.1));
        } else p[a] = Math.min(1, Math.max(0, 0.5 + gauss(r) * 0.15));
      }
      x.push(p);
    }
    return x;
  }

  /** Max-heap of the k smallest (distance, index) seen so far. */
  function Heap(k) {
    this.k = k; this.d = new Float64Array(k); this.i = new Int32Array(k); this.n = 0;
  }
  Heap.prototype.reset = function () { this.n = 0; };
  Heap.prototype.bound = function () { return this.n < this.k ? Infinity : this.d[0]; };
  Heap.prototype.push = function (d, id) {
    var H = this.d, I = this.i, n;
    if (this.n < this.k) {
      n = this.n++;
      while (n > 0) {
        var p = (n - 1) >> 1;
        if (H[p] >= d) break;
        H[n] = H[p]; I[n] = I[p]; n = p;
      }
      H[n] = d; I[n] = id;
    } else if (d < H[0]) {
      n = 0;
      var half = this.n >> 1;
      while (n < half) {
        var c = 2 * n + 1;
        if (c + 1 < this.n && H[c + 1] > H[c]) c++;
        if (H[c] <= d) break;
        H[n] = H[c]; I[n] = I[c]; n = c;
      }
      H[n] = d; I[n] = id;
    }
  };
  Heap.prototype.sorted = function () {
    var out = [];
    for (var j = 0; j < this.n; j++) out.push(this.d[j]);
    return out.sort(function (a, b) { return a - b; });
  };

  function dist2(p, q, s, dims) {
    var t = 0;
    for (var a = 0; a < dims; a++) { var e = s[a] * (q[a] - p[a]); t += e * e; }
    return t;
  }

  /* ---------- tree: bucketed kd-tree, one insert at a time ---------- */
  function Tree(dims, bucket) {
    this.dims = dims; this.bucket = bucket || 24; this.root = this.node(); this.nodes = 1;
  }
  Tree.prototype.node = function () {
    var lo = new Float64Array(this.dims).fill(Infinity), hi = new Float64Array(this.dims).fill(-Infinity);
    return { lo: lo, hi: hi, pts: [], ids: [], axis: -1, cut: 0, l: null, r: null };
  };
  Tree.prototype.add = function (p, id) {
    var n = this.root, d = this.dims;
    for (;;) {
      for (var a = 0; a < d; a++) { if (p[a] < n.lo[a]) n.lo[a] = p[a]; if (p[a] > n.hi[a]) n.hi[a] = p[a]; }
      if (n.axis < 0) break;
      n = p[n.axis] < n.cut ? n.l : n.r;
    }
    n.pts.push(p); n.ids.push(id);
    if (n.pts.length > this.bucket) this.split(n);
  };
  Tree.prototype.split = function (n) {
    var d = this.dims, best = -1, w = 0;
    for (var a = 0; a < d; a++) if (n.hi[a] - n.lo[a] > w) { w = n.hi[a] - n.lo[a]; best = a; }
    if (best < 0) return;                         // every sample identical: keep the bucket
    var cut = (n.lo[best] + n.hi[best]) / 2, L = this.node(), R = this.node();
    for (var i = 0; i < n.pts.length; i++) {
      var t = n.pts[i][best] < cut ? L : R;
      t.pts.push(n.pts[i]); t.ids.push(n.ids[i]);
      for (var a2 = 0; a2 < d; a2++) {
        if (n.pts[i][a2] < t.lo[a2]) t.lo[a2] = n.pts[i][a2];
        if (n.pts[i][a2] > t.hi[a2]) t.hi[a2] = n.pts[i][a2];
      }
    }
    n.axis = best; n.cut = cut; n.l = L; n.r = R; n.pts = []; n.ids = []; this.nodes += 2;
  };
  function boxDist2(lo, hi, q, s, dims) {
    var t = 0;
    for (var a = 0; a < dims; a++) {
      var e = q[a] < lo[a] ? lo[a] - q[a] : (q[a] > hi[a] ? q[a] - hi[a] : 0);
      e *= s[a]; t += e * e;
    }
    return t;
  }
  Tree.prototype.search = function (q, s, heap, st, touched) {
    var self = this;
    (function go(n) {
      if (!n.lo || (n.axis < 0 && n.pts.length === 0)) return;
      st.nodes++;
      if (boxDist2(n.lo, n.hi, q, s, self.dims) > heap.bound()) return;
      if (n.axis < 0) {
        for (var i = 0; i < n.pts.length; i++) {
          st.points++;
          heap.push(dist2(n.pts[i], q, s, self.dims), n.ids[i]);
          if (touched) touched[n.ids[i]] = 1;
        }
        return;
      }
      var near = q[n.axis] < n.cut ? n.l : n.r, far = near === n.l ? n.r : n.l;
      go(near); go(far);
    })(this.root);
  };

  /* ---------- scan: column store, whole ---------- */
  function Scan(dims) { this.dims = dims; this.cols = []; this.n = 0; this.acc = new Float64Array(16); for (var a = 0; a < dims; a++) this.cols.push(new Float64Array(16)); }
  Scan.prototype.add = function (p) {
    if (this.n === this.acc.length) {
      var m = this.n * 2;
      for (var a = 0; a < this.dims; a++) { var c = new Float64Array(m); c.set(this.cols[a]); this.cols[a] = c; }
      this.acc = new Float64Array(m);
    }
    for (var b = 0; b < this.dims; b++) this.cols[b][this.n] = p[b];
    this.n++;
  };
  Scan.prototype.search = function (q, s, heap, st, touched) {
    var n = this.n, acc = this.acc, a, i;
    for (i = 0; i < n; i++) acc[i] = 0;
    for (a = 0; a < this.dims; a++) {
      var col = this.cols[a], qa = q[a], sa = s[a];
      for (i = 0; i < n; i++) { var t = sa * (qa - col[i]); acc[i] += t * t; }
    }
    for (i = 0; i < n; i++) { heap.push(acc[i], i); if (touched) touched[i] = 1; }
    st.points += n; st.nodes += 1;
  };

  /* ---------- block: boxes around blocks of nearby samples ---------- */
  function Block(dims, leaf) { this.dims = dims; this.leaf = leaf || 32; this.pts = []; this.blocks = null; }
  Block.prototype.add = function (p) { this.pts.push(p); this.blocks = null; };
  Block.prototype.build = function () {
    var d = this.dims, leaf = this.leaf, out = [], pts = this.pts, ids = pts.map(function (_, i) { return i; });
    (function cut(idx) {
      var lo = new Float64Array(d).fill(Infinity), hi = new Float64Array(d).fill(-Infinity), i, a;
      for (i = 0; i < idx.length; i++) for (a = 0; a < d; a++) {
        var v = pts[idx[i]][a]; if (v < lo[a]) lo[a] = v; if (v > hi[a]) hi[a] = v;
      }
      var best = 0, w = -1;
      for (a = 0; a < d; a++) if (hi[a] - lo[a] > w) { w = hi[a] - lo[a]; best = a; }
      if (idx.length <= leaf || w <= 0) { out.push({ lo: lo, hi: hi, idx: idx }); return; }
      idx.sort(function (x, y) { return pts[x][best] - pts[y][best]; });
      var h = idx.length >> 1;
      cut(idx.slice(0, h)); cut(idx.slice(h));
    })(ids);
    this.blocks = out;
  };
  Block.prototype.search = function (q, s, heap, st, touched) {
    if (!this.blocks) this.build();
    var bl = this.blocks, order = new Array(bl.length), d = this.dims, i, j;
    for (i = 0; i < bl.length; i++) order[i] = { b: bl[i], lb: boxDist2(bl[i].lo, bl[i].hi, q, s, d) };
    order.sort(function (x, y) { return x.lb - y.lb; });
    st.nodes += bl.length;                        // every box is priced once
    for (i = 0; i < order.length; i++) {
      if (order[i].lb > heap.bound()) break;      // strictly more: ties still open, so the answer is the scan's
      var idx = order[i].b.idx;
      for (j = 0; j < idx.length; j++) {
        st.points++;
        heap.push(dist2(this.pts[idx[j]], q, s, d), idx[j]);
        if (touched) touched[idx[j]] = 1;
      }
    }
  };

  var ENGINES = [
    { key: "tree", label: "Tree (textbook kd-tree)", make: function (d) { return new Tree(d, 24); } },
    { key: "scan", label: "Scan (column store, whole)", make: function (d) { return new Scan(d); } },
    { key: "block", label: "Blocks (Hadak directory model)", make: function (d) { return new Block(d, 32); } }
  ];

  function run(opts) {
    var data = makeData(opts.n, opts.dims, opts.shape, opts.seed || 1);
    var qs = makeData(opts.queries, opts.dims, opts.shape, (opts.seed || 1) + 7919);
    var s = new Float64Array(opts.dims).fill(1), res = {}, answers = {}, k = Math.min(opts.k, opts.n);
    ENGINES.forEach(function (E) {
      var eng = E.make(opts.dims), t0 = now(), i;
      for (i = 0; i < data.length; i++) eng.add(data[i], i);
      if (eng.build) eng.build();
      var buildMs = now() - t0, heap = new Heap(k), st = { nodes: 0, points: 0 }, ans = [];
      for (i = 0; i < qs.length; i++) { heap.reset(); eng.search(qs[i], s, heap, st, null); ans.push(heap.sorted()); }
      var best = Infinity;
      for (var rep = 0; rep < (opts.reps || 3); rep++) {
        var t1 = now();
        for (i = 0; i < qs.length; i++) { heap.reset(); eng.search(qs[i], s, heap, { nodes: 0, points: 0 }, null); }
        best = Math.min(best, (now() - t1) / qs.length);
      }
      res[E.key] = { label: E.label, buildMs: buildMs, msPerQuery: best,
        pointsPerQuery: st.points / qs.length, nodesPerQuery: st.nodes / qs.length,
        shareOfSamples: st.points / qs.length / opts.n };
      answers[E.key] = ans;
    });
    var agree = true, worst = 0;
    for (var qi = 0; qi < qs.length; qi++) ENGINES.forEach(function (E) {
      var a = answers.scan[qi], b = answers[E.key][qi];
      if (a.length !== b.length) agree = false;
      for (var j = 0; j < a.length; j++) { var e = Math.abs(a[j] - b[j]); if (e > worst) worst = e; if (e > 1e-9) agree = false; }
    });
    return { results: res, agree: agree, worstDiff: worst, data: data, queries: qs, k: k };
  }
  function now() { return (typeof performance !== "undefined" ? performance : Date).now(); }

  /** One query, with which samples each engine looked at. */
  function oneQuery(opts, q) {
    var data = makeData(opts.n, opts.dims, opts.shape, opts.seed || 1), s = new Float64Array(opts.dims).fill(1), out = {};
    var k = Math.min(opts.k, opts.n);
    ENGINES.forEach(function (E) {
      var eng = E.make(opts.dims); for (var i = 0; i < data.length; i++) eng.add(data[i], i);
      var heap = new Heap(k), st = { nodes: 0, points: 0 }, t = new Uint8Array(data.length);
      eng.search(q, s, heap, st, t);
      out[E.key] = { touched: t, points: st.points, nodes: st.nodes, ids: Array.prototype.slice.call(heap.i, 0, heap.n) };
    });
    return { data: data, engines: out };
  }

  var api = { makeData: makeData, run: run, oneQuery: oneQuery, ENGINES: ENGINES, rng: rng };
  if (typeof module !== "undefined" && module.exports) module.exports = api; else root.HadakSim = api;
})(typeof window !== "undefined" ? window : this);
