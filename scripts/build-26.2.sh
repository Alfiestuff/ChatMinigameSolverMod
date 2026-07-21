#!/usr/bin/env bash
# Builds ChatMinigameSolver for Minecraft 26.2 (the default target - see gradle.properties).
set -euo pipefail
cd "$(dirname "$0")/.."
./gradlew build --console=plain \
	-Pminecraft_version=26.2 \
	-Pfabric_api_version=0.155.2+26.2 \
	-Pcloth_config_version=26.2.155 \
	-Pmodmenu_version=20.0.1
