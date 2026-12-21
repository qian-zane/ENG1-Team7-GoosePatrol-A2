"""Assemble the inherited website, reports and game for GitHub Pages.

Run after Gradle tests and lwjgl3:jar: python3 tools/build_site.py
Uses the Python standard library and the inherited md_page.py website helper.
"""
import html
import json
from pathlib import Path
import re
import shutil
import subprocess
import sys
from urllib.parse import quote


REPOSITORY = "https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2"
REPORTS = ("Change2.pdf", "Impl2.pdf", "Test2.pdf", "Eval2.pdf", "CI2.pdf",
           "Req2.pdf", "Arch2.pdf", "Plan2.pdf", "Risk2.pdf")
RESOURCE = re.compile(r'<span data-resource="([^"]+)" class="status pending">Pending</span>')


LOCAL_PATH = re.compile(r"(/Users/|/home/|[A-Za-z]:\\Users\\)(?!REDACTED)[^/\\\s\"'<>]+")
TEXT_SUFFIXES = {".xml", ".log", ".txt", ".md", ".json", ".csv", ".html"}


def mask_local_paths(output):
    """Replace developer home-directory names in generated public text files.

    Source evidence in docs/ is left byte-for-byte unchanged; only the
    published copies are masked, so test counts and results are unaffected.
    Returns the number of files changed.
    """
    changed = 0
    for path in Path(output).rglob("*"):
        if not path.is_file() or path.suffix.lower() not in TEXT_SUFFIXES:
            continue
        try:
            text = path.read_text(encoding="utf-8")
        except UnicodeDecodeError:
            continue
        masked = LOCAL_PATH.sub(lambda m: m.group(1) + "REDACTED", text)
        if masked != text:
            path.write_text(masked, encoding="utf-8")
            changed += 1
    return changed


def copy_public_tree(source, destination):
    if source.is_dir():
        shutil.copytree(source, destination, dirs_exist_ok=True,
                        ignore=lambda _, names: [name for name in names if name.startswith(".")])


def build_site(root, jar):
    root, jar = Path(root), Path(jar)
    if not jar.is_file():
        raise FileNotFoundError(f"Build the game JAR first: {jar}")
    output = root / "_site"
    if output.exists():
        shutil.rmtree(output)
    shutil.copytree(root / "website", output)
    available = {}

    # Keep the original public A1 URLs: inherited PDF reports refer to them.
    # Namespaced copies also make A1 and A2 versions easy to distinguish.
    for assessment in ("assessment1", "assessment2"):
        destination = output / "docs" / assessment
        destination.mkdir(parents=True, exist_ok=True)
        for source in sorted((root / "docs" / assessment).glob("*.pdf")):
            shutil.copy2(source, destination / source.name)
            if assessment == "assessment1":
                shutil.copy2(source, output / "docs" / source.name)
            elif source.name in REPORTS:
                available[source.name] = (f"docs/assessment2/{source.name}", source.name)

    for folder in ("architecture", "plan"):
        destination = output / folder
        destination.mkdir(exist_ok=True)
        source = root / "docs" / folder
        if source.is_dir():
            for item in source.iterdir():
                if item.is_file() and not item.name.startswith("."):
                    shutil.copy2(item, destination / item.name)
        files = sorted(item.name for item in destination.iterdir()
                       if item.is_file() and item.name != "files.json")
        (destination / "files.json").write_text(json.dumps(files), encoding="utf-8")

    # Curated developer screenshots; do not copy private evaluation records.
    screenshot_source = (
        root / "docs/evidence/v1.7.3/visual-review/screenshots"
    )
    screenshot_destination = output / "gameplay"
    screenshot_destination.mkdir(exist_ok=True)
    screenshots = []
    if screenshot_source.is_dir():
        for item in sorted(screenshot_source.glob("*.png")):
            shutil.copy2(item, screenshot_destination / item.name)
            screenshots.append(item.name)
    (screenshot_destination / "files.json").write_text(
        json.dumps(screenshots), encoding="utf-8")

    # Curated A2 verification evidence.
    verification = output / "testing" / "verification"
    verification.mkdir(parents=True, exist_ok=True)
    evidence_files = {
        "docs/requirements/traceability.csv": "requirements.csv",
        "docs/requirements/user-requirement-traceability.csv": "user-requirements.csv",
        "docs/evidence/v1.7.2/source-review/executed-test-inventory.csv": "executed-tests.csv",
        "docs/evidence/v1.7.2/requirements-review/system-requirement-review.csv": "requirement-review.csv",
        "docs/evidence/v1.7.2/requirements-review/candidate-test-mappings.csv": "candidate-mappings.csv",
        "docs/evidence/v1.7.2/requirements-review/manual-acceptance-checklist.csv": "manual-acceptance.csv",
    }
    for source_name, public_name in evidence_files.items():
        source = root / source_name
        if source.is_file():
            shutil.copy2(source, verification / public_name)
            available["verification-" + public_name] = (
                "testing/verification/" + public_name,
                "Download CSV"
            )

    # Publish explicitly labelled review previews.
    preview_destination = output / "docs" / "review"
    preview_destination.mkdir(parents=True, exist_ok=True)

    for report in REPORTS:
        name = report.replace(".pdf", "-preview.pdf")
        source = root / "docs" / "report-previews" / name
        if source.is_file():
            shutil.copy2(source, preview_destination / name)
            available["review-" + report] = (
                "docs/review/" + name,
                "Review PDF"
            )

    # Preserve the existing download URL even if the Gradle project version changes.
    shutil.copy2(jar, output / jar.name)
    if jar.name != "GoosePatrol-1.0.0.jar":
        shutil.copy2(jar, output / "GoosePatrol-1.0.0.jar")
    version = jar.stem.removeprefix("GoosePatrol-")
    (output / "version.json").write_text(
        json.dumps({"version": version, "jar": jar.name}),
        encoding="utf-8")
    reports = {
        "unit-tests": (root / "core/build/reports/tests/test", "testing/automated", "Automated test results"),
        "coverage": (root / "core/build/reports/jacoco/test/html", "testing/coverage", "JaCoCo coverage report"),
    }
    for key, (source, public_path, label) in reports.items():
        if (source / "index.html").is_file():
            copy_public_tree(source, output / public_path)
            available[key] = (f"{public_path}/index.html", label)

    testing = root / "docs/testing"
    notes = sorted(
        list(testing.glob("*.md"))
        + list((testing / "manual").glob("*.md"))
        + list((testing / "history").glob("*.md"))
    )
    if testing.is_dir():
        # Include attachments used by Markdown notes, but do not publish raw notes.
        shutil.copytree(testing, output / "testing", dirs_exist_ok=True,
                        ignore=lambda _, names: [name for name in names
                                                if name.startswith(".") or name.endswith(".md")])
    if notes:
        links = []
        for note in notes:
            filename = "-".join(note.relative_to(testing).with_suffix(".html").parts)
            subprocess.run([sys.executable, str(root / "tools/md_page.py"),
                            str(note), str(output / "testing" / filename)], check=True)
            links.append(f'<li><a href="{quote(filename)}">{html.escape(note.relative_to(testing).as_posix())}</a></li>')
        (output / "testing/index.html").write_text(
            '<!doctype html>\n<html lang="en"><head><meta charset="utf-8">'
            '<meta name="viewport" content="width=device-width, initial-scale=1">'
            '<title>Manual testing · Goose Patrol</title>'
            '<link rel="stylesheet" href="../style.css"></head><body><main>'
            '<p><a href="../index.html#quality">Development &amp; quality</a></p>'
            '<h1>Manual test cases and notes</h1><ul>' + "".join(links) +
            '</ul></main></body></html>\n', encoding="utf-8")
        available["manual-tests"] = ("testing/index.html", "Manual test cases and notes")

    if (root / ".github/workflows/ci.yml").is_file():
        available["ci-workflow"] = (f"{REPOSITORY}/actions/workflows/ci.yml", "Build and Test workflow")

    # Register release evidence after public files have been copied.
    release_dir = output / "testing/verification-v1.7.3"
    for release_path in sorted(release_dir.glob("*")):
        if release_path.is_file():
            available["release-evidence-" + release_path.name] = (
                "testing/verification-v1.7.3/" + release_path.name,
                "View evidence"
            )

    # Publish candidate evidence separately from released versions.
    candidate_source = root / "docs/testing/verification-v1.7.4"
    candidate_output = output / "testing/verification-v1.7.4"
    for filename in ("test-summary.json", "SHA256SUMS.txt",
                     "exact-test-mappings.csv", "manual-results.csv",
        "final-manual-acceptance.csv",
        "final-manual-acceptance-summary.json",
        "final-manual-acceptance-review.md",
        "java17-regression-summary.json",
        "java17-platform-ci.json",
        "java17-build-ci.json",
        "java17-website-ci.json",

                     "licensing-rebuild-summary.json",
                     "licensing-rebuild-SHA256SUMS.txt",
                     "author-confirmations.md",
                     "dependency-replacement.md"):
        source = candidate_source / filename
        if source.is_file():
            candidate_output.mkdir(parents=True, exist_ok=True)
            shutil.copy2(source, candidate_output / filename)
            available["candidate-evidence-" + filename] = (
                "testing/verification-v1.7.4/" + filename,
                "View evidence"
            )

    def resource_link(match):
        key = match.group(1)
        if key not in available:
            return match.group(0)
        url, label = available[key]
        return f'<a href="{html.escape(url, quote=True)}">{html.escape(label)}</a>'

    index = output / "index.html"
    content = index.read_text(encoding="utf-8")
    content = content.replace("{{GAME_VERSION}}", version)
    content = content.replace("{{GAME_JAR}}", jar.name)
    index.write_text(RESOURCE.sub(resource_link, content), encoding="utf-8")
    # Preserve links when historical Markdown pages are flattened.
    history_index = output / "testing/history-README.html"
    if history_index.is_file():
        page_content = history_index.read_text()
        for source in (root / "docs/testing/history").glob("*.md"):
            target = "history-" + source.stem + ".html"
            if (output / "testing" / target).is_file():
                page_content = page_content.replace(
                    'href="' + source.stem + '.html"',
                    'href="' + target + '"')
        page_content = page_content.replace(
            'href="../latest-verification.html"',
            'href="latest-verification.html"')
        history_index.write_text(page_content)

    # Publish the curated version history without private evaluation data.
    changelog = root / "CHANGELOG.md"
    if changelog.is_file():
        subprocess.run(
            [sys.executable, str(root / "tools/md_page.py"),
             str(changelog), str(output / "changelog.html")],
            check=True)
        page = output / "changelog.html"
        # Preserve changelog source links
        page_content = page.read_text()
        page_content = page_content.replace(
            'href="../index.html"', 'href="index.html"')
        page_content = page_content.replace(
            'href="docs/evidence/v1.7.2/development-record.html"',
            'href="' + REPOSITORY +
            '/blob/main/docs/evidence/v1.7.2/development-record.md"')
        page.write_text(page_content)

        content = page.read_text(encoding="utf-8")
        for path in (
            "docs/planning/development-history/a2-commit-history",
            "docs/planning/development-history/a2-pull-request-history",
            "docs/contributions/qian-cao",
        ):
            target = REPOSITORY + "/blob/main/" + path + ".md"
            for source in (
                path + ".md",
                path + ".html",
                REPOSITORY + "/blob/main/" + path + ".html",
            ):
                content = content.replace(
                    'href="' + source + '"',
                    'href="' + target + '"')
        content = content.replace(
            'href="docs/planning/development-history/"',
            'href="' + REPOSITORY + '/tree/main/docs/planning/development-history/"')
        page.write_text(content, encoding="utf-8")

    else:
        # Keep navigation valid in minimal builds without a changelog.
        (output / "changelog.html").write_text(
            '<!doctype html><html lang="en"><head>'
            '<meta charset="utf-8"><title>Version history</title>'
            '<link rel="stylesheet" href="style.css"></head>'
            '<body><main><h1>Version history</h1>'
            '<p>Current version: ' + html.escape(version) + '</p>'
            '<p>Detailed release notes are unavailable in this build.</p>'
            '<p><a href="index.html">Return to home</a></p>'
            '</main></body></html>',
            encoding="utf-8")

    masked = mask_local_paths(output)
    print(f"Masked local user paths in {masked} published file(s)")
    print(f"Website assembled in {output}")
    return output


if __name__ == "__main__":
    repository_root = Path(__file__).resolve().parents[1]
    properties = (repository_root / "gradle.properties").read_text(encoding="utf-8")
    version = re.search(r"^projectVersion=(.+)$", properties, re.MULTILINE).group(1).strip()
    build_site(repository_root, repository_root / f"lwjgl3/build/libs/GoosePatrol-{version}.jar")
