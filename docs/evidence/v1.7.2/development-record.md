# v1.7.2 Candidate — Dynamic Weather

## Development date
10 December 2026

## Contributor
Qian Cao

## Baseline
Verified v1.7.1 candidate, preserved separately.

## Development iterations

1. Replaced the static rain presentation with a procedural
   pixel-art storm cloud and slow movement.

2. Prototyped five persistent moving clouds distributed
   throughout the campus.

3. Developer playtesting identified excessive visual
   obstruction from multiple simultaneous clouds.

4. Reduced the system to one smaller, translucent cloud
   with intermittent random appearances.

5. Further playtesting identified an unwanted opening
   cloud. The original hidden rain event provided a
   separate activation path.

6. Introduced a 30-second opening grace period,
   coordinated the two weather activation paths and
   relocated the original rain discovery.

7. Developer reported satisfaction with the final
   visual behaviour and selected this iteration.

## Final design

- Maximum one rendered storm cloud.
- No rain-cloud activation during the opening grace period.
- Random weather initially scheduled after 30–60 seconds.
- Ambient cloud duration: 15–25 seconds.
- Subsequent ambient intervals: 30–60 seconds.
- Slow movement: 12–18 world units per second.
- Boundary reflection.
- Reduced cloud size and opacity.
- Ambient weather is visual only.
- Original hidden rain retains its local puddle slowdown.
- Original hidden-event collection structure is retained.
- Procedural graphics require no additional external assets.

## Rationale

Intermittent weather provides environmental variety without
the sustained visual obstruction observed in the five-cloud
prototype. The opening grace period protects early gameplay
readability.

## Evidence limitations

Developer playtesting is user-reported, not independently
observed. Automated tests cover the ambient weather model;
they do not independently establish every GameScreen
integration behaviour.

No retrospective screenshots have been fabricated.
Independent participant evaluation remains outstanding.

## AI assistance

ChatGPT assisted with implementation proposals, patch scripts,
regression test drafting and documentation. The contributor
executed the changes locally, evaluated successive prototypes
and selected the final design.
