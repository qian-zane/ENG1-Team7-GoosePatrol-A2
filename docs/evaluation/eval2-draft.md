# Eval2: User Evaluation

## 5a. Evaluation method and rationale

### Recruitment and testing environment

Participants were recruited through direct invitations
to students from other teams in the ENG1 classroom.
Teaching staff were also invited to try the game and
provide supplementary feedback. Staff feedback is
treated separately from the student evaluation sample.

Testing took place in the classroom using either
team members' computers or participants' own computers.
This provided a practical setting for evaluating the
game with its intended student audience.

Five participants provided recorded consent and
completed questionnaires. All five reported no previous
experience of Goose Patrol. Four sessions took place
on 9 December and one on 14 December 2026.

### Method, tools and procedure

The formative evaluation combined observed gameplay,
gameplay outcome records and a post-session questionnaire.

Participants played the game and interacted with its
controls, objectives, inventory, warnings and difficulty
settings. Evaluators recorded gameplay outcomes,
attempts, difficulties and usability observations.
Participants subsequently provided questionnaire ratings
and qualitative feedback.

The evaluation tools comprised the playable game,
desktop or laptop computers, structured observation
records and a questionnaire using five-point ratings
and participant-reported problem severity.

Direct observation was chosen to identify practical
interaction difficulties that satisfaction ratings
alone might overlook. Questionnaires captured users'
own perceptions, while gameplay outcomes provided
behavioural evidence of learnability and difficulty.

### Recorded gameplay outcomes

| Participant | Difficulty | Attempts | Outcome |
|---|---|---|---|
| P01 | Normal | 2 | Win |
| P02 | Easy | 1 | Win |
| P03 | Easy | 3 | Win |
| P04 | Easy | 1 | Win |
| P05 | Normal | 2 | Loss |

Four of five participants achieved a victory.
All three Easy-mode participants eventually won,
including two who won on their first attempt.
All five respondents considered the difficulty
appropriate. These results provide preliminary
evidence of accessibility for inexperienced players.

### Ethics and limitations

Participant identifiers are anonymised, and raw
questionnaires and consent records remain private.
The recorded game version is 1.7; the exact patch
revision requires confirmation.

Round outcomes and attempts are available, although
individual task completion, assistance and timing
records are incomplete. The five completed records
provide useful formative evidence but fall short of
the seven-user target. Two further complete evaluations
and confirmation of individual group-member participation
remain outstanding.

## 5b. Findings and participant-rated severity

### Questionnaire results

| Evaluation measure | Mean / 5 |
|---|---|
| Understanding objectives | 4.4 |
| Learning controls | 3.4 |
| Inventory selection and use | 3.8 |
| Understanding screen information | 3.8 |
| Recognising goose warnings | 4.4 |
| Understanding items and hidden events | 3.0 |
| Menus and pause | 4.2 |
| Enjoyment | 4.6 |

The five responses indicate strong enjoyment and
objective clarity. Understanding item and event
effects was the weakest area, followed by learning
the controls.

### Usability problems

| Participant | Reported problem | Maximum severity |
|---|---|---|
| P01 | Health indication unclear | 1 |
| P02 | Supply obstruction and cooldown concern | 2 |
| P02 | Trackpad aiming difficulty | Not separately rated |
| P03 | Problem indicated without description | 0 |
| P04 | Minimap obscures supply station | 3 |
| P05 | Simpler control instructions suggested | 0 |

Severity values are participant-reported maximum
ratings, rather than separate ratings assigned to
every individual problem. P03's response is internally
inconsistent and is retained without reinterpretation.

Additional observer notes identified difficulty
locating oats, insufficient time to read item effects,
tutorial navigation difficulties and uncertainty among
inexperienced players.

### Evaluation-driven improvement

Two participants independently identified supply
station obstruction. P04 assigned the highest
recorded severity of 3.

The supply station placement and label were corrected
in v1.7.3 through commit 0f0dac7 and PR74.
The correction retained the existing resupply
interaction while improving visibility.

Developer visual verification and automated
regression testing passed. The subsequent v1.7.4
candidate also passed targeted developer checks
covering the supply station and core gameplay.

Independent user retesting is still required.
The remaining evaluations should prioritise supply
visibility, control instructions and understanding
item effects.
