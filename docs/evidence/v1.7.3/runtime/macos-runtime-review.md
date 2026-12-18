# v1.7.3 macOS short-duration runtime review

Date: 2026-12-15
Environment: macOS 27.2.1, arm64, Temurin Java 21.0.13.
Duration: 317 seconds.
Exit code: 0.
Published JAR SHA256 verification: passed.

The 32 samples were transcribed from the recorded
terminal monitoring output.

## Observations

- Committed JVM heap remained at 264192 KiB.
- Maximum sampled heap usage was 149584 KiB.
- Maximum sampled RSS was 451696 KiB.
- Final sampled RSS was 435856 KiB.
- Repeated reductions in heap usage were observed.
- RSS increased during initial execution and subsequently
  stabilised within the observed session.
- No fatal exception or abnormal termination was recorded.
- A macOS IMKCFRunLoopWakeUpReliable diagnostic appeared;
  execution continued and exited normally.

## Limitations

This is a short developer runtime observation, not a
completed 30-minute endurance test or proof of absence
of memory leaks. FPS was not measured.

The developer reported executing the functional checklist.
Individual expected-versus-actual outcomes require
confirmation before acceptance is recorded.

Java 17 interactive compatibility and Windows/Linux
runtime acceptance remain separate checks.
