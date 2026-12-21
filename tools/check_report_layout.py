"""Check generated Assessment 2 PDFs against the formatting rules.

Checks, per report: A4 size, text clearance from every page edge (>= 1cm),
smallest font size used outside the cover (>= 10pt), body pages excluding
the cover and the References pages, and the pages spanned by each
assessed subsection against its limit.

Usage: python tools/check_report_layout.py [docs/assessment2]
Exit status is non-zero if any check fails.
"""

import re
import sys
from pathlib import Path

import fitz

MM = 72 / 25.4
LIMITS = {
    # report: (overall body limit, {subsection heading prefix: limit})
    "Change2": (9, {"2a.": 1, "2b(i).": 3, "2b(ii).": 3, "2b(iii).": 3,
                    "2b(iv).": 3}),
    "Impl2": (1, {}),
    "Test2": (4, {"4a.": 1, "4b.": 3}),
    "Eval2": (2, {"5a.": 1, "5b.": 1}),
    "CI2": (2, {"6a.": 1, "6b.": 1}),
    "Req2": (None, {}), "Arch2": (None, {}),
    "Plan2": (None, {}), "Risk2": (None, {}),
}
SECTION = re.compile(r"^(2a\.|2b\((?:i|ii|iii|iv)\)\.|[3-6][a-c]\.)")


def spans(page):
    for block in page.get_text("dict")["blocks"]:
        for line in block.get("lines", []):
            for span in line["spans"]:
                if span["text"].strip():
                    yield span


def check(path):
    name = path.stem
    doc = fitz.open(path)
    problems = []
    refs_start = doc.page_count + 1
    starts = {}
    for index, page in enumerate(doc, start=1):
        w, h = page.rect.width, page.rect.height
        if abs(w - 595.3) > 1 or abs(h - 841.9) > 1:
            problems.append(f"p{index}: not A4")
        for s in spans(page):
            x0, y0, x1, y1 = s["bbox"]
            if min(x0, y0, w - x1, h - y1) < 10 * MM - 0.5:
                problems.append(f"p{index}: text within 1cm of edge")
                break
            if index > 1 and s["size"] < 9.95:
                problems.append(f"p{index}: {s['size']:.1f}pt text")
                break
            text = s["text"].strip()
            if s["size"] > 12 and text == "References":
                refs_start = min(refs_start, index)
            m = SECTION.match(text)
            if m and s["size"] > 12 and m.group(1) not in starts:
                at_top = y0 < 2.6 * 72 / 2.54 + 30
                starts[m.group(1)] = (index, at_top)
    body_last = min(refs_start, doc.page_count + 1) - 1
    body = body_last - 1
    overall, limits = LIMITS.get(name, (None, {}))
    report = [f"{name}: {doc.page_count} pages, body {body}"
              + (f"/{overall}" if overall else " (no limit)")]
    if overall and body > overall:
        problems.append(f"body pages {body} > {overall}")
    ordered = sorted(starts.items(), key=lambda kv: kv[1][0])
    for i, (prefix, (first, _)) in enumerate(ordered):
        if i + 1 < len(ordered):
            nxt, nxt_top = ordered[i + 1][1]
            # sections share a page unless the next starts at the top
            last = max(first, nxt - 1 if nxt_top else nxt)
        else:
            last = body_last
        span = last - first + 1
        limit = limits.get(prefix)
        if limit:
            report.append(f"  {prefix} pages {first}-{last} ({span}/{limit})")
            if span > limit:
                problems.append(f"{prefix} spans {span} pages > {limit}")
    return report, problems


def main():
    folder = Path(sys.argv[1] if len(sys.argv) > 1 else "docs/assessment2")
    failed = False
    for path in sorted(folder.glob("*.pdf")):
        report, problems = check(path)
        print("\n".join(report))
        for p in sorted(set(problems)):
            print("  FAIL:", p)
        failed |= bool(problems)
    sys.exit(1 if failed else 0)


if __name__ == "__main__":
    main()
