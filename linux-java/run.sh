#!/usr/bin/env bash
# Ejecuta la versión Java sin compilar a mano (compila si falta el .jar).
# Uso:  ./linux-java/run.sh --buscar "policía local"
set -euo pipefail
cd "$(dirname "$0")/.."
if [ ! -f linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar ]; then
  ./linux-java/build.sh
fi
exec java -jar linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar "$@"
