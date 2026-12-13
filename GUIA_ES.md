# Guía didáctica — Páginas Amarillas del Ayuntamiento de Majadahonda

Guía paso a paso, sin saber programar. Sirve igual para la versión de **Linux (Java)**
que para la de **Windows (.NET)**: las opciones son idénticas.

## 1. Qué es este programa

Un buscador de bolsillo del Ayuntamiento de Majadahonda: alcaldesa y concejales,
sus teléfonos y correos, los servicios municipales (Policía Local, Biblioteca, Padrón…)
y teléfonos de interés (112, Bomberos, Hospital Puerta de Hierro…).
Los datos viven en un único fichero legible, `data/contactos.csv`: si cambias un teléfono
ahí, ambos programas lo usarán al instante.

## 2. Antes de empezar: comprobar que tienes lo necesario

**Linux (Java):** abre una terminal y escribe:

```bash
java -version     # debe decir Java 17 o superior
```

**Windows (.NET):** abre PowerShell y escribe:

```powershell
dotnet --version  # debe decir 8 o superior
```

Si el comando no existe, instala el runtime/SDK gratuito desde
<https://dotnet.microsoft.com> (Windows) o <https://adoptium.net> (Java), y repite.

## 3. Primera ejecución en Linux

```bash
cd paginas-amarillas-ayuntamiento-de-majadahonda   # carpeta del proyecto
./linux-java/build.sh        # compila el programa (un solo comando)
./linux-java/run.sh          # sin nada más: abre el MENÚ interactivo
```

En el menú elige con el teclado: `1` ver todos, `2` buscar, `3` por grupo político,
`4` por categoría, `5` ficha de una persona por su código (ej. `PP-06`), `0` salir.

## 4. Primera ejecución en Windows

```powershell
cd paginas-amarillas-ayuntamiento-de-majadahonda
powershell -ExecutionPolicy Bypass -File windows-dotnet\run.ps1
```

Para tener el `.exe` definitivo (no necesita .NET instalado):

```powershell
powershell -ExecutionPolicy Bypass -File windows-dotnet\build.ps1
.\windows-dotnet\publish\PaginasAmarillasAyuntamientoMajadahonda.exe
```

## 5. Las 6 cosas que harás a diario

| Quiero… | Escribo (Linux: `./linux-java/run.sh …` · Windows: `…exe …`) |
|---|---|
| Ver a la alcaldesa y al equipo de gobierno | `--categoria Gobierno` |
| Buscar «padrón» aunque lo escriba sin acento | `--buscar padron` |
| Ver todos los concejales de Vox | `--grupo Vox` |
| Saber el teléfono de la Policía Local | `--telefono 916380` |
| Ver la ficha completa de Ignacio Silván | `--detalle PP-06` |
| Guardar la lista de servicios en un Excel | `--categoria "Servicios municipales" --exportar servicios.csv` |

Trucos: la búsqueda **ignora acentos y mayúsculas** (`Maria`, `MARÍA` y `maria` encuentran
lo mismo), y puedes **combinar** opciones: `--buscar mayores --categoria Gobierno`
devuelve solo los resultados que cumplen ambas cosas.

## 6. Actualizar un dato (ejemplo real)

1. Abre `data/contactos.csv` con cualquier editor de texto (no cambies la primera línea).
2. Cada contacto es una línea con 11 campos separados por `;`. Cambia el teléfono que toque.
3. Guarda y vuelve a buscar: **no hay que recompilar nada**.

## 7. Añadir una persona nueva

Copia una línea parecida, cambia el `id` por uno nuevo (ej. `PP-16`) y rellena los campos.
Si el campo no aplica (p. ej. sin correo), déjalo vacío entre dos `;`:
`SRV-30;Nuevo Servicio;Cargo;Ayuntamiento;Servicios municipales;916349100;;Plaza Mayor 3;28220…`

## 8. Probar que todo funciona

```bash
./scripts/test.sh        # en Linux: compila ambas versiones y hace ~25 comprobaciones
```

Si algo falla, el script dice exactamente qué comprobación ha fallado (código de salida 1)
o si hay un problema de instalación/datos (código 2). Sin resultados también sale con código 1
a propósito: es lo que esperan los programas automáticos que llamen a este.

## 9. Preguntas frecuentes

- **«No se encontró data/contactos.csv»** → ejecuta el programa desde la raíz del proyecto,
  o pasa la ruta: `--datos /ruta/a/contactos.csv`.
- **«java: command not found» / «dotnet no se reconoce»** → instala el runtime del paso 2.
- **En Windows, PowerShell bloquea los `.ps1`** → usa `-ExecutionPolicy Bypass` como en los ejemplos.
- **Quiero solo los teléfonos de un grupo** → `--grupo PSOE --exportar psoe.csv`
  y abre el CSV en Excel/LibreOffice (separador `;`).

## 10. De dónde salen los datos y licencia

De las páginas oficiales del Ayuntamiento (plaza Mayor 3, 28220 Majadahonda):
<https://www.majadahonda.org/telefonos-de-interes> y el Portal de Transparencia
(<https://transparencia.majadahonda.org/legislatura-2023-2027>), consultadas en diciembre de 2026.
Licencia MIT. Proyecto no oficial, sin afiliación con el Ayuntamiento.
