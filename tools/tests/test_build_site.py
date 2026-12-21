"""Check the published artefacts, including absent and newly supplied A2 evidence."""
from html.parser import HTMLParser
import json
from pathlib import Path
import shutil
import sys
import tempfile
import unittest
from urllib.parse import unquote, urlsplit

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from build_site import build_site, mask_local_paths


class Links(HTMLParser):
    def __init__(self, text):
        super().__init__()
        self.urls = []
        self.ids = set()
        self.feed(text)

    def handle_starttag(self, tag, attributes):
        attributes = dict(attributes)
        if "id" in attributes:
            self.ids.add(attributes["id"])
        for name in ("href", "src"):
            if name in attributes:
                self.urls.append(attributes[name])


class WebsiteBuildTest(unittest.TestCase):
    def setUp(self):
        self.temporary = tempfile.TemporaryDirectory()
        self.addCleanup(self.temporary.cleanup)
        self.root = Path(self.temporary.name)
        checkout = Path(__file__).resolve().parents[2]
        shutil.copytree(checkout / "website", self.root / "website")
        (self.root / "tools").mkdir()
        shutil.copy2(checkout / "tools/md_page.py", self.root / "tools/md_page.py")
        for name in ("Req1", "Arch1", "Plan1", "Risk1", "Impl1"):
            self.write(f"docs/assessment1/{name}.pdf", b"%PDF-1.4\nA1 fixture")
        self.jar = self.write("game.jar", b"test-only game fixture")

    def write(self, relative, content):
        path = self.root / relative
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_bytes(content if isinstance(content, bytes) else content.encode("utf-8"))
        return path

    def build(self):
        return build_site(self.root, self.jar)

    def assert_local_links_exist(self, output):
        for page in output.rglob("*.html"):
            for url in Links(page.read_text(encoding="utf-8")).urls:
                parsed = urlsplit(url)
                if parsed.scheme or parsed.netloc:
                    continue
                destination = page.parent / unquote(parsed.path) if parsed.path else page
                self.assertTrue(destination.is_file(), f"{page.name}: missing {url}")
                if parsed.fragment and destination.suffix == ".html":
                    self.assertIn(parsed.fragment, Links(destination.read_text(encoding="utf-8")).ids)

    def test_missing_reports_stay_pending_and_existing_links_work(self):
        output = self.build()
        index = (output / "index.html").read_text()
        self.assertIn('data-resource="Change2.pdf"', index)
        self.assertNotIn('href="docs/assessment2/Change2.pdf"', index)
        self.assertNotIn('href="testing/coverage/index.html"', index)
        self.assertNotIn('href="https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/workflows/ci.yml"', index)
        self.assert_local_links_exist(output)

    def test_a2_reports_become_real_links_without_javascript(self):
        for name in ("Change2", "Impl2", "Test2", "Eval2", "CI2", "Req2", "Arch2", "Plan2", "Risk2"):
            self.write(f"docs/assessment2/{name}.pdf", b"%PDF-1.4\nA2 fixture")
        output = self.build()
        index = (output / "index.html").read_text()
        self.assertIn('href="docs/assessment2/Change2.pdf"', index)
        self.assertNotIn('data-resource="Change2.pdf"', index)
        self.assertEqual((output / "docs/Req1.pdf").read_bytes(), (self.root / "docs/assessment1/Req1.pdf").read_bytes())
        self.assert_local_links_exist(output)

    def test_generated_evidence_and_manual_notes_are_accessible(self):
        self.write("core/build/reports/tests/test/index.html", '<a href="classes/example.html">Test class</a>')
        self.write("core/build/reports/tests/test/classes/example.html", "<h1>Test results</h1>")
        self.write("core/build/reports/jacoco/test/html/index.html", "<h1>Coverage</h1>")
        self.write("docs/testing/manual cases.md", "# Manual tests\n\n[Other case](other.md)\n\n![Result](images/result.png)")
        self.write("docs/testing/other.md", "# Other case\n")
        self.write("docs/testing/images/result.png", b"image fixture")
        self.write(".github/workflows/ci.yml", "name: Build and Test\n")
        output = self.build()
        index = (output / "index.html").read_text()
        for key in ("unit-tests", "coverage", "manual-tests", "ci-workflow"):
            self.assertNotIn(f'data-resource="{key}"', index)
        self.assertTrue((output / "testing/images/result.png").is_file())
        self.assertFalse((output / "testing/manual cases.md").exists())
        self.assert_local_links_exist(output)

    def test_clean_rebuild_removes_deleted_documents_and_evidence(self):
        report = self.write("docs/assessment2/Test2.pdf", b"%PDF-1.4\nA2 fixture")
        coverage = self.write("core/build/reports/jacoco/test/html/index.html", "Coverage fixture")
        self.build()
        report.unlink()
        coverage.unlink()
        output = self.build()
        self.assertFalse((output / "docs/assessment2/Test2.pdf").exists())
        self.assertFalse((output / "testing/coverage/index.html").exists())
        self.assertIn('data-resource="Test2.pdf"', (output / "index.html").read_text())

    def test_gallery_manifests_preserve_names_but_exclude_hidden_files(self):
        self.write("docs/architecture/v2.2 Architecture diagram.pdf", b"%PDF fixture")
        self.write("docs/plan/gantt-week-6.png", b"image fixture")
        self.write("docs/architecture/.private", "private fixture")
        self.write("docs/assessment2/.gitkeep", "")
        output = self.build()
        self.assertEqual(json.loads((output / "architecture/files.json").read_text()), ["v2.2 Architecture diagram.pdf"])
        self.assertEqual(json.loads((output / "plan/files.json").read_text()), ["gantt-week-6.png"])
        self.assertFalse((output / "architecture/.private").exists())
        self.assertFalse((output / "docs/assessment2/.gitkeep").exists())

    def test_only_relative_markdown_links_become_html_pages(self):
        self.write("docs/testing/other.md", "# Other")
        self.write("docs/testing/note.md",
                   "# Note\n\n[Other](other.md) and "
                   "[raw file](https://example.org/evidence/raw.md)")
        output = self.build()
        page = (output / "testing/note.html").read_text(encoding="utf-8")
        self.assertIn('href="other.html"', page)
        self.assertIn('href="https://example.org/evidence/raw.md"', page)

    def test_missing_game_fails_before_removing_existing_site(self):
        output = self.build()
        self.jar.unlink()
        with self.assertRaises(FileNotFoundError):
            self.build()
        self.assertTrue((output / "index.html").is_file())



class LocalPathMaskingTest(unittest.TestCase):
    def test_masks_home_directories_but_keeps_results(self):
        with tempfile.TemporaryDirectory() as folder:
            report = Path(folder) / "TEST-Example.xml"
            report.write_text('<testsuite tests="3" failures="0">'
                              '<property value="/Users/alice/.gradle/x"/>'
                              '<property value="/home/runner/work/y"/>'
                              '</testsuite>', encoding="utf-8")
            binary = Path(folder) / "game.jar"
            binary.write_bytes(b"/Users/alice/")
            self.assertEqual(mask_local_paths(folder), 1)
            text = report.read_text(encoding="utf-8")
            self.assertNotIn("alice", text)
            self.assertNotIn("runner", text)
            self.assertIn('tests="3" failures="0"', text)
            self.assertEqual(binary.read_bytes(), b"/Users/alice/")
            self.assertEqual(mask_local_paths(folder), 0)

if __name__ == "__main__":
    unittest.main()
