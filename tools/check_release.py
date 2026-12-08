from pathlib import Path
import csv
import zipfile
import xml.etree.ElementTree as ET

root = Path(__file__).resolve().parents[1]
errors = []

required = [
    "docs/assessment1/Req1.pdf",
    "docs/assessment1/Arch1.pdf",
    "docs/assessment1/Plan1.pdf",
    "docs/assessment1/Risk1.pdf",
    "docs/assessment1/Impl1.pdf",
    "docs/requirements/requirements-register.csv",
    "docs/requirements/traceability.csv",
    "docs/architecture/a2/arch2-draft.md",
    "docs/requirements/req2-draft.md",
    "docs/implementation/impl2-draft.md",
    "docs/testing/test2-draft.md",
    "docs/ci/ci2-draft.md",
    "docs/changes/change2-draft.md",
    "docs/planning/plan2-draft.md",
    "docs/risk/risk2-draft.md",
    "docs/evaluation/eval2-draft.md",
    "docs/licensing/asset-register.csv"
]

print("===== DEVELOPMENT DOCUMENTS =====")

for name in required:
    p = root / name
    if p.is_file() and p.stat().st_size:
        print("PASS", name)
    else:
        print("MISSING", name)
        errors.append(name)

print("\n===== AUTOMATED TESTS =====")

totals = dict.fromkeys(
    ["tests", "failures", "errors", "skipped"], 0
)

reports = list(
    root.glob("core/build/test-results/test/TEST-*.xml")
)

for p in reports:
    r = ET.parse(p).getroot()
    for key in totals:
        totals[key] += int(r.get(key, 0))

print(totals)

if not reports or totals["tests"] == 0:
    errors.append("No test results")
elif totals["failures"] or totals["errors"] or totals["skipped"]:
    errors.append("Automated test failures")

print("\n===== EXECUTABLE JAR =====")

version = next(
    line.split("=", 1)[1].strip()
    for line in (root / "gradle.properties").read_text().splitlines()
    if line.startswith("projectVersion=")
)
expected_jar = root / f"lwjgl3/build/libs/GoosePatrol-{version}.jar"
jars = [expected_jar] if expected_jar.is_file() else []
print("Expected game version:", version)

if not jars:
    errors.append("Missing JAR")

for jar in jars:
    with zipfile.ZipFile(jar) as z:

        manifest_path = "META-INF/MANIFEST.MF"
        if manifest_path not in z.namelist():
            errors.append("Missing JAR manifest: " + jar.name)
        else:
            manifest = z.read(manifest_path).decode(
                "utf-8", errors="replace"
            )
            main_class = next(
                (line.split(":", 1)[1].strip()
                 for line in manifest.splitlines()
                 if line.startswith("Main-Class:")),
                ""
            )
            entry = main_class.replace(".", "/") + ".class"
            if not main_class or entry not in z.namelist():
                errors.append("Invalid JAR entry point: " + jar.name)
            else:
                print("Executable entry point:", main_class)

        resource = "goose-patrol-version.txt"
        if resource not in z.namelist():
            errors.append("Missing runtime version resource")
        elif z.read(resource).decode("utf-8").strip() != version:
            errors.append("Runtime version mismatch")

        if manifest_path in z.namelist():
            if f"Implementation-Version: {version}" not in manifest.splitlines():
                errors.append("Manifest version mismatch")

        bad = z.testzip()
        print(jar.name, jar.stat().st_size, "bytes")
        print("Archive integrity:", "PASS" if not bad else bad)
        if bad:
            errors.append(str(jar))

print("\n===== LICENSING REVIEW =====")

with (root / "docs/licensing/asset-register.csv").open() as f:
    rows = list(csv.DictReader(f))

for row in rows:
    status = row["Review status"]
    if any(x in status.lower() for x in
           ["pending", "required", "clarification"]):
        print("REVIEW:", row["Asset"], status)

print("\n===== RESULT =====")
print("Development checks failed:", len(errors))

for e in errors:
    print("ERROR:", e)

print("Final acceptance, licensing, runtime compatibility")
print("and independent user evaluation require separate review.")

raise SystemExit(bool(errors))
