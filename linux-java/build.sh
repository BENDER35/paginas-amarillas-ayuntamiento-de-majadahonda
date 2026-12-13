#!/usr/bin/env bash
# Compila la versión Java (Linux) y genera el .jar ejecutable.
# Uso:  ./linux-java/build.sh
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
printf 'Main-Class: PaginasAmarillasMajadahonda\n' > out/MANIFEST.MF
jar cfm PaginasAmarillasAyuntamientoMajadahonda.jar out/MANIFEST.MF -C out .
echo "OK: linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar"
echo "Prueba: java -jar linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar --buscar alcaldesa"
