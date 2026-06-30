#!/bin/sh
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
if ! command -v mvn >/dev/null 2>&1; then
  echo "[ERROR] Maven 3.9+ no está instalado o no se encuentra en PATH." >&2
  exit 1
fi
exec mvn -f "$ROOT/backend/pom.xml" "$@"
