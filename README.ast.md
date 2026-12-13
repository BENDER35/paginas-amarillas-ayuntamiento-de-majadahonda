# Páxines Amarilles del Conceyu de Majadahonda

> Buscador de datos de contactu y persones de referencia del **Conceyu de Majadahonda**
> (Plaza Mayor, 3 — 28220 Majadahonda, Madrid · ☎ 916 349 100 · Fax 916 349 106).

Versión pa **Windows en .NET** y versión pa **Linux en Java**, cola mesma interfaz,
los mesmos datos (`data/contactos.csv`) y gueta insensible a acentos y mayúscules.
Guía didáctica pasu a pasu n'[castellanu](GUIA_ES.md) · [inglés](GUIA_EN.md) ·
[eusquera](GUIA_EU.md) · [bable / asturianu](GUIA_AST.md).

## Qué inclúi

- **Corporación municipal 2023-2027** (Portal de Tresparencia): alcaldesa,
  **María Dolores Moreno Molino**, y conceyales del PP, Vox, PSOE, Vecinos por Majadahonda
  y Más Madrid-IU, con grupu, cargu/delegación, teléfonu, corréu, direición y web.
- **Servicios municipales**: Policía Local (916 380 000), Protección Civil, Información y
  Rexistru, Padrón, Biblioteca «Francisco Umbral», Bienestar Social, Cultura, Deportes,
  Educación, Emplegu, Mocedá, Mayores, Movilidá, Facienda/Tesoría, OMIC, Cementeriu…
- **Teléfonos d'interés**: 112, Bomberos 085, Guardia Civil, DNI (060), Rexistru Civil,
  Oficina d'Emplegu, Hospital Puerta de Hierro y centros de salú.

Datos tomaos de les páxines oficiales
[majadahonda.org](https://www.majadahonda.org/telefonos-de-interes) y
[transparencia.majadahonda.org](https://transparencia.majadahonda.org/legislatura-2023-2027)
(consultaos n'avientu de 2026). Si un datu cambia, edita una llinia de `data/contactos.csv`:
ambos programes veránlo al momentu, ensin recompilar.

## Usu rápidu

### Linux (Java)

Precisa Java 17 o superior (`java -version`).

```bash
./linux-java/build.sh                       # compila y crea'l .jar
./linux-java/run.sh --buscar alcaldesa
./linux-java/run.sh --grupo Vox
java -jar linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar --detalle PP-06
./linux-java/run.sh                         # ensin argumentos: menú interactivu
```

### Windows (.NET)

Precisa .NET SDK 8 o superior. En PowerShell, dende la raíz del proyeutu:

```powershell
powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1 --buscar "policía local"
powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1   # xenera'l .exe en windows-dotnet\publish\
.\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe --telefono 916349100
```

Ensin argumentos, el programa abre un **menú interactivu** (llistar, guetar, por grupu/categoría, detalle).

## Opciones (idéntiques en Java y en .NET)

| Opción | Qué fai |
|---|---|
| `--listar` | Llista tolos contactos (por defeutu) |
| `--buscar <testu>` | Gueta en nome, cargu, grupu, teléfonu, direición… |
| `--grupo <grupu>` | Filtra por grupu políticu (PP, Vox, PSOE…) |
| `--categoria <categoría>` | Filtra por categoría (Gobierno, Servicios municipales…) |
| `--telefono <testu>` | Gueta polos díxitos del teléfonu |
| `--detalle <ID>` | Ficha completa d'un contactu (p. ex. `PP-06`) |
| `--categorias` / `--grupos` | Llista les categoríes / grupos disponibles |
| `--exportar <ficheru>` | Exporta'l resultáu a CSV (`;`) |
| `--datos <ruta.csv>` | Otra ruta de datos (por defeutu búscase `data/contactos.csv`) |
| `--ayuda` / `--version` | Ayuda / versión |

Exemplos: `--buscar Maria` atop a **María** Dolores Moreno Molino (ignora acentos y
mayúscules). Códigos de salida: `0` correutu · `1` ensin resultaos · `2` error d'usu/datos.

## Estructura

```
data/contactos.csv          Datos (separador ';'): id;nome;cargu;grupu;categoría;teléfonu;email;direición;llocalidá;web;notes
linux-java/src/             Códigu Java (Contacto, Directorio, PaginasAmarillasMajadahonda)
linux-java/build.sh|run.sh  Compilación y execución en Linux
windows-dotnet/Program.cs   Códigu .NET (la mesma lóxica)
windows-dotnet/*.ps1        Compilación (.exe win-x64) y execución en Windows
scripts/test.sh             Prueba automática d'ambes versiones
README*.md / GUIA_*.md      Documentación en ES · EN · EU · AST (bable)
MIRROR.md                   Espeyu automáticu GitHub ⇄ GitLab
```

## Probar tou

```bash
./scripts/test.sh   # compila Java y .NET, executa ~25 comprobaciones y publica'l .exe win-x64
```

## Repositorios (espeyu bidireccional)

- GitHub: <https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-majadahonda>
- GitLab: <https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-majadahonda>

Sincronización automática en dambes direcciones (ver [MIRROR.md](MIRROR.md)).
Llicencia MIT. Proyeutu ensin afiliación oficial col Conceyu de Majadahonda.
