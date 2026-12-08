# Persistent leaderboard update

## 2026-12-08 — Persistent leaderboards

### Customer clarification
- CD01: Leaderboards must persist across game sessions.
  This supersedes the inherited prohibition on storing data
  specifically for leaderboard functionality.
- CD07: Composure is an acceptable gameplay mechanic.
- CD08: Rounds may end before five minutes through victory
  or defeat, including composure depletion.

### Implementation
- Local persistent top-five rankings for each difficulty.
- Only player-selected nicknames and scores are stored.
- No network transmission or online account required.
- Rankings are restored when the application starts.
- Invalid stored entries are skipped.
- Failed saves restore the previous in-memory ranking.
- Updated player-facing storage information.

### Verification
- Java 17: 541 automated tests passed.
- Zero failures, errors or skipped tests.
- Nine additional persistence and failure-handling tests.
- Developer reported successful manual gameplay verification.
- Independent user evaluation and cross-platform graphical
  verification remain outstanding.
- Save failure handling is not a guarantee of atomic disk writes.

### Contribution
Qian Cao implemented and tested the changes with AI assistance.
