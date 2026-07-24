#!/usr/bin/env bash
# Builds ChatMinigameSolver for every version in scripts/versions.tsv. Each run's jar is named
# chatminigamesolver-<mod_version>+mc<minecraft_version>.jar, so they don't collide.
set -euo pipefail
cd "$(dirname "$0")/.."

while IFS=$'\t' read -r mc_version _; do
	./scripts/build-version.sh "$mc_version"
done < <(tail -n +2 scripts/versions.tsv)

echo
echo "Built jars:"
ls -1 build/libs/*.jar
