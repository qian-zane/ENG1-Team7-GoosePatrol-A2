from pathlib import Path
from datetime import datetime
import subprocess
import xml.etree.ElementTree as ET

files = list(Path(
    "core/build/test-results/test"
).glob("TEST-*.xml"))

assert files, "No test results available"

totals = dict(tests=0, failures=0, errors=0, skipped=0)

for p in files:
    root = ET.parse(p).getroot()
    for k in totals:
        totals[k] += int(root.get(k, 0))

now = datetime.now()

import os

commit = os.environ["TEST_COMMIT"]
dirty = os.environ["TEST_DIRTY"] == "true"

lines = [
    "# Automated Test Evidence",
    "",
    f"Date: {now.isoformat()}",
    f"Base commit: {commit}",
    f"Uncommitted changes: {dirty}",
    "",
    "## Test results",
    ""
]

for k, v in totals.items():
    lines.append(f"- {k}: {v}")

report = Path(
    "core/build/reports/jacoco/test/jacocoTestReport.xml"
)

if report.exists():
    lines.extend(["", "## Coverage", ""])
    for c in ET.parse(report).getroot().findall("counter"):
        covered = int(c.get("covered"))
        total = covered + int(c.get("missed"))
        if total:
            lines.append(
                f"- {c.get('type')}: "
                f"{covered}/{total} ({covered/total:.2%})"
            )

out = Path("docs/testing/history")
out.mkdir(parents=True, exist_ok=True)

p = out / (
    now.strftime("%Y-%m-%d_%H-%M-%S") + ".md"
)

p.write_text("\n".join(lines) + "\n")

print(p)
print("\n".join(lines))
