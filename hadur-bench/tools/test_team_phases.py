import os
import tempfile
import unittest

import team_phases


class ExpandTest(unittest.TestCase):
    def test_a_run_directory_stands_for_its_battle_directories(self):
        with tempfile.TemporaryDirectory() as d:
            run = os.path.join(d, "run")
            for n in ("b.Team-2", "a.Team-1"):
                os.makedirs(os.path.join(run, "battles", n))
            plain = os.path.join(d, "plain")
            os.makedirs(plain)
            got = team_phases.expand([run, plain])
        self.assertEqual([os.path.basename(x) for x in got], ["a.Team-1", "b.Team-2", "plain"])


if __name__ == "__main__":
    unittest.main()
