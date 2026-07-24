#!/usr/bin/env bash
# Builds ChatMinigameSolver for one Minecraft version listed in scripts/versions.tsv.
# Usage: scripts/build-version.sh <minecraft_version>, e.g. scripts/build-version.sh 1.20.1
set -euo pipefail
cd "$(dirname "$0")/.."

mc_version="${1:?usage: build-version.sh <minecraft_version>}"

row=$(awk -F'\t' -v v="$mc_version" 'NR>1 && $1==v { print; found=1 } END { exit !found }' scripts/versions.tsv) || {
	echo "Unknown minecraft_version '$mc_version' (see scripts/versions.tsv)" >&2
	exit 1
}

IFS=$'\t' read -r _ mc_version_folder java_release fabric_api_version cloth_config_version modmenu_version <<<"$row"

./gradlew build --console=plain \
	-Pminecraft_version="$mc_version" \
	-Pmc_version_folder="$mc_version_folder" \
	-Pjava_release="$java_release" \
	-Pfabric_api_version="$fabric_api_version" \
	-Pcloth_config_version="$cloth_config_version" \
	-Pmodmenu_version="$modmenu_version"
