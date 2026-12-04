"""Check requirement identifiers and specification consistency."""

from pathlib import Path
import csv
import re
from collections import Counter

root = Path("docs/requirements")

with (root / "requirements-register.csv").open(
        newline="") as f:
    records = list(csv.DictReader(f))

ids = [r["ID"] for r in records]
counts = Counter(ids)

duplicates = [
    key for key, count in counts.items()
    if count > 1
]

print("Registered requirements:", len(ids))
print("Unique requirements:", len(set(ids)))
print("Duplicate identifiers:", duplicates)

for prefix in ("UR_", "FR_", "QR_"):
    print(prefix, sum(
        key.startswith(prefix) for key in ids
    ))

for name in [
    "acceptance-criteria.md",
    "req2-draft.md",
    "traceability.csv"
]:
    source = (root / name).read_text()

    found = set(re.findall(
        r"\b(?:UR|FR|QR)_[A-Z0-9_]+\b",
        source
    ))

    missing = sorted(set(ids) - found)
    unknown = sorted(found - set(ids))

    print("\nFILE:", name)
    print("Registered IDs referenced:",
          len(found & set(ids)))
    print("Missing references:", len(missing))
    print(", ".join(missing))
    print("Unknown identifiers:", unknown)

if duplicates:
    raise SystemExit(1)
