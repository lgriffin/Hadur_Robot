#!/usr/bin/env python3
"""How strong surfers dodge learning guns: hit rates and movement, per arm, from enemy_bullets.py rows.

    python3 tools/lg_dodge.py BULLETS.tsv --out REPORT.md [--out-tsv ARM_ROBOT.tsv]

BULLETS.tsv is enemy_bullets.py's output for a bench run where several robots (the arms) met the same
learning-gun opponents on the same seeds. A learning-gun bullet is one no head-on, linear or circular fit
explains (class 'oth'). Its hit rate counts hits over bullets that hit us or flew past (shot-down bullets
and bullets in the air at round end are left out); the shot-down share is reported beside it.

The movement columns describe what the arm did while those bullets were in the air, so the least-hit
arms can be compared with ours: fight distance, lateral speed, stops, reversals in flight, wall time,
time since the last reversal at fire, approach speed, and how spread out the arm's visited guess
factors are (the entropy of their histogram; a flatter profile is harder for a learning gun).
"""
import argparse, collections, csv, math


def f(x):
    try:
        return float(x)
    except (TypeError, ValueError):
        return float('nan')


def mean(xs):
    xs = [x for x in xs if not math.isnan(x)]
    return sum(xs) / len(xs) if xs else float('nan')


def entropy(gfs, bins=21, lo=-1.05, hi=1.05):
    """Normalised entropy (0 to 1) of the visited guess factors; 1 is a flat profile."""
    c = collections.Counter()
    for g in gfs:
        if math.isnan(g):
            continue
        k = int((min(hi - 1e-9, max(lo, g)) - lo) / (hi - lo) * bins)
        c[k] += 1
    n = sum(c.values())
    if n == 0:
        return float('nan')
    h = -sum(v / n * math.log(v / n) for v in c.values())
    return h / math.log(bins)


def summarise(rows):
    flown = [r for r in rows if r['why'] in ('hit', 'wall', 'gone')]
    shot = [r for r in rows if r['why'] in ('hit', 'wall', 'gone', 'bhb')]
    hits = sum(1 for r in flown if r['why'] == 'hit')
    return dict(
        n=len(shot),
        hit=100.0 * hits / len(flown) if flown else float('nan'),
        down=100.0 * sum(1 for r in shot if r['why'] == 'bhb') / max(1, len(shot)),
        dist=mean([f(r['dist']) for r in shot]),
        far=100.0 * sum(1 for r in shot if f(r['dist']) > 500) / max(1, len(shot)),
        lat=mean([abs(f(r['lat'])) for r in shot]),
        stop=mean([f(r['stopfrac']) for r in shot]),
        revs=mean([f(r['revs']) for r in shot]),
        wall=100.0 * sum(1 for r in shot if f(r['wall']) < 60) / max(1, len(shot)),
        rev12=100.0 * sum(1 for r in shot if f(r['sincerev']) < 12) / max(1, len(shot)),
        adv=mean([f(r['adv']) for r in shot]),
        gfspread=entropy([f(r['gfme']) for r in shot]),
    )


COLS = [('n', '%d', 'bullets'), ('hit', '%.2f', 'hit %'), ('down', '%.1f', 'shot down %'), ('dist', '%.0f', 'distance'),
        ('far', '%.0f', '% over 500 px'), ('lat', '%.2f', 'lateral speed'), ('stop', '%.2f', 'stopped share'),
        ('revs', '%.2f', 'reversals a flight'), ('wall', '%.0f', '% under 60 px from a wall'),
        ('rev12', '%.0f', '% fired within 12 ticks of a reversal'), ('adv', '%.2f', 'approach speed'),
        ('gfspread', '%.3f', 'visited-GF flatness')]


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('bullets')
    ap.add_argument('--out', required=True)
    ap.add_argument('--out-tsv')
    a = ap.parse_args()
    every = list(csv.DictReader(open(a.bullets), delimiter='\t'))
    # Arms and battles come from every bullet, so an arm that met no learning-gun bullet still shows.
    arms = sorted({r['arm'] for r in every})
    have = collections.defaultdict(set)
    for r in every:
        have[(r['opp'], r['seed'])].add(r['arm'])
    rows = [r for r in every if r['cls'] == 'oth']
    keep = {k for k, v in have.items() if len(v) == len(arms)}
    rows = [r for r in rows if (r['opp'], r['seed']) in keep]
    by_arm = collections.defaultdict(list)
    by_pair = collections.defaultdict(list)
    for r in rows:
        by_arm[r['arm']].append(r)
        by_pair[(r['arm'], r['opp'])].append(r)
    stats = {arm: summarise(by_arm[arm]) for arm in arms}
    # An arm with no measured hit rate sorts last, never first.
    order = sorted(stats, key=lambda arm: (math.isnan(stats[arm]['hit']), stats[arm]['hit']))
    opps = sorted({r['opp'] for r in rows})
    with open(a.out, 'w') as out:
        out.write('# Learning-gun dodge by arm\n\n')
        out.write('%d opponent-seed pairs played by all %d arms; learning-gun bullets only.\n\n' % (len(keep), len(arms)))
        dropped = sorted(k for k, v in have.items() if len(v) != len(arms))
        if dropped:
            out.write('Left out, not played by every arm: %s.\n\n' % ', '.join('%s seed %s (%s)' % (o, s, ', '.join(sorted(have[(o, s)])))
                                                                      for o, s in dropped))
        out.write('| arm | ' + ' | '.join(c[2] for c in COLS) + ' |\n|' + '---|' * (len(COLS) + 1) + '\n')
        for arm in order:
            out.write('| %s | ' % arm + ' | '.join(fmt % stats[arm][k] for k, fmt, _ in COLS) + ' |\n')
        out.write('\n## Hit % by opponent\n\n| opponent | ' + ' | '.join(order) + ' |\n|' + '---|' * (len(order) + 1) + '\n')
        for o in opps:
            out.write('| %s | ' % o + ' | '.join('%.1f' % summarise(by_pair[(arm, o)])['hit'] for arm in order) + ' |\n')
    if a.out_tsv:
        with open(a.out_tsv, 'w') as t:
            t.write('arm\topp\t' + '\t'.join(k for k, _, _ in COLS) + '\n')
            for arm in order:
                for o in opps:
                    s = summarise(by_pair[(arm, o)])
                    t.write('%s\t%s\t' % (arm, o) + '\t'.join(fmt % s[k] for k, fmt, _ in COLS) + '\n')


if __name__ == '__main__':
    main()
