from pathlib import Path
from pypdf import PdfReader

root = Path("docs/report-previews")

for path in sorted(root.glob("*-preview.pdf")):
    reader = PdfReader(path)
    print(f"\n===== {path.name} =====")
    print("Body pages:", len(reader.pages) - 1)

    for i, page in enumerate(reader.pages):
        text = page.extract_text() or ""
        annotations = page.get("/Annots") or []
        links = 0

        for annotation in annotations:
            obj = annotation.get_object()
            if obj.get("/Subtype") == "/Link":
                links += 1

        print(
            f"Page {i+1}: "
            f"{len(text.strip())} characters, "
            f"{links} clickable links"
        )

        if i > 0 and len(text.strip()) < 350:
            print("REVIEW: sparse page or diagram page")

print("\nPDF structural audit completed.")
