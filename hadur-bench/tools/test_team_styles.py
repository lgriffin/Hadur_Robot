"""Tests for tools/team_styles.py."""
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(__file__))
import team_styles as ts  # noqa: E402


class StylesTest(unittest.TestCase):
    def test_lateral_sign(self):
        # shooter at the origin, member straight north moving east: crosses the line at its full speed, to the right
        self.assertAlmostEqual(abs(ts.lateral((0, 0), (0, 300, 1.5707963, 8.0))), 8.0, places=3)
        # moving straight away across no line: zero
        self.assertAlmostEqual(ts.lateral((0, 0), (0, 300, 0.0, 8.0)), 0.0, places=6)

    def test_agreement_bins(self):
        east = (0, 300, 1.5707963, 8.0)
        west = (0, 300, -1.5707963, 8.0)
        mem = {'a': east, 'b': east, 'c': east, 'd': east, 'e': east}
        self.assertEqual(ts.agreement((0, 0), mem), 'unanimous')
        mem['e'] = west
        self.assertEqual(ts.agreement((0, 0), mem), 'majority-1')
        mem['d'] = west
        self.assertEqual(ts.agreement((0, 0), mem), 'split')
        self.assertEqual(ts.agreement((0, 0), {'a': east, 'b': west}), 'few')

    def test_read_counts_hits_on_our_members_only(self):
        d = tempfile.mkdtemp()
        b = os.path.join(d, 'battles', 'opp_1.0-1')
        os.makedirs(b)
        m = ';'.join('h (%d):%d:300:1.5707963:8.00' % (i, 100 * i) for i in range(1, 4))
        with open(os.path.join(b, 'bullets.log'), 'w') as fh:
            fh.write('0,10,F,1,opp.Bot (2),2.0,0,0,0.0,%s\n' % m)
            fh.write('0,11,F,2,opp.Bot (2),2.0,0,0,0.0,%s\n' % m)
            fh.write('0,30,H,1,opp.Bot (2),h (2),2.0\n')
            fh.write('0,31,H,2,opp.Bot (2),opp.Mate (1),2.0\n')
        res, _ = ts.read(d)
        self.assertEqual(res['opp_1.0']['unanimous'], [2, 1])
        self.assertEqual(sum(v[0] for v in res['opp_1.0'].values()), 2)
        self.assertEqual(sum(v[1] for v in res['opp_1.0'].values()), 1)


if __name__ == '__main__':
    unittest.main()
