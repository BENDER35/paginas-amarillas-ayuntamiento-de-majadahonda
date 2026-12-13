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

---

## Lege-oharra

- **Izaki ez-ofiziala:** Proiektu hau herritarren ekimen informatiboa da, eta ez du loturarik datuak biltzen diren administrazio, erakunde edo enpresarekin. Ez da arreta edo tramiteetarako bide ofizial bat.
- **Egiazintasuna eta eguneratzea:** Datuak iturri publiko eta ofizialetatik datoz, hala adierazita dagoenean, baina akatsak izan ditzakete edo eguneratu gabe gelditu daitezke aurretiko abisurik gabe. Egiaztatu informazioa beti iturri ofizialean, erabilera ofizial edo garrantzitsuren aurretik.
- **Datu pertsonalak:** Harremanetarako datu publikoak bakarrik sartzen dira (kargu publikoak, zentralitako eta zerbitzuetako telefonoak, eta erakunde-webguneak). Kaltetutako pertsona bazara eta zure datuen zuzenketa, eguneratzea edo ezabatzea eskatu nahi baduzu, ireki *issue* bat biltegi honetan edo jarri harremanetan proiektuaren titularrarekin. Tratamendua (EB) 2016/679 Erregelamenduaren (DBEO/GDPR) eta 3/2018 Lege Organikoaren (LOPDGDD) arabera egiten da.
- **Jabetza intelektuala eta berrerabilpena:** Kodea `LICENSE` fitxategian adierazitako lizentziaren babesean banatzen da, halakorik badago. Hirugarrenen datuak eta edukiak dagozkien titularrenak dira, eta iturri bakoitzak argitaratutako baldintzak errespetatuz berrerabili behar dira (adibidez, open data baldintzak edo ODbL lizentzia, hala dagokionean).
- **Erantzukizuna:** Egilea ez da informazioaren erabileraz, horretan oinarritutako erabakietatik sortutako kalteez, ezta estekatutako guneetako edukiez ere erantzule egiten. Proiektu hau erabiltzeak lege-oharra onartzea dakar.
- **Larrialdiak eta curriculumak bidaltzea:** Ez erabili direktorio honetako telefonoak, helbide elektronikoak ezta helbideak ere larrialdietarako edo erakunderen edo enpresaren giza baliabideen sailera zure curriculuma bidaltzeko. Larrialdi-kasu batean deitu 112 zenbakira edo jarri harremanetan zuzenean dagokion zerbitzu ofizialarekin, eta zure curriculuma bidaltzeko erabili erakunde edo enpresa bakoitzaren lan-kanal ofizialak bakarrik. Proiektu hau informazio-direktorio bat baino ez da, eta ez da arreta, izapide edo langileen hautaketarako bide ofizial bat.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
