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
