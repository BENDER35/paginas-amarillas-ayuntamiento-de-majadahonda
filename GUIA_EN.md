# Didactic guide — Yellow Pages of Majadahonda City Council

A step-by-step guide, no programming required. It works the same for the **Linux (Java)**
version and the **Windows (.NET)** version: the options are identical.

## 1. What this program is

A pocket search tool for Majadahonda City Council: the mayor and councillors,
their phones and emails, municipal services (Local Police, Library, Census…)
and useful numbers (112, Fire brigade, Puerta de Hierro Hospital…).
All data lives in one readable file, `data/contactos.csv`: change a phone number there
and both programs will use it instantly.

## 2. Before you start: check what you need

**Linux (Java):** open a terminal and type:

```bash
java -version     # must say Java 17 or newer
```

**Windows (.NET):** open PowerShell and type:

```powershell
dotnet --version  # must say 8 or newer
```

If the command does not exist, install the free runtime/SDK from
<https://dotnet.microsoft.com> (Windows) or <https://adoptium.net> (Java), and repeat.

## 3. First run on Linux

```bash
cd paginas-amarillas-ayuntamiento-de-majadahonda   # project folder
./linux-java/build.sh        # compiles the program (single command)
./linux-java/run.sh          # nothing else: opens the interactive MENU
```

In the menu pick with the keyboard: `1` list all, `2` search, `3` by political group,
`4` by category, `5` a person's full record by code (e.g. `PP-06`), `0` quit.

## 4. First run on Windows

```powershell
cd paginas-amarillas-ayuntamiento-de-majadahonda
powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1
```

For the final `.exe` (does not need .NET installed):

```powershell
powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1
.\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe
```

## 5. The 6 everyday things

| I want to… | I type (Linux: `./linux-java/run.sh …` · Windows: `…exe …`) |
|---|---|
| See the mayor and the government team | `--categoria Gobierno` |
| Search “padrón” without typing the accent | `--buscar padron` |
| See every Vox councillor | `--grupo Vox` |
| Get the Local Police phone | `--telefono 916380` |
| See Ignacio Silván's full record | `--detalle PP-06` |
| Save the services list to Excel | `--categoria "Servicios municipales" --exportar servicios.csv` |

Tips: search **ignores accents and case** (`Maria`, `MARÍA` and `maria` all match),
and you can **combine** options: `--buscar mayores --categoria Gobierno`
returns only the results matching both.

## 6. Updating a detail (a real example)

1. Open `data/contactos.csv` in any text editor (do not change the first line).
2. Each contact is one line with 11 fields separated by `;`. Change the phone number.
3. Save and search again: **no recompilation needed**.

## 7. Adding a new person

Copy a similar line, give it a new `id` (e.g. `PP-16`) and fill in the fields.
If a field does not apply (e.g. no email), leave it empty between two `;`:
`SRV-30;Nuevo Servicio;Cargo;Ayuntamiento;Servicios municipales;916349100;;Plaza Mayor 3;28220…`

## 8. Checking everything works

```bash
./scripts/test.sh        # on Linux: builds both versions and runs ~25 checks
```

If something fails, the script tells you exactly which check failed (exit code 1)
or whether it is an installation/data problem (code 2). “No results” also exits with 1 on
purpose: that is what automated programs calling this one expect.

## 9. Frequently asked questions

- **“data/contactos.csv not found”** → run the program from the project root,
  or pass the path: `--datos /path/to/contactos.csv`.
- **“java: command not found” / “dotnet is not recognised”** → install the runtime from step 2.
- **PowerShell blocks `.ps1` files on Windows** → use `-ExecutionPolicy Bypass` as in the examples.
- **I only want a group's phone numbers** → `--grupo PSOE --exportar psoe.csv`
  and open the CSV in Excel/LibreOffice (`;` separator).

## 10. Where the data comes from, and licence

From the Council's official pages (Plaza Mayor 3, 28220 Majadahonda):
<https://www.majadahonda.org/telefonos-de-interes> and the Transparency Portal
(<https://transparencia.majadahonda.org/legislatura-2023-2027>), checked in December 2026.
MIT licence. Unofficial project, not affiliated with the City Council.
