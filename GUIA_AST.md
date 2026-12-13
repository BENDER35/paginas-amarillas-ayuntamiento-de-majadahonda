# Guía didáctica — Páxines Amarilles del Conceyu de Majadahonda

Guía pasu a pasu, ensin saber programar. Val igual pa la versión de **Linux (Java)**
que pa la de **Windows (.NET)**: les opciones son idéntiques.

## 1. Qué ye esti programa

Un buscador de bolsu del Conceyu de Majadahonda: alcaldesa y conceyales,
los sos teléfonos y corréos, los servicios municipales (Policía Local, Biblioteca, Padrón…)
y teléfonos d'interés (112, Bomberos, Hospital Puerta de Hierro…).
Los datos viven nun únicu ficheru llexible, `data/contactos.csv`: si cambies un teléfonu
ellí, dambos programes usaránlu al momentu.

## 2. Enantes d'empezar: comprueba qué precises

**Linux (Java):** abri una terminal y escribi:

```bash
java -version     # debe dicir Java 17 o superior
```

**Windows (.NET):** abri PowerShell y escribi:

```powershell
dotnet --version  # debe dicir 8 o superior
```

Si'l comandu nun esiste, instala'l runtime/SDK gratis dende
<https://dotnet.microsoft.com> (Windows) o <https://adoptium.net> (Java), y repite.

## 3. Primer execución en Linux

```bash
cd paginas-amarillas-ayuntamiento-de-majadahonda   # carpeta del proyeutu
./linux-java/build.sh        # compila'l programa (un solu comandu)
./linux-java/run.sh          # ensin nada más: abre'l MENÚ interactivu
```

Nel menú escueyi col tecláu: `1` ver todos, `2` guetar, `3` por grupu políticu,
`4` por categoría, `5` ficha d'una persona pol so códigu (p. ex. `PP-06`), `0` salir.

## 4. Primer execución en Windows

```powershell
cd paginas-amarillas-ayuntamiento-de-majadahonda
powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1
```

Pa tener el `.exe` definitivu (nun precisa .NET instaláu):

```powershell
powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1
.\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe
```

## 5. Les 6 coses que farás cada día

| Quiero… | Escribo (Linux: `./linux-java/run.sh …` · Windows: `…exe …`) |
|---|---|
| Ver a l'alcaldesa y al equipu de gobiernu | `--categoria Gobierno` |
| Guetar «padrón» anque lo escriba ensin acentu | `--buscar padron` |
| Ver tolos conceyales de Vox | `--grupo Vox` |
| Saber el teléfonu de la Policía Local | `--telefono 916380` |
| Ver la ficha completa d'Ignacio Silván | `--detalle PP-06` |
| Guardar la llista de servicios nun Excel | `--categoria "Servicios municipales" --exportar servicios.csv` |

Trucos: la gueta **ignora acentos y mayúscules** (`Maria`, `MARÍA` y `maria` atop lo mesmo),
y pues **combinar** opciones: `--buscar mayores --categoria Gobierno`
devuelve sólo los resultaos que cumplen dambes coses.

## 6. Anovar un datu (exemplu real)

1. Abri `data/contactos.csv` con cualquier editor de testu (nun cambies la primer llinia).
2. Cada contactu ye una llinia con 11 campos separaos por `;`. Cambia'l teléfonu que toque.
3. Guarda y vuelve a guetar: **nun hai que recompilar nada**.

## 7. Amestar una persona nueva

Copia una llinia paecida, camuda'l `id` por unu nuevu (p. ex. `PP-16`) y rellena los campos.
Si un campu nun aplica (p. ex. ensin corréu), déxalu vacíu ente dos `;`:
`SRV-30;Nuevo Servicio;Cargo;Ayuntamiento;Servicios municipales;916349100;;Plaza Mayor 3;28220…`

## 8. Probar que tou funciona

```bash
./scripts/test.sh        # en Linux: compila dambes versiones y fai ~25 comprobaciones
```

Si daqué falla, el script diz exactamente qué comprobación falló (códigu de salida 1)
o si hai un problema d'instalación/datos (códigu 2). Ensin resultaos tamién sale con códigu 1
a propósito: ye lo que esperen los programes automáticos que llamen a esti.

## 9. Preguntes frecuentes

- **«Nun s'atopó data/contactos.csv»** → executa'l programa dende la raíz del proyeutu,
  o pasa la ruta: `--datos /ruta/a/contactos.csv`.
- **«java: command not found» / «dotnet nun se reconoz»** → instala'l runtime del pasu 2.
- **En Windows, PowerShell bloquia los `.ps1`** → usa `-ExecutionPolicy Bypass` como nos exemplos.
- **Quiero sólo los teléfonos d'un grupu** → `--grupo PSOE --exportar psoe.csv`
  y abri'l CSV n'Excel/LibreOffice (separador `;`).

## 10. D'ú salen los datos y llicencia

De les páxines oficiales del Conceyu (Plaza Mayor 3, 28220 Majadahonda):
<https://www.majadahonda.org/telefonos-de-interes> y el Portal de Tresparencia
(<https://transparencia.majadahonda.org/legislatura-2023-2027>), consultaes n'avientu de 2026.
Llicencia MIT. Proyeutu nun oficial, ensin afiliación col Conceyu.
