# Gida didaktikoa — Majadahondako Udalaren Orri Horiak

Urrats hauetako gida, programatzen jakin beharrik gabe. **Linux (Java)**
eta **Windows (.NET)** bertsioetarako balio du berdin: aukerak berdinak dira.

## 1. Zer den programa hau

Majadahondako Udalaren poltsikoko bilatzailea: alkatea eta zinegotziak,
haien telefonoak eta postak, udal zerbitzuak (Tokiko Polizia, Liburutegia, Errolda…)
eta intereseko telefonoak (112, Suhiltzaileak, Puerta de Hierro Ospitalea…).
Datu guztiak fitxategi irakurgarri bakar batean bizi dira: `data/contactos.csv`.
Telefono bat aldatzen baduzu han, bi programek berehala erabiliko dute.

## 2. Hasi aurretik: beharrezkoa egiaztatu

**Linux (Java):** ireki terminala eta idatzi:

```bash
java -version     # Java 17 edo berriagoa esan behar du
```

**Windows (.NET):** ireki PowerShell eta idatzi:

```powershell
dotnet --version  # 8 edo berriagoa esan behar du
```

Komandoa existitzen ez bada, instalatu doako runtime/SDK-a
<https://dotnet.microsoft.com> (Windows) edo <https://adoptium.net> (Java) webgunean, eta errepikatu.

## 3. Lehen exekuzioa Linux-en

```bash
cd paginas-amarillas-ayuntamiento-de-majadahonda   # proiektuaren karpeta
./linux-java/build.sh        # programa konpilatzen du (komando bakarra)
./linux-java/run.sh          # beste ezer gabe: MENU interaktiboa irekitzen du
```

Menuan teklatuarekin aukeratu: `1` denak ikusi, `2` bilatu, `3` talde politikoaren arabera,
`4` kategoriaren arabera, `5` pertsona baten fitxa kodetzat (adib. `PP-06`), `0` irten.

## 4. Lehen exekuzioa Windows-en

```powershell
cd paginas-amarillas-ayuntamiento-de-majadahonda
powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1
```

Behin betiko `.exe`-rako (.NET instalatuta izan beharrik ez):

```powershell
powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1
.\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe
```

## 5. Eguneroko 6 gauzak

| Nahi dut… | Idazten dut (Linux: `./linux-java/run.sh …` · Windows: `…exe …`) |
|---|---|
| Alkatea eta gobernu-taldea ikusi | `--categoria Gobierno` |
| «Errolda» azenturik gabe bilatu | `--buscar padron` |
| Vox-eko zinegotzi guztiak ikusi | `--grupo Vox` |
| Tokiko Poliziaren telefonoa jakin | `--telefono 916380` |
| Ignacio Silván-en fitxa osoa ikusi | `--detalle PP-06` |
| Zerbitzuen zerrenda Excel-era gorde | `--categoria "Servicios municipales" --exportar servicios.csv` |

Trikimailuak: bilaketak **azentuak eta maiuskulak baztertzen ditu** (`Maria`, `MARÍA` eta
`maria` berdin dator), eta aukerak **konbina** daitezke: `--buscar mayores --categoria Gobierno`
bi baldintzak betetzen dituzten emaitzak bakarrik itzultzen ditu.

## 6. Datu bat eguneratzea (adibide erreala)

1. Ireki `data/contactos.csv` testu-editore batekin (ez aldatu lehen lerroa).
2. Kontaktu bakoitza lerro bat da, `;` bidez bereizitako 11 eremurekin. Aldatu telefonoa.
3. Gorde eta berriro bilatu: **ez da ezer berrkonpilatu behar**.

## 7. Pertsona berri bat gehitzea

Kopiatu antzeko lerro bat, eman `id` berria (adib. `PP-16`) eta bete eremuak.
Eremuren bat aplikatzen ez bada (adib. postarik gabe), utzi hutsik bi `;` artean:
`SRV-30;Nuevo Servicio;Cargo;Ayuntamiento;Servicios municipales;916349100;;Plaza Mayor 3;28220…`

## 8. Dena ondo doala egiaztatzea

```bash
./scripts/test.sh        # Linux-en: bi bertsioak konpilatzen ditu eta ~25 egiaztapen egiten ditu
```

Zerbait huts egiten badu, scriptak zehazki zein egiaztapen huts egin duen esaten du
(irteera-kodea 1) edo instalazio/datu-arazo bat den (kodea 2). Emaitzarik ez egoteak ere
kodea 1-rekin irteten du nahita: hori da programa honi deitzen dioten programa automatikoek espero dutena.

## 9. Galdera ohikoak

- **«Ez da data/contactos.csv aurkitu»** → exekutatu programa proiektuaren erroan,
  edo pasa bidea: `--datos /bidea/contactos.csv`.
- **«java: command not found» / «dotnet ez da ezagutzen»** → instalatu 2. urratseko runtime-a.
- **Windows-en PowerShell-ek `.ps1`-ak blokeatzen ditu** → erabili `-ExecutionPolicy Bypass` adibideetan bezala.
- **Talde baten telefonoak bakarrik nahi ditut** → `--grupo PSOE --exportar psoe.csv`
  eta ireki CSV Excel/LibreOffice-n (`;` bereizlea).

## 10. Datuen jatorria eta lizentzia

Udalaren webgune ofizialetatik (Plaza Mayor 3, 28220 Majadahonda):
<https://www.majadahonda.org/telefonos-de-interes> eta Gardentasun Ataria
(<https://transparencia.majadahonda.org/legislatura-2023-2027>), 2026ko abenduan kontsultatuak.
MIT lizentzia. Proiektu ez-ofiziala, Udalarekin zerikusirik gabea.
