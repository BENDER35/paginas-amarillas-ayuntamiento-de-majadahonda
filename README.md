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

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Qué incluye (cuando aplica)
- `*-lowres-linux-x86_64.zip` / `.tar.gz`: paquete portable para Linux (incluye scripts `.py`/`.sh`, `.jar` Java si existe, y datos). Funciona en PCs antiguos con Linux 32/64-bit y pocos recursos.
- `*_lowres_amd64.deb`: paquete Debian/Ubuntu (amd64) que instala el contenido en `/opt/<app>/` y un lanzador en `/usr/local/bin/`.
- Para repos con Java: se incluye JAR ejecutable (`java -jar ...`) compatible con JRE 8+ (apto para equipos antiguos).
- Para repos con Python: script ejecutable con Python 3 (sin dependencias pesadas).
- Para repos con .NET: se incluye código fuente y se recomienda la build framework-dependent para bajo consumo; binarios self-contained solo en arquitecturas soportadas.

### Recomendaciones para equipos antiguos / bajos recursos
- Linux: usar el `.deb` o el `.tar.gz` portable. Preferir el JAR/script (mínimo consumo de RAM).
- Windows antiguo: usar el `.jar` con JRE 8+ o el `.exe` si se incluye.
- Evitar ejecutar varias búsquedas en paralelo; usar `--help` para opciones de límite.
- No requiere GPU ni servicios en segundo plano.
