import os
from pathlib import Path
from xml.sax.saxutils import escape
import re
import csv

from reportlab.platypus import (
    SimpleDocTemplate, Paragraph, Spacer,
    PageBreak, Table, TableStyle, Image, KeepTogether
)
from reportlab.lib.styles import (
    getSampleStyleSheet, ParagraphStyle
)
from reportlab.lib import colors
from reportlab.lib.pagesizes import A4
from reportlab.lib.units import cm
from PIL import Image as PILImage

ROOT = Path(__file__).resolve().parents[1]
FINAL_MODE = os.environ.get("GOOSE_FINAL_REPORTS") == "1"
OUT = ROOT / ("docs/assessment2" if FINAL_MODE else "docs/report-previews")
OUT.mkdir(parents=True, exist_ok=True)

REPORTS = {
    "Req2": "docs/requirements/req2-draft.md",
    "Arch2": "docs/architecture/a2/arch2-draft.md",
    "Plan2": "docs/planning/plan2-draft.md",
    "Risk2": "docs/risk/risk2-draft.md",
    "Change2": "docs/changes/change2-draft.md",
    "Impl2": "docs/implementation/impl2-draft.md",
    "Test2": "docs/testing/test2-draft.md",
    "CI2": "docs/ci/ci2-draft.md",
    "Eval2": "docs/evaluation/eval2-draft.md",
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

styles = getSampleStyleSheet()

styles.add(ParagraphStyle(
    name="ReportBody",
    fontName="Helvetica",
    fontSize=11,
    leading=12.5,
    spaceAfter=2
))

styles.add(ParagraphStyle(
    name="ReportTable",
    fontName="Helvetica",
    fontSize=10,
    leading=11.5
))

styles.add(ParagraphStyle(
    name="ReportHeading",
    fontName="Helvetica-Bold",
    fontSize=13,
    leading=15,
    spaceBefore=5,
    spaceAfter=4,
    keepWithNext=True
))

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
        safe = escape(url, {'"': '&quot;'})
        return (
            f'<link href="{safe}" color="#24558A">'
            f'{escape(label)}</link>'
        )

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
            parts.append(
                '<font name="Courier">'
                + escape(match.group(5))
                + '</font>'
            )

        cursor = match.end()

    parts.append(escape(text[cursor:]))
    return "".join(parts)


def table_widths(rows, width):
    headers = [
        cell.getPlainText().strip().lower()
        for cell in rows[0]
    ]

    if headers == ["id", "requirement", "priority", "a1", "a2 decision"]:
        return [width * x for x in (0.27, 0.42, 0.11, 0.06, 0.14)]

    weights = []

    for header in headers:
        if header in ("id", "requirement id"):
            weight = 1.8
        elif any(x in header for x in (
            "description", "statement", "requirement",
            "rationale", "mitigation", "evidence"
        )):
            weight = 3.2
        elif "priority" in header:
            weight = 0.9
        else:
            weight = 1.4

        weights.append(weight)

    total = sum(weights)
    return [width * w / total for w in weights]


def footer(canvas, doc):
    canvas.saveState()
    canvas.setFont("Helvetica", 9)
    canvas.drawString(
        1.5 * cm, 0.8 * cm,
        "Team 7 | Goose Patrol" if FINAL_MODE else "Team 7 | Goose Patrol | Review draft"
    )
    canvas.drawRightString(
        A4[0] - 1.5 * cm,
        0.8 * cm,
        str(doc.page)
    )
    canvas.restoreState()

def render_markdown(source):
    story = []
    lines = source.splitlines()
    i = 0

    while i < len(lines):
        line = lines[i].strip()

        if not line:
            i += 1
            continue

        if line.startswith("|"):
            rows = []

            while i < len(lines):
                raw = lines[i].strip()

                if not raw.startswith("|"):
                    break

                cells = raw.strip("|").split("|")

                if not all(
                    re.fullmatch(r"[:\-\s]+", c)
                    for c in cells
                ):
                    rows.append([
                        Paragraph(
                            inline(c.strip()),
                            styles["ReportTable"]
                        )
                        for c in cells
                    ])

                i += 1

            if rows:
                width = A4[0] - 3 * cm - 12
                table = Table(
                    rows,
                    colWidths=table_widths(rows, width),
                    repeatRows=1
                )

                table.setStyle(TableStyle([
                    ("BACKGROUND", (0,0), (-1,0),
                     colors.HexColor("#e6edf3")),
                    ("VALIGN", (0,0), (-1,-1), "TOP"),
                    ("GRID", (0,0), (-1,-1), 0.3,
                     colors.HexColor("#c4cbd2")),
                    ("TOPPADDING", (0,0), (-1,-1), 1.5),
                    ("BOTTOMPADDING", (0,0), (-1,-1), 1.5),
                ]))

                story.append(table)
                story.append(Spacer(1, 4))

            continue

        # Explicit assessment section page break
        if line.startswith("## 5b."):
            story.append(PageBreak())

        if line.startswith("#"):
            story.append(Paragraph(
                inline(line.lstrip("#").strip()),
                styles["ReportHeading"]
            ))

        elif line.startswith("- "):
            story.append(Paragraph(
                inline(line[2:]),
                styles["ReportBody"],
                bulletText="•"
            ))

        else:
            paragraph_lines = [line]

            while i + 1 < len(lines):
                following = lines[i + 1].strip()

                if (
                    not following
                    or following.startswith(("#", "|", "- "))
                ):
                    break

                paragraph_lines.append(following)
                i += 1

            story.append(Paragraph(
                inline(" ".join(paragraph_lines)),
                styles["ReportBody"]
            ))

        i += 1

    return story

def add_diagrams(story):
    diagrams = ROOT / "docs/architecture/a2/rendered"

    for name in [
        "component-overview", "class-core",
        "class-world", "class-items-results",
        "activity-start", "activity-round",
        "sequence-scoring", "sequence-ranking"
    ]:
        path = diagrams / f"{name}.png"
        print_pdf = diagrams.parent / "print-diagrams" / f"{name}.pdf"
        if print_pdf.is_file():
            import fitz
            with fitz.open(print_pdf) as pdf:
                page = pdf[0]
                pix = page.get_pixmap(matrix=fitz.Matrix(3, 3))
                path = print_pdf.with_suffix(".png")
                pix.save(str(path))

        if not path.exists():
            continue

        story.append(PageBreak())

        story.append(Paragraph(
            name.replace("-", " ").title(),
            styles["ReportHeading"]
        ))

        with PILImage.open(path) as img:
            w, h = img.size

        scale = min(
            (A4[0] - 3 * cm - 12) / w,
            (A4[1] - 5 * cm - 12) / h
        )

        story.append(Image(
            str(path),
            width=w * scale,
            height=h * scale
        ))

for name, relative in REPORTS.items():
    source = ROOT / relative

    if not source.exists():
        print("MISSING:", source)
        continue

    output = OUT / (f"{name}.pdf" if FINAL_MODE else f"{name}-preview.pdf")

    doc = SimpleDocTemplate(
        str(output),
        pagesize=A4,
        leftMargin=1.5 * cm,
        rightMargin=1.5 * cm,
        topMargin=1.5 * cm,
        bottomMargin=1.5 * cm
    )

    story = [
        Spacer(1, 3 * cm),
        Paragraph(
            "GOOSE PATROL",
            styles["Title"]
        ),
        Paragraph(
            f"{name} | Assessment 2",
            styles["Heading1"]
        ),
        Spacer(1, 0.7 * cm),
        Paragraph(
            "Team 7 (Nuketown)",
            styles["ReportBody"]
        ),
        Paragraph(
            "University of York | Engineering 1",
            styles["ReportBody"]
        ),
        Spacer(1, 0.7 * cm),
    ]

    for member in MEMBERS:
        story.append(Paragraph(
            member, styles["ReportBody"]
        ))

    story.extend([
        Spacer(1, 1 * cm),
        Paragraph(
            "Assessment 2" if FINAL_MODE else "REVIEW DRAFT - NOT FOR SUBMISSION",
            styles["ReportHeading"]
        ),
        PageBreak()
    ])

    story.extend(render_markdown(
        source.read_text(encoding="utf-8")
    ))

    if name == "Risk2":
        story.append(Spacer(1, 8))
        story.append(Paragraph(
            "Detailed risk register",
            styles["ReportHeading"]
        ))

        risk_path = ROOT / "docs/risk/risk-register.csv"

        with risk_path.open(newline="") as f:
            for risk in csv.DictReader(f):
                entry = []
                entry.append(Paragraph(
                    inline(risk["ID"] + " - " + risk["Risk"]),
                    styles["ReportHeading"]
                ))

                for label, value in [
                    ("Baseline likelihood / severity",
                     risk["A1 Likelihood"] + " / " +
                     risk["A1 Severity"]),
                    ("Updated likelihood / severity",
                     risk["A2 Likelihood"] + " / " +
                     risk["A2 Severity"]),
                    ("Risk priority",
                     risk["A2 Risk Score"] + " / " +
                     risk["A2 Risk Level"]),
                    ("Proposed owner role",
                     risk["Proposed Owner Role"]),
                    ("Mitigation", risk["Mitigation"]),
                    ("Evidence", risk["Current Evidence"]),
                    ("Owner", risk["Owner"]),
                    ("Review status", risk["Review Status"])
                ]:
                    if label == "Risk priority":
                        palette = {
                            "Low": "#D1FAE5",
                            "Medium": "#FEF08A",
                            "High": "#FED7AA",
                            "Critical": "#FECACA"
                        }
                        priority_style = styles["ReportBody"].clone(
                            "RiskPriority"
                        )
                        priority_style.backColor = colors.HexColor(
                            palette[risk["A2 Risk Level"]]
                        )
                        entry.append(Paragraph(
                            inline("**" + label + ":** " + value),
                            priority_style
                        ))
                    else:
                        entry.append(Paragraph(
                            inline("**" + label + ":** " + value),
                            styles["ReportBody"]
                        ))
                story.append(KeepTogether(entry))

    if name == "Arch2":
        add_diagrams(story)

    doc.build(
        story,
        onFirstPage=footer,
        onLaterPages=footer
    )

    print("GENERATED:", output.name)
