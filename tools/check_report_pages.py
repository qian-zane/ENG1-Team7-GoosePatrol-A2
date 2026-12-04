"""Report preview body-page counts."""

from pathlib import Path
from pypdf import PdfReader

root = Path("docs/report-previews")

for p in sorted(root.glob("*.pdf")):
    total = len(PdfReader(p).pages)

    print(
        f"{p.name:26}"
        f"Total: {total:2}  "
        f"Excluding cover: {total-1:2}"
    )
