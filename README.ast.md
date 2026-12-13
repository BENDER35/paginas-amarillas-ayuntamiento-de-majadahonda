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

---

## Avisu llegal

- **Carácter non oficial:** Esti proyeutu ye una iniciativa ciudadana ya informativa, ensin vinculación cola alministración, organismu o empresa de la que se recueyen los datos. Nun ye un canal oficial d'atención nin de tramitación.
- **Veracidá y actualización:** Los datos vienen de fontes públiques y oficiales cuando asina s'indica, pero pueden contener fallos o quedar desactualizaos ensin preavisu. Verifica siempre la información na fonte oficial enantes de cualquier usu oficial o relevante.
- **Datos personales:** Solo s'inclúin datos de contautu públicos (cargos, teléfonos de centralina/servicios y webs institucionales). Si yes una persona afeutada y quies solicitar la correición, actualización o eliminación de los tos datos, abre un *issue* nesti repositoriu o contauta cola persona titular del proyeutu. El tratamientu realízase conforme al Reglamentu (UE) 2016/679 (RGPD) y la Llei Orgánica 3/2018 (LOPDGDD).
- **Propiedá intelectual y reutilización:** El códigu distribúise baxo la llicencia indicada en `LICENSE`, si esiste. Los datos y conteníos de terceros pertenecen a los sos correspondientes titulares y tienen que reutilizase respetando les condiciones publicaes por cada fonte (por exemplu, términos d'*open data* o llicencia ODbL cuando proceda).
- **Responsabilidá:** La persona autora nun responde del usu que se faiga de la información nin de los daños derivaos de decisiones tomaes basándose nella, nin de los conteníos de los sitios enllazaos. L'usu d'esti proyeutu implica aceptar esti avisu.
- **Emerxencies y unviu de currículums:** Nun uses los teléfonos, correos electrónicos nin direiciones d'esti direutoriu pa casos d'emerxencia nin pa unviar el tos currículum al departamentu de recursos humanos de nengún organismu nin empresa. Nuna emerxencia llama al 112 o contauta direutamente col serviciu oficial correspondiente, y pa unviar el tos currículum usa namái los canales oficiales d'emplegu de cada organismu o empresa. Esti proyeutu ye namái un direutoriu informativu y nun ye un canal oficial d'atención, tramitación nin selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
