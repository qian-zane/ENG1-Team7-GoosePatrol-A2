# Version management and evaluation baseline

Date: 2026-12-08
Contributor: Qian Cao

The project previously retained the inherited 1.0.0 version
despite substantial A2 development.

The new v1.6.0 version identifies the intended evaluation baseline.
Gradle projectVersion supplies the executable filename, runtime
version resource and manifest metadata. Website packaging publishes
the current versioned executable and retains the legacy URL.

The local leaderboard label was corrected to reflect persistence.
Existing leaderboard data and historical Git tags are unchanged.

Historical reports retain their original version references.
Release publication follows successful CI and deployment verification.
Independent evaluation and licensing acceptance remain outstanding.

AI assisted implementation and documentation.

## Version migration verification

The initial migration passed 555 Java tests and six website
packaging tests but failed runtime version metadata validation.

The generated resource was simplified to contain the exact
Gradle version string without newline escaping.

Historical milestone labels were added retrospectively.
Actual Git commits and merged pull requests provide the
underlying chronological evidence.

## Successful local verification

- Java tests: 555
- Failures, errors and skipped tests: 0
- Website packaging tests: 6 passed
- Runtime version: 1.6.0
- JAR SHA-256: a6701f9a609789668ffb76a0a491de5bf56c6156456f50f0e77d394812abc213
- Canonical and compatibility downloads: identical
- Website version and download links: verified locally

Remote CI, deployment and graphical version display
require separate confirmation.

## Website version history

The website publishes the curated changelog and links to
the actual Git and pull request history. Historical milestones
are distinguished from formal releases.

The initial commit was blocked by trailing whitespace.
Formatting was corrected without changing gameplay behaviour.

Website regression testing detected three broken changelog
links in minimal test fixtures without CHANGELOG.md.
A fallback version page was added to preserve navigation.
The full repository continues to publish the actual changelog.
