# Majadahondako Udalaren Orri Horiak

> **Majadahondako Udalaren** kontaktu-datuen eta erreferentziazko pertsonen bilatzailea
> (Plaza Mayor, 3 — 28220 Majadahonda, Madril · ☎ 916 349 100 · Faxa 916 349 106).

**Windows-erako .NET bertsioa** eta **Linux-erako Java bertsioa**, interfaze, datu
(`data/contactos.csv`) eta bilaketa (azentu eta maiuskula-maiuskulei kasurik egin gabe)
berdinak dituena. Urrats hauetako gida didaktikoa: [gaztelaniaz](GUIA_ES.md) ·
[ingelesez](GUIA_EN.md) · [euskaraz](GUIA_EU.md) · [asturieraz (bable)](GUIA_AST.md).

## Edukia

- **2023-2027ko udal korporazioa** (Gardentasun Ataria): alkatea,
  **María Dolores Moreno Molino**, eta PP, Vox, PSOE, Vecinos por Majadahonda eta
  Más Madrid-IUko zinegotziak, talde, kargu/ordezkaritza, telefono, posta elektroniko,
  helbide eta webarekin.
- **Udal zerbitzuak**: Tokiko Polizia (916 380 000), Babes Zibila, Informazioa eta Erregistroa,
  Errolda, «Francisco Umbral» Liburutegia, Gizarte Ongizatea, Kultura, Kirolak, Hezkuntza,
  Enplegua, Gazteria, Adinekoak, Mugikortasuna, Ogasuna/Diruzaintza, Kontsumitzailearen
  Bulegoa (OMIC), Hilerria…
- **Intereseko telefonoak**: 112, Suhiltzaileak 085, Guardia Zibila, NAN (060), Erregistro
  Zibila, Enplegu Bulegoa, Puerta de Hierro Ospitalea eta osasun-zentroak.

Datuak webgune ofizialetatik hartuak:
[majadahonda.org](https://www.majadahonda.org/telefonos-de-interes) eta
[transparencia.majadahonda.org](https://transparencia.majadahonda.org/legislatura-2023-2027)
(2026ko abenduan egiaztatuak). Datu bat aldatzen bada, aldatu `data/contactos.csv`-ko lerro bat:
bi programak berehala ikusiko dute, berrkonpilaziorik gabe.

## Abiarazte azkarra

### Linux (Java)

Java 17 edo berriagoa behar du (`java -version`).

```bash
./linux-java/build.sh                       # konpilatu eta .jar sortu
./linux-java/run.sh --buscar alcaldesa
./linux-java/run.sh --grupo Vox
java -jar linux-java/PaginasAmarillasAyuntamientoMajadahonda.jar --detalle PP-06
./linux-java/run.sh                         # argudiorik gabe: menu interaktiboa
```

### Windows (.NET)

.NET SDK 8 edo berriagoa behar du. PowerShell-en, proiektuaren erroan:

```powershell
powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1 --buscar "policía local"
powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1   # .exe sortzen du windows-dotnet\publish\ karpetan
.\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe --telefono 916349100
```

Argudiorik gabe programak **menu interaktibo** bat irekitzen du (zerrendatu, bilatu,
taldea/kategoria arabera, xehetasunak).

## Aukerak (berdinak Java-n eta .NET-en)

| Aukera | Zer egiten duen |
|---|---|
| `--listar` | Kontaktu guztiak zerrendatzen ditu (lehenetsia) |
| `--buscar <testua>` | Izena, kargua, taldea, telefonoa, helbidea… bilatzen du |
| `--grupo <taldea>` | Talde politikoaren arabera iragazten du (PP, Vox, PSOE…) |
| `--categoria <kategoria>` | Kategoriaren arabera iragazten du |
| `--telefono <testua>` | Telefonoaren digituen arabera bilatzen du |
| `--detalle <ID>` | Kontaktuaren fitxa osoa (adib. `PP-06`) |
| `--categorias` / `--grupos` | Eskuragarri dauden kategoriak / taldeak zerrendatzen ditu |
| `--exportar <fitxategia>` | Emaitza CSVra esportatzen du (`;`) |
| `--datos <bidea.csv>` | Beste datu-fitxategi bat (lehenetsia: `data/contactos.csv` bilatzen du) |
| `--ayuda` / `--version` | Laguntza / bertsioa |

Adibideak: `--buscar Maria` testuak **María** Dolores Moreno Molino aurkitzen du
(azentuak eta maiuskulak ez ditu kontuan hartzen). Irteera-kodeak: `0` ondo · `1` emaitzarik ez · `2` erabilera/datu-errorea.

## Egitura

```
data/contactos.csv          Datuak (';' bereizita): id;izena;kargua;taldea;kategoria;telefonoa;posta;helbidea;herria;weba;oharrak
linux-java/src/             Java kodea (Contacto, Directorio, PaginasAmarillasMajadahonda)
linux-java/build.sh|run.sh  Konpilazioa eta exekuzioa Linux-en
windows-dotnet/Program.cs   .NET kodea (logika bera)
windows-dotnet/*.ps1        Konpilazioa (win-x64 .exe) eta exekuzioa Windows-en
scripts/test.sh             Bi bertsioen proba automatikoa
README*.md / GUIA_*.md      Dokumentazioa ES · EN · EU · AST (bable)
MIRROR.md                   GitHub ⇄ GitLab ispilatze automatikoa
```

## Dena probatu

```bash
./scripts/test.sh   # Java eta .NET konpilatzen ditu, ~25 egiaztapen egiten ditu eta win-x64 .exe argitaratzen du
```

## Biltegiak (bi norabideko ispilua)

- GitHub: <https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-majadahonda>
- GitLab: <https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-majadahonda>

Bi norabideetako sinkronizazio automatikoa (ikus [MIRROR.md](MIRROR.md)).
MIT lizentzia. Proiektu ez-ofiziala, Majadahondako Udalarekin zerikusirik gabea.
