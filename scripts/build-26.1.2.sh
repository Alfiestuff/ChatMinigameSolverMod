#!/usr/bin/env bash
# Builds ChatMinigameSolver for Minecraft 26.1.2 (uses versions/26.1/java for the API differences).
set -euo pipefail
cd "$(dirname "$0")/.."
./gradlew build --console=plain \
	-Pminecraft_version=26.1.2 \
	-Pfabric_api_version=0.155.2+26.1.2 \
	-Pcloth_config_version=26.1.154 \
	-Pmodmenu_version=18.0.0
