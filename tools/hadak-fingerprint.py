#!/usr/bin/env python3
"""Token-run fingerprint: does any of OUR Java source repeat a run of tokens from a SEALED corpus?

The measure is the one Hadur's README describes: comments, imports and whitespace are ignored;
identifiers, numbers and strings are kept, so a match is the same statements written the same way.
A match counts only inside a run of RUN or more identical tokens (default 30, about four to six
statements). A second pass blanks identifiers and literals and looks for longer runs (default 60),
which finds copies that were only renamed.

    fingerprint.py --ours hadak-core/src hadak-learn/src --corpus third_party/sealed
    fingerprint.py --self-test

Exit status: 0 clean, 1 a run was found, 2 usage. It reads files and prints; it never opens the corpus
for a person to read. Nothing here can show that code was NOT written from a reading of another's:
a token-run measure finds copied and renamed code, not restated logic. That is what the sealed-corpus
rule is for.
"""
import argparse
import bisect
import html
import os
import re
import sys
import tempfile

SCAN = re.compile(r'''
    (?P<comment>//[^\n]*|/\*.*?\*/)
  | (?P<string>"(?:\\.|[^"\\\n])*"|'(?:\\.|[^'\\\n])+')
  | (?P<word>[A-Za-z_$][A-Za-z0-9_$]*)
  | (?P<number>0[xX][0-9a-fA-F_]+[lL]?|(?:\d[\d_]*\.?[\d_]*|\.\d[\d_]*)(?:[eE][+-]?\d+)?[fFdDlL]?)
  | (?P<op>>>>=|<<=|>>=|>>>|\+\+|--|&&|\|\||==|!=|<=|>=|\+=|-=|\*=|/=|%=|&=|\|=|\^=|->|::|<<|>>|[{}()\[\];,.<>=!~?:+\-*/&|^%@])
''', re.X | re.S)

KEYWORDS = set('''abstract assert boolean break byte case catch char class const continue default do double else enum
extends final finally float for goto if implements import instanceof int interface long native new package private
protected public return short static strictfp super switch synchronized this throw throws transient try void volatile
while true false null var record sealed permits yield'''.split())


def tokens_of(text):
    """[(token, line)], comments and import/package statements dropped."""
    starts = [m.start() for m in re.finditer('\n', text)]
    out, skipping = [], False
    for m in SCAN.finditer(text):
        kind = m.lastgroup
        if kind == 'comment':
            continue
        tok = m.group()
        if skipping:
            if tok == ';':
                skipping = False
            continue
        if tok in ('import', 'package') and (not out or out[-1][0] in (';', '}')):
            skipping = True
            continue
        out.append((tok, bisect.bisect_right(starts, m.start()) + 1, kind))
    return out


def blank(tok, kind):
    if kind == 'word':
        return tok if tok in KEYWORDS else 'ID'
    if kind == 'number':
        return 'NUM'
    if kind == 'string':
        return 'STR'
    return tok


def java_files(roots):
    for root in roots:
        if os.path.isfile(root):
            yield root
            continue
        for d, _, names in os.walk(root):
            for n in sorted(names):
                if n.endswith('.java') or n.endswith('.html'):
                    yield os.path.join(d, n)


def code_of_page(page):
    """The text of the <pre> blocks of a fetched wiki page: where its source code sits."""
    blocks = re.findall(r'<pre[^>]*>(.*?)</pre>', page, re.S | re.I)
    return '\n'.join(html.unescape(re.sub(r'<[^>]+>', '', b)) for b in blocks)


def load(roots, blanked):
    files = []
    for path in java_files(roots):
        with open(path, encoding='utf-8', errors='replace') as f:
            text = f.read()
        if path.endswith('.html'):
            text = code_of_page(text)
        toks = tokens_of(text)
        seq = [blank(t, k) if blanked else t for t, _, k in toks]
        files.append((path, seq, [line for _, line, _ in toks]))
    return files


def runs(ours, corpus, k):
    """Maximal stretches of our tokens covered by k-grams that also occur in the corpus."""
    index = {}
    for ci, (_, seq, _) in enumerate(corpus):
        for j in range(len(seq) - k + 1):
            index.setdefault(hash(tuple(seq[j:j + k])), (ci, j))
    found = []
    for path, seq, lines in ours:
        covered, where = [False] * len(seq), {}
        for i in range(len(seq) - k + 1):
            hit = index.get(hash(tuple(seq[i:i + k])))
            if hit is None:
                continue
            ci, j = hit
            if corpus[ci][1][j:j + k] != seq[i:i + k]:
                continue
            for p in range(i, i + k):
                covered[p] = True
            where.setdefault(i, hit)
        i = 0
        while i < len(seq):
            if not covered[i]:
                i += 1
                continue
            j = i
            while j < len(seq) and covered[j]:
                j += 1
            ci, cj = where[min(p for p in where if i <= p < j)]
            found.append((path, lines[i], lines[j - 1], j - i, corpus[ci][0], corpus[ci][2][cj]))
            i = j
    return found


def measure(ours_roots, corpus_roots, run, blank_run, allow):
    bad, total = 0, 0
    for blanked, k, label in ((False, run, 'as written'), (True, blank_run, 'identifiers blanked')):
        ours, corpus = load(ours_roots, blanked), load(corpus_roots, blanked)
        if not blanked:
            total = sum(len(seq) for _, seq, _ in ours)
            print('ours: %d files, %d tokens; corpus: %d files, %d tokens' % (
                len(ours), total, len(corpus), sum(len(seq) for _, seq, _ in corpus)))
        hits = [h for h in runs(ours, corpus, k) if '%s:%d' % (h[0], h[1]) not in allow]
        matched = sum(h[3] for h in hits)
        print('runs of %d+ tokens, %s: %d (%d tokens, %.2f%% of ours)' % (
            k, label, len(hits), matched, 100.0 * matched / max(1, total)))
        for path, a, b, n, cpath, cline in sorted(hits, key=lambda h: -h[3])[:40]:
            print('  %s:%d-%d  %d tokens  ~  %s:%d' % (path, a, b, n, cpath, cline))
        bad += len(hits)
    return bad


def self_test():
    """The measure must find a planted copy and a renamed copy, and pass unrelated code."""
    theirs = '''package x; import java.util.List;
    class Theirs { /* a comment that must not count */
      double far(double[] a, double[] b) { double s = 0; for (int i = 0; i < a.length; i++) { double d = a[i] - b[i]; s += d * d; } return Math.sqrt(s); }
      int most(int[] v) { int best = 0; for (int i = 1; i < v.length; i++) { if (v[i] > v[best]) { best = i; } } return best; } }'''
    copied = '''class Ours { // copied statement for statement
      double far(double[] a, double[] b) { double s = 0; for (int i = 0; i < a.length; i++) { double d = a[i] - b[i]; s += d * d; } return Math.sqrt(s); } }'''
    renamed = '''class Ours { double gap(double[] p, double[] q) { double acc = 0; for (int n = 0; n < p.length; n++) { double t = p[n] - q[n]; acc += t * t; } return Math.sqrt(acc); }
      int top(int[] w) { int at = 0; for (int n = 1; n < w.length; n++) { if (w[n] > w[at]) { at = n; } } return at; } }'''
    fresh = '''class Ours { long count(long[] seen, long floor) { long n = 0; int at = seen.length; while (--at >= 0) n += seen[at] >= floor ? 1 : 0; return n; } }'''
    with tempfile.TemporaryDirectory() as tmp:
        def put(name, text):
            path = os.path.join(tmp, name)
            os.makedirs(os.path.dirname(path), exist_ok=True)
            with open(path, 'w') as f:
                f.write(text)
            return path
        corpus = [put('corpus/Theirs.java', theirs)]
        cases = (('copied', copied, True, 30, 60), ('renamed', renamed, True, 30, 60), ('fresh', fresh, False, 30, 60))
        ok = True
        for name, text, expect, run, blank_run in cases:
            print('-- self-test: %s' % name)
            got = measure([put('ours/%s/Ours.java' % name, text)], corpus, run, blank_run, set()) > 0
            print('   expected %s, got %s' % ('a run' if expect else 'clean', 'a run' if got else 'clean'))
            ok = ok and got == expect
    print('self-test %s' % ('passed' if ok else 'FAILED'))
    return 0 if ok else 1


def main():
    ap = argparse.ArgumentParser(description=__doc__.split('\n')[0])
    ap.add_argument('--ours', nargs='+')
    ap.add_argument('--corpus', nargs='+')
    ap.add_argument('--run', type=int, default=30)
    ap.add_argument('--blank-run', type=int, default=60)
    ap.add_argument('--allow', help='file of path:line entries reviewed and accepted, one a line, each with a reason after #')
    ap.add_argument('--self-test', action='store_true')
    a = ap.parse_args()
    if a.self_test:
        return self_test()
    if not a.ours or not a.corpus:
        ap.print_usage()
        return 2
    allow = set()
    if a.allow and os.path.exists(a.allow):
        with open(a.allow) as f:
            allow = {line.split('#')[0].strip() for line in f if line.split('#')[0].strip()}
    return 1 if measure(a.ours, a.corpus, a.run, a.blank_run, allow) else 0


if __name__ == '__main__':
    sys.exit(main())
