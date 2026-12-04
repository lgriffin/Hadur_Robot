import gzip, math, os, sys, tempfile, unittest
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import manual_profile


def write_battle(d, hit):
    """One enemy shot of power 3 fired straight down the field at a robot standing still at (400, 100)."""
    lines = ['V,1']
    meX = 400.0 if hit else 520.0
    for t in range(1, 80):
        bullets = ''
        age = t - 10
        y = 500.0 - 11.0 * age
        if age >= 0 and y > 100.0 - 11:
            bullets = 'E:400.00:%.2f:%.2f:3.00' % (y, math.pi)
        lines.append('T,0,%d,%.2f,100.00,0.00,0.00,100.00,400.00,500.00,3.14,0.00,100.00,%s' % (t, meX, bullets))
    with gzip.open(os.path.join(d, 'truth.log.gz'), 'wt') as f:
        f.write('\n'.join(lines) + '\n')


class ManualProfileTest(unittest.TestCase):
    def test_a_shot_into_a_still_robot_is_a_hit_head_on(self):
        with tempfile.TemporaryDirectory() as d:
            write_battle(d, True)
            p = manual_profile.profile(manual_profile.rows_of(d, 'manual'))
        self.assertEqual(p['shots'], 1)
        self.assertEqual(p['hit_pct'], 100.0)
        self.assertEqual(p['gf_mid_pct'], 100.0)
        self.assertAlmostEqual(p['dist'], 400, delta=15)

    def test_a_shot_that_passes_wide_is_a_miss(self):
        with tempfile.TemporaryDirectory() as d:
            write_battle(d, False)
            p = manual_profile.profile(manual_profile.rows_of(d, 'manual'))
        self.assertEqual(p['hit_pct'], 0.0)


if __name__ == '__main__':
    unittest.main()
