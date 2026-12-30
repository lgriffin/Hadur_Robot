import math
import unittest

import team_reach as t


class ReachTest(unittest.TestCase):
    def test_reach_grows_with_time(self):
        self.assertEqual(t.reach(1), 1.0)
        self.assertEqual(t.reach(8), 36.0)
        self.assertEqual(t.reach(10), 52.0)

    def test_safe_place_needs_a_gap_within_reach(self):
        wide = [(0.0, 0.3)]  # a lane right on the member
        self.assertFalse(t.safe_place_within(wide, 10.0))
        self.assertTrue(t.safe_place_within(wide, 25.0))
        boxed = [(-10.0, 0.3), (10.0, 0.3)]  # lanes that overlap and cover 28 px each side
        self.assertFalse(t.safe_place_within(boxed, 25.0))

    def test_offsets_put_a_line_through_the_member_at_zero(self):
        heads = [(math.pi / 2, 0.5)]  # due east from a source west of the member
        off = t.offsets(heads, (100.0, 50.0), (0.0, 50.0), 0.1)
        self.assertAlmostEqual(off[0][0], 0.0)


if __name__ == '__main__':
    unittest.main()
