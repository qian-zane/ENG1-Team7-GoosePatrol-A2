# Dependency replacement and distribution review

The application uses a Gradle desktop fat-JAR build.
JLayer 1.0.1-gdx and JOrbis 0.0.17 source archives
are retained in dependency-sources/.

A recipient can obtain the application source, modify
the relevant dependency source and configure Gradle to
use a locally rebuilt dependency instead of the original
module, then rebuild with:

    ./gradlew --no-daemon lwjgl3:jar

The dependency substitution must exclude the original
module to prevent duplicate classes.

OpenAL Soft is distributed through LWJGL native
libraries. Replacement requires a compatible native
library for the relevant operating system and architecture.

These are proposed replacement procedures, not verified
relinking instructions. Exact OpenAL source correspondence,
complete LGPL obligations and practical replacement tests
remain outstanding under issue 22.

FreeType 2.13.3 licence and source revision are archived
under upstream/. Applicable third-party rights are retained.

## Verified Java classpath replacement mechanism

Verified on 15 December 2026 using Java 21.0.13.

- JLayer 1.0.1-gdx: MP3Decoder loaded from external JAR.
- JOrbis 0.0.17: Info loaded from external JAR.
- Both class-loading checks passed.
- LWJGL OpenAL replacement property confirmed by javap.

Example macOS launch command:

    java -XstartOnFirstThread -cp "jlayer.jar:jorbis.jar:GoosePatrol-1.7.4.jar" uk.ac.york.eng1.goosepatrol.lwjgl3.Lwjgl3Launcher

External dependency JARs take precedence over bundled classes.
On Windows, use semicolons instead of colons and omit
-XstartOnFirstThread.

Class loading is verified; modified-library gameplay and
native OpenAL replacement remain untested.

## OpenAL Soft native verification

Verified on 16 December 2026 using Temurin Java
17.0.21 on macOS ARM64.

- LWJGL dependency version: 3.4.3.
- Native OpenAL Soft version: 1.25.2.
- Runtime version: 1.1 ALSOFT 1.25.2.
- Bundled library initialization: PASS.
- Explicit external library path initialization: PASS.
- Extracted ARM64 native library SHA256:
  a900a80458fa8a856c685eb7bdfbb2a5af359abfd3b902e21ff887c1eae1af32

Upstream source archive:
https://github.com/kcat/openal-soft/archive/refs/tags/1.25.2.tar.gz

The upstream release source and its checksum are retained
under upstream/. Exact correspondence to LWJGL build
patches and configurations remains to be established.

The external-path test used the original native binary.
A separately rebuilt or modified library has not yet
been verified. Full LGPL compliance is not asserted.

## Independent OpenAL build attempt: 16 December 2026

The first build failed in CoreAudio callbacks because
the Apple SDK enforced nonblocking function effects.
A targeted -Wno-error=function-effects compiler flag
was used for a compatibility retry.

Independent build and initialization result: FAILED.

Evidence: docs/evidence/v1.7.4/java17-final-review/.

This does not establish exact LWJGL build correspondence,
full gameplay compatibility or complete LGPL compliance.

## LWJGL-specific OpenAL source archive

Reviewed: 16 December 2026.

The LWJGL-CI OpenAL Soft repository provides the tag
LWJGL-3.4.3 at commit:

b874cc37a1ea0c094e7d369d892d37d2cda29239

Repository:
https://github.com/LWJGL-CI/openal-soft/tree/LWJGL-3.4.3

The tagged source archive, SHA-256 checksum, revision
metadata and CI build configuration are retained under
docs/licensing/upstream/.

This provides release-specific source provenance in
addition to the previously archived upstream release.

The archived build configuration supports further
review of platform-specific build and replacement steps.

Binary-to-source correspondence has not been independently
reproduced. The previous failed native build attempts
remain recorded. Complete LGPL compliance and successful
modified-library gameplay are not asserted.

## Recipient replacement instructions

The release-specific OpenAL source is available at:

https://github.com/LWJGL-CI/openal-soft/tree/LWJGL-3.4.3

Commit:
b874cc37a1ea0c094e7d369d892d37d2cda29239

The archived CI configuration documents the compiler,
platform dependencies and CMake build options.

Recipients may extract the archived source, modify it
under its applicable licence and build a compatible
shared library using the relevant platform configuration.

The AWS upload steps are not required for local builds.

Use an absolute path to the replacement native library.

macOS:

    java -XstartOnFirstThread -Dorg.lwjgl.openal.libname=/absolute/path/libopenal.dylib -jar GoosePatrol-1.7.4.jar

Linux:

    java -Dorg.lwjgl.openal.libname=/absolute/path/libopenal.so -jar GoosePatrol-1.7.4.jar

Windows:

    java "-Dorg.lwjgl.openal.libname=C:/path/OpenAL.dll" -jar GoosePatrol-1.7.4.jar

The replacement library must match the operating system,
processor architecture and required OpenAL interface.

External native loading was previously demonstrated
on macOS using the original extracted library.
The Linux and Windows commands are documented procedures,
not independently executed replacement tests.

Independent modified-library builds remain unverified.
Full licence compliance is not asserted solely on the
basis of source availability or these instructions.
