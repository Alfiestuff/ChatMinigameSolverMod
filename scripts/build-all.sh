#!/usr/bin/env bash
# Builds ChatMinigameSolver for every supported Minecraft version. Each run's jar is
# named chatminigamesolver-<mod_version>+mc<minecraft_version>.jar, so they don't collide.
set -euo pipefail
cd "$(dirname "$0")/.."
./scripts/build-26.2.sh
./scripts/build-26.1.2.sh
echo
echo "Built jars:"
ls -1 build/libs/*.jar
