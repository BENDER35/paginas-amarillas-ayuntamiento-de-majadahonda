#!/usr/bin/env bash
# Prueba automática de ambas versiones (Java en Linux y .NET si está disponible).
# Uso:  ./scripts/test.sh
# Sale con código 0 si todas las comprobaciones pasan.
set -uo pipefail
cd "$(dirname "$0")/.."
FALLOS=0

comprobar() { # nombre, condicion(0/1)
  if [ "$2" -eq 0 ]; then echo "  OK   $1"; else echo "  FALLO $1"; FALLOS=$((FALLOS+1)); fi
}

echo "== Java (Linux) =="
./linux-java/build.sh >/tmp/test-java-build.log 2>&1
comprobar "compilación Java" $?

JAR=linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar
java -jar "$JAR" --version >/tmp/t1 2>&1; comprobar "--version" $?
java -jar "$JAR" --ayuda >/tmp/t1 2>&1;    comprobar "--ayuda" $?
java -jar "$JAR" --listar >/tmp/t1 2>&1;   comprobar "--listar (código 0)" $?
grep -q "Majadahonda" /tmp/t1;             comprobar "--listar muestra Majadahonda" $?
java -jar "$JAR" --buscar alcaldesa >/tmp/t2 2>&1; comprobar "--buscar alcaldesa" $?
grep -qi "Moreno Molino" /tmp/t2;          comprobar "encuentra a la alcaldesa" $?
java -jar "$JAR" --buscar "POLICIA LOCAL" >/tmp/t3 2>&1; comprobar "--buscar sin acentos/mayúsculas" $?
grep -qi "916380000" /tmp/t3;              comprobar "Policía Local 916380000" $?
java -jar "$JAR" --buscar Maria >/tmp/t4 2>&1 && grep -qi "María Dolores" /tmp/t4
comprobar "--buscar Maria encuentra María" $?
java -jar "$JAR" --grupo Vox >/tmp/t5 2>&1; comprobar "--grupo Vox" $?
grep -qi "Rodríguez Cuadrado" /tmp/t5;     comprobar "grupo Vox completo" $?
java -jar "$JAR" --categoria Gobierno >/tmp/t6 2>&1; comprobar "--categoria Gobierno" $?
grep -qi "López del Hierro" /tmp/t6;       comprobar "categoría Gobierno" $?
java -jar "$JAR" --telefono 916349100 >/tmp/t7 2>&1; comprobar "--telefono 916349100" $?
java -jar "$JAR" --detalle PP-06 >/tmp/t8 2>&1; comprobar "--detalle PP-06" $?
grep -qi "Silván" /tmp/t8;                 comprobar "detalle PP-06 = Ignacio Silván" $?
java -jar "$JAR" --detalle NO-EXISTE >/dev/null 2>&1
[ $? -eq 1 ];                              comprobar "--detalle inexistente sale con 1" $?
java -jar "$JAR" --buscar zzznoexiste >/dev/null 2>&1
[ $? -eq 1 ];                              comprobar "sin resultados sale con 1" $?
java -jar "$JAR" --opcion-invalida >/dev/null 2>&1
[ $? -eq 2 ];                              comprobar "opción inválida sale con 2" $?
java -jar "$JAR" --buscar mayore --exportar /tmp/test-exp.csv >/dev/null 2>&1
comprobar "--exportar" $?
grep -q "id;nombre" /tmp/test-exp.csv;     comprobar "CSV exportado con cabecera" $?
java -jar "$JAR" --categorias >/tmp/t9 2>&1 && grep -qi "Gobierno" /tmp/t9
comprobar "--categorias" $?
java -jar "$JAR" --grupos >/tmp/t10 2>&1 && grep -qi "Vox" /tmp/t10
comprobar "--grupos" $?
# Modo interactivo por tubería (sin TTY): no debe colgarse
printf '2\npsoe\n0\n' | timeout 10 java -jar "$JAR" >/tmp/t11 2>&1 || true
grep -qi "Rodríguez Cabrera" /tmp/t11;     comprobar "menú interactivo (buscar psoe)" $?

echo "== .NET (Windows) =="
if command -v dotnet >/dev/null 2>&1; then
  dotnet build windows-dotnet -c Release >/tmp/test-dotnet-build.log 2>&1
  comprobar "compilación .NET" $?
  if [ -f windows-dotnet/bin/Release/net8.0/PaginasAmarillasAyuntamientoMajadahonda.dll ]; then
    DLL=windows-dotnet/bin/Release/net8.0/PaginasAmarillasAyuntamientoMajadahonda.dll
    dotnet "$DLL" --version >/tmp/tn1 2>&1; comprobar ".NET --version" $?
    dotnet "$DLL" --buscar alcaldesa >/tmp/tn2 2>&1; comprobar ".NET --buscar alcaldesa" $?
    grep -qi "Moreno Molino" /tmp/tn2; comprobar ".NET encuentra a la alcaldesa" $?
    dotnet "$DLL" --grupo Vox >/tmp/tn3 2>&1 && grep -qi "Rodríguez Cuadrado" /tmp/tn3
    comprobar ".NET --grupo Vox" $?
    dotnet "$DLL" --detalle PP-06 >/tmp/tn4 2>&1 && grep -qi "Silván" /tmp/tn4
    comprobar ".NET --detalle PP-06" $?
    # Publicación autocontenida para Windows (win-x64)
    dotnet publish windows-dotnet -c Release -r win-x64 --self-contained true \
      -p:PublishSingleFile=true -o /tmp/dotnet-win-publish >/tmp/test-dotnet-publish.log 2>&1
    comprobar "publicación win-x64 (.exe)" $?
    [ -f /tmp/dotnet-win-publish/PaginasAmarillasAyuntamientoMajadahonda.exe ]
    comprobar "existe el .exe de Windows" $?
  fi
else
  echo "  (dotnet no instalado: se omite, pulsa build.ps1 en Windows)" 
fi

echo ""
if [ "$FALLOS" -eq 0 ]; then echo "RESULTADO: TODAS LAS PRUEBAS PASAN"; exit 0; else echo "RESULTADO: $FALLOS FALLO(S)"; exit 1; fi
