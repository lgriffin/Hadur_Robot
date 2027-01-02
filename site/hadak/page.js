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
    if (o.n > 30000) o.n = 30000;     // keep the drawing quick; the table above is the full run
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
