# Assessment 2 website documents

Add the team's completed PDF reports here. The website build copies PDFs to
`docs/assessment2/` and replaces each matching Pending entry with its download link:

| Report | Filename |
| --- | --- |
| Change report | `Change2.pdf` |
| Implementation | `Impl2.pdf` |
| Software testing | `Test2.pdf` |
| User evaluation | `Eval2.pdf` |
| Continuous integration | `CI2.pdf` |

For updated versions of the inherited requirements, architecture, planning and risk
documents, this website uses `Req2.pdf`, `Arch2.pdf`, `Plan2.pdf` and `Risk2.pdf`.
These four names are a project convention, not additional filenames prescribed by
the assessment paper. If a document needs no changes, state and justify that in
`Change2.pdf` and adjust the relevant website entry to link to the unchanged version.

Keep the original A1 reports in `docs/assessment1/`. Their original public URLs
(`docs/Req1.pdf`, etc.) are retained. Reference the precise original and updated
URLs in the change report, as required by Assessment 2 section 3.2, item 2(b).

Markdown manual test cases go in `docs/testing/`, with attachments in that directory
or its `images/` subdirectory. The website creates an index linking each note.
Automated test results are published from `core/build/reports/tests/test/` and
coverage from `core/build/reports/jacoco/test/html/` when those reports exist.

Do not put student IDs or exam numbers in the website content. Review new reports
and test notes for personal information before committing them for publication.
