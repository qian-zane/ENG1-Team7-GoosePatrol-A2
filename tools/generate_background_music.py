import math
import wave
import struct
from pathlib import Path

RATE = 22050
BEAT = 60 / 112

chords = [
    (60, 64, 67),
    (57, 60, 64),
    (53, 57, 60),
    (55, 59, 62),
    (60, 64, 67),
    (64, 67, 71),
    (53, 57, 60),
    (55, 59, 62),
]

melody = [
    72, 76, 79, 76, 74, 72, 69, 72,
    77, 76, 72, 69, 71, 74, 79, 74,
    76, 79, 84, 79, 76, 74, 71, 76,
    77, 81, 77, 72, 74, 71, 67, 71,
]

samples = [0.0] * round(32 * BEAT * RATE)

def note(pitch, start, duration, volume):
    frequency = 440 * 2 ** ((pitch - 69) / 12)
    offset = round(start * RATE)
    length = round(duration * RATE)

    for i in range(length):
        t = i / RATE
        envelope = max(0, min(
            1, t / 0.015,
            (duration - t) / 0.08
        ))
        phase = 2 * math.pi * frequency * t
        value = (
            math.sin(phase)
            + 0.20 * math.sin(2 * phase)
            + 0.08 * math.sin(3 * phase)
        )
        if offset + i < len(samples):
            samples[offset + i] += (
                value * envelope * volume
            )

for i, pitch in enumerate(melody):
    note(pitch, i * BEAT, BEAT * 0.78, 0.12)

for i, chord in enumerate(chords):
    start = i * 4 * BEAT
    for j in range(4):
        note(
            chord[j % 3] - 12,
            start + j * BEAT,
            BEAT * 0.75,
            0.07
        )
    for pitch in chord:
        note(pitch, start, BEAT * 3.8, 0.025)

path = Path("assets/audio/background.wav")
path.parent.mkdir(parents=True, exist_ok=True)

with wave.open(str(path), "wb") as output:
    output.setnchannels(1)
    output.setsampwidth(2)
    output.setframerate(RATE)
    output.writeframes(b"".join(
        struct.pack("<h", int(
            max(-1, min(1, value)) * 32767
        ))
        for value in samples
    ))

print("Generated:", path)
