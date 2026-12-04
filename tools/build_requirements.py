"""Build the consolidated A2 requirements specification."""

from pathlib import Path
import csv

root = Path("docs/requirements")

statements = """
UR_AVATAR|Control an avatar representing a University of York student.
UR_GEESE|Deal with hungry geese approaching the player.
UR_INVENTORY|Use inventory items during gameplay to disperse geese.
UR_FEED|Feed geese to satisfy their hunger.
UR_GROUP|Interact with individual geese and groups.
UR_WIN_CONDITION|Satisfy all required geese within the time limit.
UR_TIMER|View the remaining time of the five-minute session.
UR_RESULT|Receive a win or loss outcome within five minutes.
UR_PAUSE|Pause gameplay at any time and start in a paused state.
UR_COUNTERS|View item-use and triggered-event counts.
UR_CONTROLS|Control the avatar using keyboard and mouse.
UR_MAP|Explore a map resembling Campus East.
UR_BOUNDS|Remain within map boundaries and respect solid obstacles and geese.
UR_EVENTS|Discover hidden events affecting the player or geese.
UR_WAVES|Experience multiple waves of geese.
UR_ACCESS|Understand gameplay without relying solely on colour or sound.
UR_NO_EXPERIENCE|Complete the game without prior genre experience.
UR_NONVIOLENT|Interact with geese without violence.
UR_PLAYABLE|Play on Windows, macOS and Linux without obvious defects.
UR_NO_DATA|Avoid saving or transmitting personal data; inherited requirement excludes leaderboards.
UR_THEME|Experience a humorous, family-friendly university theme.
UR_MAINTENANCE|Support maintenance and patches after release.
UR_RESTART|Restart after winning or losing.
UR_STATS|Encounter geese with different characteristics.
UR_DIFFICULTY|Start at low difficulty with possible higher-level unlocking.
UR_SCORE|Receive a score after each game.
UR_MAP_ITEMS|Collect usable items from the map.
UR_TOKENS|Optionally receive tokens for purchasing items.
UR_MUSIC|Experience appropriate music and sound effects.
FR_AVATAR|Provide a controllable character avatar.
FR_CONTROLS|Support WASD movement and mouse-based item use.
FR_START_PAUSED|Start each session paused until the player is ready.
FR_PAUSE_KEY|Provide a pause control that freezes gameplay and its timer.
FR_TIMER|Display a five-minute countdown.
FR_COUNTERS|Display the number of items used and events triggered.
FR_START_INVENTORY|Provide at least five initial item types under the proposed A2 extension.
FR_SINGLE_TARGET|Provide an item that satisfies one goose.
FR_MULTI_TARGET|Provide an item that satisfies multiple geese.
FR_ENEMY|Simulate hungry geese approaching the player for food.
FR_WAVES|Provide a predetermined number of goose waves.
FR_WAVE_COMPLETE|Detect when all geese in a wave are satisfied.
FR_JUDGEMENT|Display victory when the objective is met or defeat when time expires; early composure-based defeat requires review.
FR_EVENTS|Provide at least five distinct hidden events under the proposed A2 extension.
FR_EVENT_EFFECT|Provide beneficial and adverse hidden-event effects.
FR_EVENT_HINT|Allow hints without revealing the event effect.
FR_CAMPUS_MAP|Provide a map resembling Campus East.
FR_POCKET_MAP|Display a mini-map.
FR_REPLAY|Allow another game after a win or loss.
FR_PICKUP_ITEMS|Provide randomly spawned collectible items, including at least five additional types under the proposed A2 extension.
FR_SCORE|Calculate a score using remaining time, item use and event management.
FR_LEVELS|Provide selectable difficulty levels.
FR_GOOSE_VAR|Vary goose speed, hunger, size and resistance.
FR_BOSS|Provide geese with substantially higher statistics.
FR_TOKENS|Optionally provide tokens that unlock items.
FR_MUSIC|Provide playful music and sound effects.
QR_PLATFORM|Run from one executable JAR on Windows, macOS and Linux.
QR_DEV_SOFTWARE|Use JDK 17, Gradle and libGDX.
QR_STABLE|Complete normal gameplay without crashing.
QR_NO_DATA|Avoid save files and network connections containing user data; leaderboard reconciliation remains pending.
QR_LICENSING|Use properly licensed third-party assets.
QR_ALERT|Provide visual and audible warnings before threatening goose approaches; revised terminology requires review.
QR_ACCESS_CUES|Communicate important cues using at least two of colour, sound and text.
QR_NEWBIE|Enable inexperienced players to win easy mode within two attempts.
QR_WINNABLE|Achieve an observed easy-mode win rate above 80 percent.
QR_AVOID_EXTREME|Limit adverse event effects to 50 percent and single item use to at most ten geese.
QR_PROGRESSION|Advance waves after clearance or a specified countdown.
QR_OBJECTIVES|Display remaining waves and geese in bold text above font size 15.
QR_OUT_OF_BOUNDS|Prevent movement beyond the playable area.
QR_COLLISION|Prevent movement through buildings, obstacles and geese.
QR_THEMATIC|Maintain university-themed sprites and environments.
QR_NO_HARM|Ensure no animation depicts injury to any character.
QR_EXTENSIBLE|Support new items, events and goose types; adding an item should require only one new class.
QR_DOCUMENTATION|Document classes and methods using Javadoc, with class headers for all classes.
QR_BONUS_SCORE|Reward effective item and event use, combinations, early completion and wave clearance.
FR_ACHIEVEMENTS|Detect defined achievements and apply specified score adjustments.
FR_LEADERBOARD|Display the five highest scores and player-selected names, subject to privacy clarification.
"""

mapping = dict(
    line.split("|", 1)
    for line in statements.strip().splitlines()
)

with (root / "requirements-register.csv").open(
        newline="") as f:
    records = list(csv.DictReader(f))

assert set(mapping) == {r["ID"] for r in records}

out = root / "requirements-statements.csv"

with out.open("w", newline="") as f:
    writer = csv.writer(f)
    writer.writerow([
        "ID", "Requirement", "Priority",
        "A1 Reported", "A2 Decision"
    ])

    for r in records:
        writer.writerow([
            r["ID"], mapping[r["ID"]],
            r["Priority"], r["A1 Reported"],
            r["A2 Decision"]
        ])

print("Consolidated requirements:", len(records))
print("Generated:", out)
