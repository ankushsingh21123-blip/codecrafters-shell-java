"""Run the compiled shell in a fresh workspace with no third-party test libraries."""
import os
from pathlib import Path
import subprocess
import tempfile
import unittest

ROOT = Path(__file__).resolve().parents[1]


class ShellTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.build = tempfile.TemporaryDirectory()
        cls.addClassCleanup(cls.build.cleanup)
        subprocess.run(["javac", "-encoding", "UTF-8", "-d", cls.build.name,
                        ROOT / "src/main/java/Main.java"], check=True)

    def setUp(self):
        folder = tempfile.TemporaryDirectory()
        self.addCleanup(folder.cleanup)
        self.root = Path(folder.name).resolve()
        self.child = self.root / "my folder"
        self.child.mkdir()

    def shell(self, commands):
        env = dict(os.environ)
        env.pop("HOME", None)
        return subprocess.run(
            ["java", "-Duser.home=" + str(self.child), "-cp", self.build.name, "Main"],
            input=commands, cwd=self.root, env=env, capture_output=True, text=True, timeout=10)

    def test_write_after_cd(self):
        target = self.root / "notes.txt"
        target.write_text("original")
        result = self.shell("cd 'my folder'\necho one > notes.txt\necho two >> notes.txt\n")
        self.assertEqual(result.returncode, 0, result.stderr)
        self.assertEqual(target.read_text(), "original")
        self.assertEqual((self.child / "notes.txt").read_text(), "one\ntwo\n")

    def test_home_without_home_env(self):
        result = self.shell("cd\npwd\n")
        self.assertEqual(result.returncode, 0, result.stderr)
        self.assertIn(str(self.child), result.stdout)

    def test_stderr_and_quotes(self):
        result = self.shell("cd 'my folder'\ncd nowhere 2> 'error log'\necho 'x | y'\n")
        self.assertEqual(result.returncode, 0, result.stderr)
        self.assertIn("x | y", result.stdout)
        self.assertEqual(result.stderr, "")
        self.assertIn("nowhere", (self.child / "error log").read_text())

    def test_failed_redirect_recovers(self):
        result = self.shell("echo first > missing/out\necho next\n")
        self.assertEqual(result.returncode, 0, result.stderr)
        self.assertIn("next", result.stdout)
        self.assertIn("out", result.stderr)

    def test_absolute_path(self):
        path = self.root / "absolute.txt"
        result = self.shell(f"cd 'my folder'\necho ok > '{path.as_posix()}'\nexit 7\n")
        self.assertEqual(result.returncode, 7)
        self.assertEqual(path.read_text(), "ok\n")


if __name__ == "__main__":
    unittest.main()
