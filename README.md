# Páginas Amarillas del Ayuntamiento de Majadahonda

> Buscador de datos de contacto y personas de referencia del **Ayuntamiento de Majadahonda**
> (Plaza Mayor, 3 — 28220 Majadahonda, Madrid · ☎ 916 349 100 · Fax 916 349 106).

Versión para **Windows en .NET** y versión para **Linux en Java**, con la misma interfaz,
los mismos datos (`data/contactos.csv`) y búsqueda insensible a acentos y mayúsculas.
Guía didáctica paso a paso incluida en [español](GUIA_ES.md) · [English](GUIA_EN.md) ·
[euskera](GUIA_EU.md) · [bable / asturiano](GUIA_AST.md).

## Qué incluye

- **Corporación municipal 2023-2027** (Portal de Transparencia): alcaldesa
  **María Dolores Moreno Molino** y concejales de PP, Vox, PSOE, Vecinos por Majadahonda
  y Más Madrid-IU, con grupo, cargo/delegación, teléfono, correo, dirección y web.
- **Servicios municipales**: Policía Local (916 380 000), Protección Civil, Información y
  Registro, Padrón, Biblioteca «Francisco Umbral», Bienestar Social, Cultura, Deportes,
  Educación, Empleo, Juventud, Mayores, Movilidad, Hacienda/Tesorería, OMIC, Cementerio…
- **Teléfonos de interés**: 112, Bomberos 085, Guardia Civil, DNI (060), Registro Civil,
  Oficina de Empleo, Hospital Puerta de Hierro y centros de salud.

Datos tomados de las páginas oficiales
[majadahonda.org](https://www.majadahonda.org/telefonos-de-interes) y
[transparencia.majadahonda.org](https://transparencia.majadahonda.org/legislatura-2023-2027)
(consultados en diciembre de 2026). Si un dato cambia, edita una línea de `data/contactos.csv`:
ambos programas lo verán al instante, sin recompilar.

## Uso rápido

### Linux (Java)

Requiere Java 17 o superior (`java -version`).

```bash
./linux-java/build.sh                       # compila y crea el .jar
./linux-java/run.sh --buscar alcaldesa
./linux-java/run.sh --grupo Vox
java -jar linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar --detalle PP-06
./linux-java/run.sh                         # sin argumentos: menú interactivo
```

### Windows (.NET)

Requiere .NET SDK 8 o superior. En PowerShell, desde la raíz del proyecto:

```powershell
powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1 --buscar "policía local"
powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1   # genera el .exe en windows-dotnet\publish\
.\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe --telefono 916349100
```

Sin argumentos, el programa abre un **menú interactivo** (listar, buscar, por grupo/categoría, detalle).

## Opciones (idénticas en Java y en .NET)

| Opción | Qué hace |
|---|---|
| `--listar` | Lista todos los contactos (por defecto) |
| `--buscar <texto>` | Busca en nombre, cargo, grupo, teléfono, dirección… |
| `--grupo <grupo>` | Filtra por grupo político (PP, Vox, PSOE…) |
| `--categoria <categoría>` | Filtra por categoría (Gobierno, Servicios municipales…) |
| `--telefono <texto>` | Busca por dígitos del teléfono |
| `--detalle <ID>` | Ficha completa de un contacto (ej. `PP-06`) |
| `--categorias` / `--grupos` | Lista las categorías / grupos disponibles |
| `--exportar <fichero>` | Exporta el resultado a CSV (`;`) |
| `--datos <ruta.csv>` | Otro fichero de datos (por defecto se busca `data/contactos.csv`) |
| `--ayuda` / `--version` | Ayuda / versión |

Ejemplos: `--buscar Maria` encuentra a **María** Dolores Moreno Molino (ignora acentos y
mayúsculas). Códigos de salida: `0` correcto · `1` sin resultados · `2` error de uso/datos.

## Estructura

```
data/contactos.csv          Datos (separador ';'): id;nombre;cargo;grupo;categoría;teléfono;email;dirección;localidad;web;notas
linux-java/src/             Código Java (Contacto, Directorio, PaginasAmarillasMajadahonda)
linux-java/build.sh|run.sh  Compilación y ejecución en Linux
windows-dotnet/Program.cs   Código .NET (misma lógica)
windows-dotnet/*.ps1        Compilación (.exe win-x64) y ejecución en Windows
scripts/test.sh             Prueba automática de ambas versiones
README*.md / GUIA_*.md      Documentación en ES · EN · EU · AST (bable)
MIRROR.md                   Espejo automático GitHub ⇄ GitLab
```

## Probarlo todo

```bash
./scripts/test.sh   # compila Java y .NET, ejecuta ~25 comprobaciones y publica el .exe win-x64
```

## Repositorios (espejo bidireccional)

- GitHub: <https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-majadahonda>
- GitLab: <https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-majadahonda>

Sincronización automática en ambos sentidos (ver [MIRROR.md](MIRROR.md)).
Licencia MIT. Proyecto sin afiliación oficial con el Ayuntamiento de Majadahonda.
