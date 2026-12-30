"""Tests for tools/team_forensics.py."""
import math
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(__file__))
import team_forensics as tf  # noqa: E402


class ForensicsTest(unittest.TestCase):
    def battle(self, hit, weight_heading):
        d = tempfile.mkdtemp()
        os.makedirs(os.path.join(d, 'battles', 'opp_1.0-1'))
        b = os.path.join(d, 'battles', 'opp_1.0-1')
        with open(os.path.join(b, 'bullets.log'), 'w') as fh:
            fh.write('0,10,F,1,opp.Bot (2),2.0,100,100,0.0,hadur.M (1):100:300:0:0\n')
            if hit:
                fh.write('0,30,H,1,opp.Bot (2),hadur.M (1),2.0\n')
        with open(os.path.join(b, 'member-0.log'), 'w') as fh:
            fh.write('0,11,PR,9,opp.Bot,100,100,2.00,0.500,%f:1.000,100,300\n' % weight_heading)
        return d

    def run_one(self, hit, heading):
        d = self.battle(hit, heading)
        import collections
        out = collections.defaultdict(collections.Counter)
        tf.analyse(d, out)
        return out['opp_1.0']

    def test_hit_priced_right(self):
        c = self.run_one(True, 0.0)
        self.assertEqual(c['right'], 1)
        self.assertEqual(c['hits'], 1)

    def test_hit_priced_wrong(self):
        c = self.run_one(True, 1.0)
        self.assertEqual(c['wrong'], 1)

    def test_miss_is_counted_in_the_calibration(self):
        c = self.run_one(False, 0.0)
        self.assertEqual(c['hits'], 0)
        self.assertEqual(c['cal4'], 1)

    def test_class_strips_markers_and_version(self):
        self.assertEqual(tf.klass('rz.Aleph 0.34 (3)'), 'rz.Aleph')

    def test_norm(self):
        self.assertAlmostEqual(tf.norm(3 * math.pi), math.pi, places=6)


if __name__ == '__main__':
    unittest.main()
