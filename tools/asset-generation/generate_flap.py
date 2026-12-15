import math
import random
import struct
import wave
from pathlib import Path

rng = random.Random(173)
rate = 22050
duration = 0.24
samples = []
filtered = 0.0

for i in range(int(rate * duration)):
    t = i / rate
    filtered = 0.78 * filtered + 0.22 * rng.uniform(-1, 1)
    envelope = min(1, t / 0.015) * math.exp(-13 * t)
    pulse = 0.65 + 0.35 * math.sin(2 * math.pi * 14 * t)
    sound = filtered * envelope * pulse * 0.32
    samples.append(int(max(-1, min(1, sound)) * 32767))

target = Path(__file__).resolve().parents[2] / "assets/audio/flap.wav"

with wave.open(str(target), "wb") as f:
    f.setnchannels(1)
    f.setsampwidth(2)
    f.setframerate(rate)
    f.writeframes(struct.pack("<" + "h" * len(samples), *samples))

print("Generated:", target)
