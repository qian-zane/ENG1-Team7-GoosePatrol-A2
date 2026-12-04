"""Summarise JaCoCo coverage and prioritise untested classes."""

from pathlib import Path
import xml.etree.ElementTree as ET

source = Path(
    "core/build/reports/jacoco/test/jacocoTestReport.xml"
)

root = ET.parse(source).getroot()
rows = []

for package in root.findall("package"):
    for cls in package.findall("class"):
        counter = cls.find("counter[@type='LINE']")

        if counter is None:
            continue

        missed = int(counter.get("missed"))
        covered = int(counter.get("covered"))
        total = missed + covered

        if total == 0:
            continue

        rows.append((
            cls.get("name").split("/")[-1],
            covered,
            missed,
            total,
            covered / total * 100
        ))

rows.sort(key=lambda r: r[2], reverse=True)

report = [
    "# Class-level Coverage Analysis",
    "",
    "| Class | Covered | Missed | Total | Coverage |",
    "|---|---:|---:|---:|---:|"
]

for name, covered, missed, total, rate in rows:
    report.append(
        f"| {name} | {covered} | {missed} | "
        f"{total} | {rate:.2f}% |"
    )

report += [
    "",
    "Coverage indicates executed code, not correctness.",
    "Rendering and integration code may require additional",
    "manual or integration verification."
]

output = Path("docs/testing/class-coverage-analysis.md")
output.write_text("\n".join(report) + "\n")

print(output.read_text())
