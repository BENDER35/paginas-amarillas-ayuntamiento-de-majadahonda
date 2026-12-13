#!/usr/bin/env bash
# Genera la release ZIP: paginas-amarillas-ayuntamiento-de-majadahonda-v1.0.0.zip
# Contiene la carpeta del proyecto con el .jar de Linux y el .exe de Windows ya compilados.
# Uso: ./scripts/build-release.sh
set -euo pipefail
cd "$(dirname "$0")/.."
VERSION="1.0.0"
NOMBRE="paginas-amarillas-ayuntamiento-de-majadahonda-v${VERSION}"
STAGE="/tmp/opencode/${NOMBRE}"
rm -rf "$STAGE" "release/${NOMBRE}.zip"
mkdir -p "$STAGE"

# 1) Compilar Java (Linux) y .NET (Windows win-x64)
./linux-java/build.sh
dotnet publish windows-dotnet -c Release -r win-x64 --self-contained true \
  -p:PublishSingleFile=true -o /tmp/opencode/win-publish

# 2) Copiar el proyecto (sin artefactos de compilación ni .git)
mkdir -p "$STAGE"
tar --exclude=.git --exclude=release \
    --exclude=linux-java/out --exclude='linux-java/*.jar' \
    --exclude=windows-dotnet/bin --exclude=windows-dotnet/obj \
    --exclude=windows-dotnet/publish \
    -cf - . | tar -xf - -C "$STAGE"

# 3) Añadir los ejecutables ya compilados
cp linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar "$STAGE/linux-java/"
cp /tmp/opencode/win-publish/PaginasAmarillasAyuntamientoMajadahonda.exe "$STAGE/windows-dotnet/"

# 4) ZIP + SHA256
mkdir -p release
(cd /tmp/opencode && zip -qr "${OLDPWD:-$PWD}/release/${NOMBRE}.zip" "$NOMBRE")
(cd release && sha256sum "${NOMBRE}.zip" > "${NOMBRE}.zip.sha256")
echo "Release: release/${NOMBRE}.zip"
ls -lh release/
