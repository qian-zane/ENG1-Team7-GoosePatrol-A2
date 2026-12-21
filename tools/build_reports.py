"""Generate the Assessment 2 PDF reports from their Markdown sources.

Usage:
    python tools/build_reports.py            # all reports, review previews
    GOOSE_FINAL_REPORTS=1 python tools/build_reports.py Change2 Test2

Formatting follows the ENG1 assessment paper: A4, single-spaced,
11pt sans-serif body text, at least 10pt table and figure text,
and at least 1cm clearance on every side (including the footer).

Markdown conventions understood by this renderer:
  #, ##, ###           heading levels
  | a | b |            tables (first row is the header)
  - item / 1. item     bullet and numbered lists
  <!-- pagebreak -->   explicit page break (e.g. before a subsection
                       that must start on its own page)
  ## References        starts the bibliography on a new page; reference
                       pages are excluded from the body page limit.
"""

import csv
import os
import re
import sys
from pathlib import Path
from xml.sax.saxutils import escape

from PIL import Image as PILImage
from reportlab.lib import colors
from reportlab.lib.enums import TA_CENTER
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import ParagraphStyle
from reportlab.lib.units import cm
from reportlab.pdfbase.pdfmetrics import stringWidth
from reportlab.platypus import (
    Image, KeepTogether, PageBreak, Paragraph, SimpleDocTemplate,
    Spacer, Table, TableStyle,
)

ROOT = Path(__file__).resolve().parents[1]
FINAL_MODE = os.environ.get("GOOSE_FINAL_REPORTS") == "1"
OUT = ROOT / ("docs/assessment2" if FINAL_MODE else "docs/report-previews")
OUT.mkdir(parents=True, exist_ok=True)

REPORTS = {
    "Req2": ("docs/requirements/req2-draft.md",
             "Requirements (updated A1 deliverable)"),
    "Arch2": ("docs/architecture/a2/arch2-draft.md",
              "Architecture (updated A1 deliverable)"),
    "Plan2": ("docs/planning/plan2-draft.md",
              "Method Selection and Planning (updated A1 deliverable)"),
    "Risk2": ("docs/risk/risk2-draft.md",
              "Risk Assessment and Mitigation (updated A1 deliverable)"),
    "Change2": ("docs/changes/change2-draft.md", "Change Report"),
    "Impl2": ("docs/implementation/impl2-draft.md", "Implementation"),
    "Test2": ("docs/testing/test2-draft.md", "Software Testing Report"),
    "CI2": ("docs/ci/ci2-draft.md", "Continuous Integration Report"),
    "Eval2": ("docs/evaluation/eval2-draft.md", "User Evaluation Report"),
}

MEMBERS = [
    "Saeed Al-Korbi",
    "Qian Cao",
    "Henry Hull",
    "Batuhan Kantas",
    "Kevin Munikumar",
    "Youcef Sahraoui",
    "Yimou Wang",
]

# Restrained palette: dark teal headings, neutral text, subtle tables.
ACCENT = colors.HexColor("#1F5560")
TEXT = colors.HexColor("#1F2328")
MUTED = colors.HexColor("#5A6670")
LINK = "#1B5E8C"
TABLE_HEAD = colors.HexColor("#E2EEEC")
TABLE_BAND = colors.HexColor("#F6F8F8")
TABLE_GRID = colors.HexColor("#C4D0CE")

PAGE_W, PAGE_H = A4
SIDE = 1.8 * cm
TOP = 1.6 * cm
BOTTOM = 2.1 * cm          # body text ends 2.1cm above the edge
FOOTER_BASELINE = 1.25 * cm  # footer descenders stay above 1cm
CONTENT_W = PAGE_W - 2 * SIDE


def style(name, **kw):
    base = dict(fontName="Helvetica", fontSize=11, leading=13.6,
                textColor=TEXT)
    base.update(kw)
    return ParagraphStyle(name=name, **base)


S = {
    "body": style("Body", spaceAfter=4),
    "bullet": style("Bullet", spaceAfter=2, leftIndent=12,
                    bulletIndent=2),
    "table": style("Table", fontSize=10, leading=12),
    "table_head": style("TableHead", fontSize=10, leading=12,
                        fontName="Helvetica-Bold", textColor=ACCENT),
    "h1": style("H1", fontName="Helvetica-Bold", fontSize=16,
                leading=19, textColor=ACCENT, spaceBefore=0,
                spaceAfter=6, keepWithNext=True),
    "h2": style("H2", fontName="Helvetica-Bold", fontSize=13.5,
                leading=16, textColor=ACCENT, spaceBefore=8,
                spaceAfter=4, keepWithNext=True),
    "h3": style("H3", fontName="Helvetica-Bold", fontSize=11.5,
                leading=14, textColor=TEXT, spaceBefore=5,
                spaceAfter=2, keepWithNext=True),
    "caption": style("Caption", fontSize=10, leading=12,
                     textColor=MUTED, spaceBefore=4, spaceAfter=4),
    "ref": style("Ref", fontSize=10.5, leading=13, leftIndent=14,
                 firstLineIndent=-14, spaceAfter=4),
    "cover_title": style("CoverTitle", fontName="Helvetica-Bold",
                         fontSize=30, leading=36, textColor=ACCENT,
                         alignment=TA_CENTER),
    "cover_sub": style("CoverSub", fontName="Helvetica-Bold",
                       fontSize=17, leading=22, alignment=TA_CENTER),
    "cover_text": style("CoverText", alignment=TA_CENTER,
                        textColor=TEXT),
    "cover_muted": style("CoverMuted", alignment=TA_CENTER,
                         textColor=MUTED, fontSize=10.5),
}


def inline(text):
    pattern = re.compile(
        r"\[([^\]]+)\]\((https?://[^)\s]+)\)"
        r"|(https?://[^\s<>]+)"
        r"|\*\*(.+?)\*\*"
        r"|`([^`]+)`"
    )
    parts = []
    cursor = 0

    def link(label, url):
        safe = escape(url, {'"': "&quot;"})
        return (f'<link href="{safe}" color="{LINK}">'
                f'<u>{escape(label)}</u></link>')

    for match in pattern.finditer(text):
        parts.append(escape(text[cursor:match.start()]))
        if match.group(1):
            parts.append(link(match.group(1), match.group(2)))
        elif match.group(3):
            raw = match.group(3)
            url = raw.rstrip(".,;)")
            parts.append(link(url, url))
            parts.append(escape(raw[len(url):]))
        elif match.group(4):
            parts.append("<b>" + escape(match.group(4)) + "</b>")
        else:
            parts.append('<font name="Courier">'
                         + escape(match.group(5)) + "</font>")
        cursor = match.end()

    parts.append(escape(text[cursor:]))
    return "".join(parts)


def plain(text):
    text = re.sub(r"\[([^\]]+)\]\([^)]+\)", r"\1", text)
    return re.sub(r"[*`]", "", text)


def table_widths(raw_rows, width):
    """Allocate column widths from content length.

    The longest cell in a column dominates, tempered by a square root so
    one long sentence does not starve the other columns; short columns
    keep a readable minimum width.
    """
    columns = len(raw_rows[0])
    weights = []
    for c in range(columns):
        cells = [plain(r[c]) for r in raw_rows if c < len(r)]
        longest = max(len(x) for x in cells)
        average = sum(len(x) for x in cells) / len(cells)
        weights.append(max(4.0, (0.6 * longest + 0.4 * average)) ** 0.75)
    total = sum(weights)
    widths = [width * w / total for w in weights]
    # Never break inside a word: each column is at least as wide as its
    # longest word (bold header font) plus cell padding.
    minima = []
    for c in range(columns):
        words = [w for r in raw_rows if c < len(r)
                 for w in plain(r[c]).split()]
        longest = max((stringWidth(w, "Helvetica-Bold", 10)
                       for w in words), default=0)
        # very long identifiers are allowed to wrap (splitLongWords)
        cap = 4.2 * cm if c == 0 else 2.6 * cm  # keep identifiers whole
        minima.append(max(1.2 * cm, min(longest, cap) + 10))
    for _ in range(3):
        short = [i for i in range(columns) if widths[i] < minima[i]]
        if not short:
            break
        deficit = sum(minima[i] - widths[i] for i in short)
        flexible = [i for i in range(columns) if i not in short
                    and widths[i] > minima[i]]
        share = sum(widths[i] - minima[i] for i in flexible) or 1
        for i in short:
            widths[i] = minima[i]
        for i in flexible:
            widths[i] -= deficit * (widths[i] - minima[i]) / share
    scale = width / sum(widths)
    return [w * scale for w in widths]


def make_table(raw_rows, numeric_cols=()):
    rows = []
    for r, cells in enumerate(raw_rows):
        st = S["table_head"] if r == 0 else S["table"]
        rows.append([Paragraph(inline(c.strip()), st) for c in cells])
    table = Table(rows, colWidths=table_widths(raw_rows, CONTENT_W),
                  repeatRows=1, hAlign="LEFT")
    commands = [
        ("BACKGROUND", (0, 0), (-1, 0), TABLE_HEAD),
        ("VALIGN", (0, 0), (-1, -1), "TOP"),
        ("GRID", (0, 0), (-1, -1), 0.35, TABLE_GRID),
        ("TOPPADDING", (0, 0), (-1, -1), 2),
        ("BOTTOMPADDING", (0, 0), (-1, -1), 2.5),
        ("LEFTPADDING", (0, 0), (-1, -1), 4),
        ("RIGHTPADDING", (0, 0), (-1, -1), 4),
    ]
    for r in range(2, len(rows), 2):
        commands.append(("BACKGROUND", (0, r), (-1, r), TABLE_BAND))
    table.setStyle(TableStyle(commands))
    return table


def render_markdown(source):
    story = []
    lines = source.splitlines()
    i = 0
    in_references = False

    while i < len(lines):
        line = lines[i].strip()

        if not line:
            i += 1
            continue

        if line == "<!-- pagebreak -->":
            story.append(PageBreak())
            i += 1
            continue

        if line.startswith("<!--"):
            while i < len(lines) and "-->" not in lines[i]:
                i += 1
            i += 1
            continue

        if line.startswith("|"):
            raw_rows = []
            while i < len(lines) and lines[i].strip().startswith("|"):
                cells = lines[i].strip().strip("|").split("|")
                if not all(re.fullmatch(r"[:\-\s]+", c) for c in cells):
                    raw_rows.append([c.strip() for c in cells])
                i += 1
            if raw_rows:
                story.append(make_table(raw_rows))
                story.append(Spacer(1, 5))
            continue

        heading = re.match(r"^(#{1,4})\s+(.*)$", line)
        if heading:
            level = len(heading.group(1))
            text = heading.group(2).strip()
            if level <= 2 and text.lower() == "references":
                story.append(PageBreak())
                in_references = True
            key = {1: "h1", 2: "h2"}.get(level, "h3")
            story.append(Paragraph(inline(text), S[key]))
            i += 1
            continue

        numbered = re.match(r"^(\d+)\.\s+(.*)$", line)
        if line.startswith("- ") or numbered:
            text = line[2:] if line.startswith("- ") else numbered.group(2)
            while i + 1 < len(lines):
                following = lines[i + 1].strip()
                if (not following or following.startswith(("#", "|", "- ", "<!--"))
                        or re.match(r"^\d+\.\s", following)):
                    break
                text += " " + following
                i += 1
            if in_references:
                label = f"[{numbered.group(1)}]" if numbered else "•"
                story.append(Paragraph(
                    f"{label}&nbsp;&nbsp;{inline(text)}", S["ref"]))
            else:
                bullet = f"{numbered.group(1)}." if numbered else "•"
                story.append(Paragraph(inline(text), S["bullet"],
                                       bulletText=bullet))
            i += 1
            continue

        paragraph_lines = [line]
        while i + 1 < len(lines):
            following = lines[i + 1].strip()
            if (not following
                    or following.startswith(("#", "|", "- ", "<!--"))
                    or re.match(r"^\d+\.\s", following)):
                break
            paragraph_lines.append(following)
            i += 1
        story.append(Paragraph(inline(" ".join(paragraph_lines)),
                               S["ref"] if in_references else S["body"]))
        i += 1

    return story


DIAGRAMS = [
    ("component-overview", "Component responsibility view",
     "Principal subsystems and the direction of their dependencies; "
     "boxes are responsibility groupings rather than deployable components."),
    ("class-core", "Class view: application and screen coordination",
     "Filled diamonds show composition owned by GameScreen; open arrows "
     "show navigable associations."),
    ("class-world", "Class view: world, geese and campus extensions",
     "Hollow diamonds show aggregation; the dashed hollow triangle shows "
     "Geese realising the «interface» Feedable."),
    ("class-items-results", "Class view: items, targeting and results",
     "Solid hollow triangles show generalisation of the «abstract» Item; "
     "dashed open arrows show dependencies on shared targeting and scoring."),
    ("activity-start", "Activity: application start and tutorial routing",
     "Guards in square brackets select tutorial, skip or ESC paths."),
    ("activity-round", "Activity: round lifecycle",
     "Pause and resume suspend gameplay without consuming round time; both "
     "the main campus and the optional garden share the round timer."),
    ("sequence-scoring", "Sequence: end-of-round scoring",
     "Order of statistics capture, achievement evaluation and score "
     "calculation when a round finishes."),
    ("sequence-ranking", "Sequence: nickname submission and ranking",
     "Qualification, ordering and local persistence of a result."),
]


def add_diagrams(story):
    folder = ROOT / "docs/architecture/a2/print-diagrams"
    rendered = ROOT / "docs/architecture/a2/rendered"
    story.append(PageBreak())
    story.append(Paragraph("Architecture diagrams", S["h2"]))
    story.append(Paragraph(
        "Figures 1-8 are printed from the Graphviz sources in "
        "docs/architecture/a2/print-diagrams. Full-size SVG versions are "
        "linked from the website architecture page.", S["body"]))

    for number, (name, title, note) in enumerate(DIAGRAMS, start=1):
        path = rendered / f"{name}.png"
        pdf = folder / f"{name}.pdf"
        if pdf.is_file():
            import fitz
            with fitz.open(pdf) as doc:
                pix = doc[0].get_pixmap(matrix=fitz.Matrix(3, 3))
                path = pdf.with_suffix(".png")
                pix.save(str(path))
        if not path.exists():
            continue

        with PILImage.open(path) as img:
            w, h = img.size
        max_h = PAGE_H - TOP - BOTTOM - 4 * cm
        scale = min(CONTENT_W / w, max_h / h)
        if number > 1:
            story.append(PageBreak())
        story.append(KeepTogether([
            Image(str(path), width=w * scale, height=h * scale),
            Paragraph(f"<b>Figure {number}.</b> {escape(title)}. "
                      f"{escape(note)}", S["caption"]),
        ]))


RISK_COLOURS = {
    "Low": "#DCEFE3", "Medium": "#F6EBC2",
    "High": "#F5D9BF", "Critical": "#F2C9C9",
}


def add_risk_register(story):
    story.append(PageBreak())
    story.append(Paragraph("Detailed risk register", S["h2"]))
    story.append(Paragraph(
        "L/S = likelihood/severity (Low, Medium, High). Priority is the "
        "ordinal product described above, not a probability. Owners remain "
        "'Pending team allocation' where the team has not confirmed one.",
        S["body"]))
    header = ["Risk", "A1 L/S", "A2 L/S", "Priority",
              "Mitigation", "Current evidence", "Owner role / status"]
    raw = [header]
    with (ROOT / "docs/risk/risk-register.csv").open(newline="") as f:
        risks = list(csv.DictReader(f))
    for r in risks:
        raw.append([
            f"**{r['ID']}** {r['Risk']}",
            f"{r['A1 Likelihood']}/{r['A1 Severity']}",
            f"{r['A2 Likelihood']}/{r['A2 Severity']}",
            f"{r['A2 Risk Score']} {r['A2 Risk Level']}",
            r["Mitigation"],
            r["Current Evidence"],
            f"{r['Proposed Owner Role']} (proposed); "
            f"{r['Owner']}; {r['Review Status']}",
        ])
    widths = [w * CONTENT_W for w in
              (0.15, 0.065, 0.065, 0.085, 0.2, 0.26, 0.175)]
    rows = []
    for idx, cells in enumerate(raw):
        st = S["table_head"] if idx == 0 else S["table"]
        rows.append([Paragraph(inline(c), st) for c in cells])
    table = Table(rows, colWidths=widths, repeatRows=1, hAlign="LEFT")
    commands = [
        ("BACKGROUND", (0, 0), (-1, 0), TABLE_HEAD),
        ("VALIGN", (0, 0), (-1, -1), "TOP"),
        ("GRID", (0, 0), (-1, -1), 0.35, TABLE_GRID),
        ("TOPPADDING", (0, 0), (-1, -1), 2),
        ("BOTTOMPADDING", (0, 0), (-1, -1), 2.5),
        ("LEFTPADDING", (0, 0), (-1, -1), 3),
        ("RIGHTPADDING", (0, 0), (-1, -1), 3),
    ]
    for idx, r in enumerate(risks, start=1):
        commands.append(("BACKGROUND", (3, idx), (3, idx),
                         colors.HexColor(RISK_COLOURS[r["A2 Risk Level"]])))
    table.setStyle(TableStyle(commands))
    story.append(table)


def cover(name, title):
    story = [
        Spacer(1, 4.2 * cm),
        Paragraph("Goose Patrol", S["cover_title"]),
        Spacer(1, 0.5 * cm),
        Paragraph(f"{name}: {escape(title)}", S["cover_sub"]),
        Spacer(1, 0.35 * cm),
        Paragraph("Engineering 1 (COM00019I) | Assessment 2",
                  S["cover_text"]),
        Spacer(1, 1.6 * cm),
        Paragraph("<b>Team 7: Nuketown</b>", S["cover_text"]),
        Spacer(1, 0.3 * cm),
    ]
    for member in MEMBERS:
        story.append(Paragraph(member, S["cover_text"]))
    story.extend([
        Spacer(1, 1.6 * cm),
        Paragraph("Department of Computer Science, University of York",
                  S["cover_muted"]),
    ])
    if not FINAL_MODE:
        story.extend([
            Spacer(1, 0.8 * cm),
            Paragraph("<b>REVIEW DRAFT - NOT FOR SUBMISSION</b>",
                      S["cover_text"]),
        ])
    story.append(PageBreak())
    return story


def build(name):
    relative, title = REPORTS[name]
    source = ROOT / relative
    if not source.exists():
        print("MISSING:", source)
        return

    output = OUT / (f"{name}.pdf" if FINAL_MODE else f"{name}-preview.pdf")
    label = f"Team 7 (Nuketown) | Goose Patrol | {name}"
    if not FINAL_MODE:
        label += " | Review draft"

    def footer(canvas, doc):
        if doc.page == 1:
            return
        canvas.saveState()
        canvas.setStrokeColor(TABLE_GRID)
        canvas.setLineWidth(0.4)
        canvas.line(SIDE, FOOTER_BASELINE + 11, PAGE_W - SIDE,
                    FOOTER_BASELINE + 11)
        canvas.setFont("Helvetica", 10)
        canvas.setFillColor(MUTED)
        canvas.drawString(SIDE, FOOTER_BASELINE, label)
        canvas.drawRightString(PAGE_W - SIDE, FOOTER_BASELINE,
                               f"Page {doc.page}")
        canvas.restoreState()

    doc = SimpleDocTemplate(
        str(output), pagesize=A4,
        leftMargin=SIDE, rightMargin=SIDE,
        topMargin=TOP, bottomMargin=BOTTOM,
        title=f"{name} - {title} - Goose Patrol",
        author="Team 7 (Nuketown)",
        subject="ENG1 Assessment 2",
        creator="tools/build_reports.py",
    )

    text = source.read_text(encoding="utf-8")
    body_text, refs = text, ""
    match = re.search(r"^## References\s*$", text, flags=re.M)
    if match:
        body_text, refs = text[:match.start()], text[match.start():]

    story = cover(name, title)
    story.extend(render_markdown(body_text))
    if name == "Risk2":
        add_risk_register(story)
    if name == "Arch2":
        add_diagrams(story)
    if refs:
        story.extend(render_markdown(refs))

    doc.build(story, onFirstPage=footer, onLaterPages=footer)
    print("GENERATED:", output.relative_to(ROOT))


if __name__ == "__main__":
    selected = sys.argv[1:] or list(REPORTS)
    unknown = [n for n in selected if n not in REPORTS]
    if unknown:
        sys.exit(f"Unknown report(s): {', '.join(unknown)}")
    for report in selected:
        build(report)
