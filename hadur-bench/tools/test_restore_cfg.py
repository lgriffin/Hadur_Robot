import os
import tempfile
import unittest

import restore_cfg

PANEL = "# c\nx.A 1 | restore-mover | a.jar\ny.B 2 | restore-pairpower | b.jar\n"


class RestoreCfgTest(unittest.TestCase):
    def run_cfg(self, panel, sett):
        d = tempfile.mkdtemp()
        p, s, o = (os.path.join(d, n) for n in ("set.txt", "settings.txt", "cfg.txt"))
        open(p, "w").write(panel)
        open(s, "w").write(sett)
        return restore_cfg.main([p, s, o]), (open(o).read() if os.path.exists(o) else None)

    def test_each_robot_gets_the_settings_of_its_form(self):
        rc, out = self.run_cfg(PANEL, "mover = mov.a=1\npair = mov.a=1,gun.b=2\npairpower = mov.a=1,pow.c=3\n")
        self.assertEqual(0, rc)
        self.assertEqual("mov.a=1 x.A 1\nmov.a=1,pow.c=3 y.B 2\n", out)

    def test_placeholder_refuses_and_writes_nothing(self):
        rc, out = self.run_cfg(PANEL, "mover = PLACEHOLDER\npair = mov.a=1\npairpower = mov.a=1\n")
        self.assertEqual(3, rc)
        self.assertIsNone(out)

    def test_bad_tag_twice_missing_form_or_empty_refuse(self):
        ok = "mover = a=1\npair = a=1\npairpower = a=1\n"
        self.assertEqual(1, self.run_cfg("x.A 1 | restore-other | a.jar\n", ok)[0])
        self.assertEqual(1, self.run_cfg("x.A 1 | restore-pair | a.jar\nx.A 1 | restore-pair | a.jar\n", ok)[0])
        self.assertEqual(1, self.run_cfg("x.A 1 | restore-pair | a.jar\n", "mover = a=1\n")[0])
        self.assertEqual(1, self.run_cfg("# nothing\n", ok)[0])


if __name__ == "__main__":
    unittest.main()
