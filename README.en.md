# Yellow Pages of Majadahonda City Council

> Search tool for contact details and reference people of **Majadahonda City Council**
> (Plaza Mayor, 3 — 28220 Majadahonda, Madrid · ☎ +34 916 349 100 · Fax +34 916 349 106).

A **Windows version in .NET** and a **Linux version in Java**, with the same interface,
the same data (`data/contactos.csv`) and accent/case-insensitive search.
Step-by-step didactic guide in [Spanish](GUIA_ES.md) · [English](GUIA_EN.md) ·
[Basque](GUIA_EU.md) · [Asturian (bable)](GUIA_AST.md).

## Contents

- **Municipal corporation 2023-2027** (Transparency Portal): mayor
  **María Dolores Moreno Molino** and councillors from PP, Vox, PSOE, Vecinos por Majadahonda
  and Más Madrid-IU, with group, role/delegation, phone, email, address and website.
- **Municipal services**: Local Police (916 380 000), Civil Protection, Information & Registry,
  Census (Padrón), «Francisco Umbral» Library, Social Welfare, Culture, Sports, Education,
  Employment, Youth, Seniors, Mobility, Finance/Treasury, Consumer Office (OMIC), Cemetery…
- **Useful phones**: 112, Fire brigade 085, Guardia Civil, ID appointments (060), Civil Registry,
  Employment Office, Puerta de Hierro Hospital and health centres.

Data taken from the official pages
[majadahonda.org](https://www.majadahonda.org/telefonos-de-interes) and
[transparencia.majadahonda.org](https://transparencia.majadahonda.org/legislatura-2023-2027)
(checked in December 2026). If a detail changes, edit one line of `data/contactos.csv`:
both programs will see it immediately, no recompilation needed.

## Quick start

### Linux (Java)

Requires Java 17 or newer (`java -version`).

```bash
./linux-java/build.sh                       # compiles and builds the .jar
./linux-java/run.sh --buscar alcaldesa
./linux-java/run.sh --grupo Vox
java -jar linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar --detalle PP-06
./linux-java/run.sh                         # no arguments: interactive menu
```

### Windows (.NET)

Requires .NET SDK 8 or newer. In PowerShell, from the project root:

```powershell
powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1 --buscar "policía local"
powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1   # builds the .exe in windows-dotnet\publish\
.\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe --telefono 916349100
```

With no arguments the program opens an **interactive menu** (list, search, by group/category, details).

## Options (identical in Java and .NET)

| Option | What it does |
|---|---|
| `--listar` | Lists every contact (default) |
| `--buscar <text>` | Searches name, role, group, phone, address… |
| `--grupo <group>` | Filters by political group (PP, Vox, PSOE…) |
| `--categoria <category>` | Filters by category (Gobierno, Servicios municipales…) |
| `--telefono <text>` | Searches by phone digits |
| `--detalle <ID>` | Full record of one contact (e.g. `PP-06`) |
| `--categorias` / `--grupos` | Lists available categories / groups |
| `--exportar <file>` | Exports the result to CSV (`;`) |
| `--datos <route.csv>` | Alternative data file (default: looks for `data/contactos.csv`) |
| `--ayuda` / `--version` | Help / version |

Examples: `--buscar Maria` finds **María** Dolores Moreno Molino (accents and case are ignored).
Exit codes: `0` ok · `1` no results · `2` usage/data error.

## Layout

```
data/contactos.csv          Data (';' separated): id;name;role;group;category;phone;email;address;town;web;notes
linux-java/src/             Java code (Contacto, Directorio, PaginasAmarillasMajadahonda)
linux-java/build.sh|run.sh  Build and run on Linux
windows-dotnet/Program.cs   .NET code (same logic)
windows-dotnet/*.ps1        Build (win-x64 .exe) and run on Windows
scripts/test.sh             Automatic test of both versions
README*.md / GUIA_*.md      Documentation in ES · EN · EU · AST (bable)
MIRROR.md                   Automatic GitHub ⇄ GitLab mirror
```

## Test everything

```bash
./scripts/test.sh   # builds Java and .NET, runs ~25 checks and publishes the win-x64 .exe
```

## Repositories (bidirectional mirror)

- GitHub: <https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-majadahonda>
- GitLab: <https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-majadahonda>

Automatic synchronisation both ways (see [MIRROR.md](MIRROR.md)).
MIT licence. Unofficial project, not affiliated with Majadahonda City Council.

---

## Legal notice

- **Unofficial nature:** This is a citizen, information-only initiative, with no affiliation to the administration, body or company whose data are collected here. It is not an official service or processing channel.
- **Accuracy and updates:** The data come from public, official sources where stated, but may contain errors or become outdated without prior notice. Always verify the information at the official source before any official or relevant use.
- **Personal data:** Only public contact data are included (public offices, switchboard/service phone numbers and institutional websites). If you are an affected person and wish to request correction, updating or deletion of your data, please open an issue in this repository or contact the project owner. Processing complies with Regulation (EU) 2016/679 (GDPR) and Spanish Organic Law 3/2018 (LOPDGDD).
- **Intellectual property and reuse:** The code is distributed under the licence stated in `LICENSE`, if any. Third-party data and content belong to their respective owners and must be reused in accordance with the terms published by each source (for example, open data terms or the ODbL licence where applicable).
- **Liability:** The author is not liable for how the information is used, for damage arising from decisions based on it, or for the content of linked sites. Using this project implies acceptance of this notice.
- **Emergencies and submitting CVs:** Do not use the phone numbers, email addresses or postal addresses in this directory for emergencies or to send your CV to the human resources department of any body or company listed here. In an emergency call 112 or contact the relevant official service directly, and to submit your CV use only the official employment channels of each body or company. This project is only an information directory and is not an official channel for assistance, processing or staff recruitment.

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
