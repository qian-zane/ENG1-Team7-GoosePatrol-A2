# Quality Requirements Acceptance Review

Status: Proposed verification supplement.

## UR_NONVIOLENT and QR_NO_HARM

- No physical injury is depicted.
- Goose approaches do not cause bodily injury.
- Player feedback represents loss of composure.
- Round termination does not depict death.
- All relevant animations require visual inspection.

## UR_NO_DATA and QR_NO_DATA

- No personal information is requested.
- No leaderboard data is transmitted.
- Session rankings are not persisted to disk.
- Fictional nicknames are used during evaluation.

The inherited prohibition on leaderboards remains
unresolved pending client clarification.

## QR_NEWBIE

Record inexperienced participants' first and second
attempts on Easy difficulty.

The inherited criterion requires all relevant testers
to win within these attempts.

## QR_WINNABLE

Calculate Easy-mode wins divided by completed attempts.

The inherited threshold is greater than 80 percent.
Report the sample size and any assistance.

## QR_PLATFORM

Launch the executable JAR on Windows, macOS and Linux.

Confirm that the initial paused gameplay screen is
reachable on each platform.

Automated build success is supporting evidence but
does not establish interactive runtime compatibility.

## QR_EXTENSIBLE

Inspect the steps required to introduce an item.

The inherited criterion requires a new item to be
introduced through one new class without modifying
existing classes.

Any required catalogue or registration changes must
be reported as a remaining limitation.

## QR_DOCUMENTATION

Audit Java class-level Javadoc coverage.

The inherited fit criterion requires 100 percent
of classes to have a Javadoc header.

Do not treat ordinary inline comments as Javadoc.

## QR_LICENSING

Verify asset provenance, permitted redistribution,
required attribution and dependency licence obligations.

Unresolved licence questions must remain visible.

## FR_JUDGEMENT

The inherited outcome rules describe victory when
all geese are satisfied and defeat when time expires.

Composure-based early defeat is an additional
implemented rule requiring acceptance review.
