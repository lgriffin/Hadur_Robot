(function () {
  "use strict";
  var $ = function (id) { return document.getElementById(id); };
  var KEYS = ["tree", "scan", "block"], last = null;

  function opts() {
    return { n: +$("n").value, dims: +$("d").value, k: +$("k").value, shape: $("shape").value, queries: +$("q").value, seed: 3, reps: 3 };
  }
  function fmt(x, d) { return x.toLocaleString(undefined, { maximumFractionDigits: d, minimumFractionDigits: d }); }

  $("preset").addEventListener("change", function () {
    var v = $("preset").value;
    if (v === "custom") return;
    var p = v.split(",");
    $("n").value = p[0]; $("d").value = p[1]; $("k").value = p[2];
  });
  ["n", "d", "k"].forEach(function (id) { $(id).addEventListener("input", function () { $("preset").value = "custom"; }); });

  function draw(o, q) {
    var one = HadakSim.oneQuery(o, q);
    KEYS.forEach(function (key) {
      var cv = $("c-" + key), g = cv.getContext("2d"), e = one.engines[key], W = cv.width;
      g.clearRect(0, 0, W, W);
      g.fillStyle = "rgba(128,128,128,0.10)"; g.fillRect(0, 0, W, W);
      var ax = 0, ay = o.dims > 2 ? 2 : 1, i, x, y;
      for (i = 0; i < one.data.length; i++) {
        x = one.data[i][ax] * (W - 8) + 4; y = (1 - one.data[i][ay]) * (W - 8) + 4;
        g.fillStyle = e.touched[i] ? "rgba(30,30,30,0.85)" : "rgba(150,150,150,0.35)";
        g.fillRect(x - 1, y - 1, 2, 2);
      }
      g.strokeStyle = "#2a7"; g.lineWidth = 1;
      e.ids.forEach(function (id) {
        g.beginPath(); g.arc(one.data[id][ax] * (W - 8) + 4, (1 - one.data[id][ay]) * (W - 8) + 4, 3, 0, 6.283); g.stroke();
      });
      g.fillStyle = "#d22"; g.beginPath(); g.arc(q[ax] * (W - 8) + 4, (1 - q[ay]) * (W - 8) + 4, 4, 0, 6.283); g.fill();
      $("t-" + key).textContent = HadakSim.ENGINES.filter(function (E) { return E.key === key; })[0].label +
        ": looked at " + e.points.toLocaleString() + " of " + one.data.length.toLocaleString();
    });
  }

  function drawOne(q) {
    var o = opts();
    if (o.n > 30000) { o.n = 30000; $("t-note").textContent = "The drawing uses at most 30,000 samples; the table above is the full run."; } else { $("t-note").textContent = ""; }
    draw(o, q);
  }

  $("sim").addEventListener("submit", function (ev) {
    ev.preventDefault();
    $("status").textContent = "Running...";
    setTimeout(function () {
      var o = opts(), r = HadakSim.run(o), tb = $("out").querySelector("tbody");
      tb.innerHTML = "";
      KEYS.forEach(function (key) {
        var x = r.results[key], tr = document.createElement("tr");
        [x.label, fmt(x.pointsPerQuery, 0), fmt(x.shareOfSamples * 100, 1) + "%", fmt(x.nodesPerQuery, 0), fmt(x.buildMs, 1), fmt(x.msPerQuery, 3)]
          .forEach(function (t) { var td = document.createElement("td"); td.textContent = t; tr.appendChild(td); });
        tb.appendChild(tr);
      });
      $("out").hidden = false;
      $("agree").textContent = r.agree
        ? "All three returned the same k distances on all " + o.queries + " queries (largest difference " + r.worstDiff + ")."
        : "The methods disagreed (largest difference " + r.worstDiff + "): a bug in the model.";
      $("status").textContent = "Done: " + o.n.toLocaleString() + " samples, " + o.dims + " axes, k " + o.k + ", " + o.queries + " queries.";
      last = r.queries[0];
      drawOne(last);
    }, 20);
  });

  KEYS.forEach(function (key) {
    $("c-" + key).addEventListener("click", function (ev) {
      var b = this.getBoundingClientRect(), o = opts();
      var q = new Float64Array(o.dims).fill(0.5);
      q[0] = Math.min(1, Math.max(0, (ev.clientX - b.left) / b.width));
      q[o.dims > 2 ? 2 : 1] = Math.min(1, Math.max(0, 1 - (ev.clientY - b.top) / b.height));
      last = q; drawOne(q);
    });
  });
})();

(function () {
  "use strict";
  var $ = function (id) { return document.getElementById(id); };
  if (!$("rec-cfg")) return;
  var data = null, ENG = ["current-kdtree", "index-128", "scan-double"], COL = { "current-kdtree": "#888", "index-128": "#b3261e", "scan-double": "#1a6fb5" };
  var NAME = { "current-kdtree": "Reference tree", "index-128": "Hadak, blocks", "scan-double": "Hadak, scan" };

  function med(v) { var w = v.slice().sort(function (x, y) { return x - y; }), m = w.length >> 1; return w.length % 2 ? w[m] : (w[m - 1] + w[m]) / 2; }
  function best(cfg) {            // per size and engine: the median over the runs, with the lowest and highest
    var g = {}, t = {};
    cfg.runs.forEach(function (run) {
      run.forEach(function (r) {
        var k = r.size + "|" + r.engine, c = g[k] || (g[k] = { size: r.size, engine: r.engine, s: [], a: [], match: true });
        c.s.push(r.search_us); c.a.push(r.add_us); c.match = c.match && r.match;
      });
    });
    Object.keys(g).forEach(function (k) {
      var c = g[k];
      t[k] = { size: c.size, engine: c.engine, search: med(c.s), smin: Math.min.apply(null, c.s), smax: Math.max.apply(null, c.s),
        add: med(c.a), amin: Math.min.apply(null, c.a), amax: Math.max.apply(null, c.a), match: c.match };
    });
    return t;
  }
  function show() {
    var cfg = data.configs[+$("rec-cfg").value], t = best(cfg), sizes = [];
    Object.keys(t).forEach(function (k) { var n = t[k].size; if (sizes.indexOf(n) < 0) sizes.push(n); });
    sizes.sort(function (a, b) { return a - b; });
    var tb = $("rec-table").querySelector("tbody"); tb.innerHTML = "";
    sizes.forEach(function (n) {
      var a = t[n + "|current-kdtree"], b = t[n + "|index-128"], c = t[n + "|scan-double"], tr = document.createElement("tr");
      var f1 = function (x) { return x.search.toFixed(0) + " [" + x.smin.toFixed(0) + "\u2013" + x.smax.toFixed(0) + "]"; },
          f2 = function (x) { return x.add.toFixed(2) + " [" + x.amin.toFixed(2) + "\u2013" + x.amax.toFixed(2) + "]"; };
      [n.toLocaleString(), f1(a), f1(b), f1(c), f2(a), f2(b),
        (a.match && b.match && c.match) ? "yes" : "NO"].forEach(function (x) { var td = document.createElement("td"); td.textContent = x; tr.appendChild(td); });
      tb.appendChild(tr);
    });
    var cv = $("rec-chart"), g = cv.getContext("2d"), W = cv.width, H = cv.height, L = 56, B = 34, T = 12, R = 150;
    g.clearRect(0, 0, W, H);
    var fg = getComputedStyle(document.body).color, maxY = 0; T = 22;
    sizes.forEach(function (n) { ENG.forEach(function (e) { maxY = Math.max(maxY, t[n + "|" + e].smax); }); });
    var lx = function (n) { return L + (Math.log(n) - Math.log(sizes[0])) / (Math.log(sizes[sizes.length - 1]) - Math.log(sizes[0])) * (W - L - R); };
    var ly = function (v) { return H - B - v / maxY * (H - B - T); };
    g.strokeStyle = "rgba(128,128,128,.4)"; g.fillStyle = fg; g.font = "12px system-ui"; g.lineWidth = 1;
    for (var i = 0; i <= 4; i++) { var v = maxY * i / 4, y = ly(v); g.beginPath(); g.moveTo(L, y); g.lineTo(W - R, y); g.stroke(); g.fillText(v.toFixed(0), 8, y + 4); }
    sizes.forEach(function (n) { g.fillText(n >= 1000 ? (n / 1000) + "k" : n, lx(n) - 10, H - 14); });
    g.fillText("us a search", L + 4, 10); g.fillText("samples in the store (log scale)", L + 130, H - 1);
    ENG.forEach(function (e, j) {
      g.strokeStyle = COL[e]; g.fillStyle = COL[e]; g.lineWidth = 2; g.beginPath();
      sizes.forEach(function (n, i) { var x = lx(n), y = ly(t[n + "|" + e].search); if (i) g.lineTo(x, y); else g.moveTo(x, y); });
      g.stroke();
      sizes.forEach(function (n) { var c = t[n + "|" + e]; g.beginPath(); g.arc(lx(n), ly(c.search), 3, 0, 6.283); g.fill();
        g.lineWidth = 1; g.beginPath(); g.moveTo(lx(n), ly(c.smin)); g.lineTo(lx(n), ly(c.smax)); g.stroke(); g.lineWidth = 2; });
      g.fillRect(W - R + 12, 30 + j * 20, 12, 3); g.fillStyle = fg; g.fillText(NAME[e], W - R + 30, 35 + j * 20);
    });
  }
  fetch("recorded.json").then(function (r) { return r.json(); }).then(function (d) {
    data = d;
    $("rec-meta").textContent = d.meta.host + ". Recorded " + d.meta.date + ". " + d.meta.method;
    d.configs.forEach(function (c, i) { var o = document.createElement("option"); o.value = i; o.textContent = c.label; $("rec-cfg").appendChild(o); });
    $("rec-cfg").addEventListener("change", show); show();
  }).catch(function () { $("rec-meta").textContent = "The recording could not be loaded."; });
})();
