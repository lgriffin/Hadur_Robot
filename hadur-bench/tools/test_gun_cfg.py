import os
import tempfile
import unittest

import gun_cfg


class GunCfgTest(unittest.TestCase):
    def run_cfg(self, text):
        d = tempfile.mkdtemp()
        p, o = os.path.join(d, "set.txt"), os.path.join(d, "cfg.txt")
        open(p, "w").write(text)
        return gun_cfg.main([p, o]), (open(o).read() if os.path.exists(o) else None)

    def test_each_robot_gets_its_own_gun(self):
        rc, out = self.run_cfg("# c\nlegrande.Grande 1.8 | gun-force-3 | a.jar\nkvk.HebusLeTroll 0.41 | gun-force-1 | b.jar\n")
        self.assertEqual(0, rc)
        self.assertEqual("gun.force=3 legrande.Grande 1.8\ngun.force=1 kvk.HebusLeTroll 0.41\n", out)

    def test_bad_tag_twice_or_empty_refuse(self):
        self.assertEqual(1, self.run_cfg("x.A 1 | gun-force-4 | a.jar\n")[0])
        self.assertEqual(1, self.run_cfg("x.A 1 | gun-force-1 | a.jar\nx.A 1 | gun-force-2 | a.jar\n")[0])
        self.assertEqual(1, self.run_cfg("# nothing\n")[0])


if __name__ == "__main__":
    unittest.main()
