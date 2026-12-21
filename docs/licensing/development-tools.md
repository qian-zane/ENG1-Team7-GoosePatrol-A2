# Development tool licensing review

Development tools are distinguished from libraries and
assets redistributed with the executable.

| Tool | Version | Licence reference |
|---|---|---|
| Eclipse Temurin | 17.0.21 | GPL-2.0 with Classpath Exception |
| Gradle | 9.3.0 | Apache-2.0 |
| JUnit | 5.10.3 | EPL-2.0 |
| Mockito | 5.14.2 | MIT |
| JaCoCo | 0.8.13 | EPL-2.0 |
| Graphviz | 16.1.2 | EPL-1.0, subject to installed distribution |
| Python | 3.9.6 | PSF licence |
| ReportLab | 4.2.5 | BSD |
| Pillow | 11.3.0 | HPND |
| pypdf | 5.9.0 | BSD-3-Clause |
| PyMuPDF | 1.26.5 | AGPL-3.0 or commercial |
| python-pptx | 1.0.2 | MIT |
| Git | 2.54.0 | GPL-2.0 |

## Suitability

Gradle supports repeatable dependency resolution and builds.
JUnit, Mockito and JaCoCo support regression verification.
Graphviz supports reproducible architecture diagrams.
Python and its document libraries support report generation,
evidence processing and website publication.

## Review limitations

Versions were observed in build configuration or local
tool output. Licence identifiers are preliminary references
and require confirmation against version-specific notices.

Development-tool use does not establish permission to
redistribute bundled game assets or native dependencies.

PyMuPDF is used for document inspection. Its distribution
and integration obligations require separate consideration
if the tool or a combined application is redistributed.

This review does not constitute final licensing clearance.
