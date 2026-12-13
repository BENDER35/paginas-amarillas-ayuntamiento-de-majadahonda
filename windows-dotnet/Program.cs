using System.Globalization;
using System.Text;

// Páginas Amarillas del Ayuntamiento de Majadahonda — versión Windows (.NET 8)
// Busca datos de contacto y personas de referencia del Ayuntamiento de Majadahonda
// (Plaza Mayor, 3 — 28220 Majadahonda, Madrid) en data/contactos.csv.
//
// Uso:
//   PaginasAmarillasAyuntamientoMajadahonda.exe --listar
//   PaginasAmarillasAyuntamientoMajadahonda.exe --buscar "alcaldesa"
//   PaginasAmarillasAyuntamientoMajadahonda.exe --grupo Vox
//   PaginasAmarillasAyuntamientoMajadahonda.exe --detalle PP-06
//   PaginasAmarillasAyuntamientoMajadahonda.exe            (menú interactivo)
//   dotnet run --project windows-dotnet -- --buscar policia

const string Version = "1.0.0";
const string Titulo = "Páginas Amarillas del Ayuntamiento de Majadahonda";

return Ejecutar(args);

static int Ejecutar(string[] args)
{
    try { Console.OutputEncoding = Encoding.UTF8; } catch { /* consola antigua */ }

    foreach (var a in args)
    {
        if (a is "--version" or "-v")
        {
            Console.WriteLine($"{Titulo} v{Version} (.NET)");
            return 0;
        }
        if (a is "--ayuda" or "-h" or "--help" or "help")
        {
            Console.WriteLine(Ayuda());
            return 0;
        }
    }

    var op = Opciones.Parsear(args);
    if (op.Error != null)
    {
        Console.Error.WriteLine("Error de uso: " + op.Error);
        Console.Error.WriteLine("Prueba con --ayuda");
        return 2;
    }

    Directorio dir;
    try
    {
        dir = Directorio.Cargar(op.Datos);
    }
    catch (Exception ex)
    {
        Console.Error.WriteLine("Error: " + ex.Message);
        return 2;
    }

    if (op.Categorias)
    {
        foreach (var c in dir.Categorias()) Console.WriteLine("- " + c);
        return 0;
    }
    if (op.Grupos)
    {
        foreach (var g in dir.Grupos()) Console.WriteLine("- " + g);
        return 0;
    }
    if (op.DetalleId != null)
    {
        var c = dir.PorId(op.DetalleId);
        if (c == null)
        {
            Console.WriteLine("Sin resultados para el id: " + op.DetalleId);
            return 1;
        }
        Console.WriteLine(c.FormatoDetalle());
        return 0;
    }

    var resultados = op.AplicarFiltros(dir);

    if (op.Exportar != null)
    {
        Exportar(resultados, op.Exportar);
        Console.WriteLine($"Exportados {resultados.Count} contactos a {op.Exportar}");
        return resultados.Count == 0 ? 1 : 0;
    }

    if (op.SinFiltros() && !Console.IsInputRedirected)
    {
        return MenuInteractivo(dir);
    }

    Console.WriteLine($"{Titulo} — {resultados.Count} contacto(s) en {dir.Origen}");
    foreach (var c in resultados) Console.WriteLine(c.FormatoLinea());
    return resultados.Count == 0 ? 1 : 0;
}

static int MenuInteractivo(Directorio dir)
{
    Console.WriteLine($"== {Titulo} v{Version} (.NET) ==");
    Console.WriteLine($"Directorio: {dir.Tamano} contactos");
    while (true)
    {
        Console.Write(
            "\n--- Menú ---\n" +
            "1) Listar todo\n" +
            "2) Buscar texto (nombre, cargo, teléfono…)\n" +
            "3) Ver por grupo político\n" +
            "4) Ver por categoría\n" +
            "5) Detalle por ID\n" +
            "0) Salir\n" +
            "Elige una opción: ");
        var opcion = Console.ReadLine()?.Trim() ?? "0";
        switch (opcion)
        {
            case "1":
                foreach (var c in dir.Contactos) Console.WriteLine(c.FormatoLinea());
                break;
            case "2":
                Console.Write("Texto a buscar: ");
                var q = Console.ReadLine()?.Trim() ?? "";
                var r = dir.Buscar(q);
                foreach (var c in r) Console.WriteLine(c.FormatoLinea());
                if (r.Count == 0) Console.WriteLine("Sin resultados.");
                break;
            case "3":
                Console.WriteLine("Grupos: " + string.Join(", ", dir.Grupos()));
                Console.Write("Grupo: ");
                dir.PorGrupo(Console.ReadLine()?.Trim() ?? "")
                    .ForEach(c => Console.WriteLine(c.FormatoLinea()));
                break;
            case "4":
                Console.WriteLine("Categorías: " + string.Join(", ", dir.Categorias()));
                Console.Write("Categoría: ");
                dir.PorCategoria(Console.ReadLine()?.Trim() ?? "")
                    .ForEach(c => Console.WriteLine(c.FormatoLinea()));
                break;
            case "5":
                Console.Write("ID (ej. PP-06): ");
                var det = dir.PorId(Console.ReadLine()?.Trim() ?? "");
                Console.WriteLine(det?.FormatoDetalle() ?? "Sin resultados.");
                break;
            case "0":
            case "":
                Console.WriteLine("¡Hasta luego!");
                return 0;
            default:
                Console.WriteLine("Opción no válida.");
                break;
        }
    }
}

static void Exportar(List<Contacto> lista, string destino)
{
    var lineas = new List<string>
    {
        "id;nombre;cargo_rol;grupo;categoria;telefono;email;direccion;localidad;web;notas"
    };
    lineas.AddRange(lista.Select(c => c.ACsv()));
    var dir = Path.GetDirectoryName(Path.GetFullPath(destino));
    if (!string.IsNullOrEmpty(dir)) Directory.CreateDirectory(dir);
    File.WriteAllLines(destino, lineas, new UTF8Encoding(false));
}

static string Ayuda() => $@"
{Titulo} v{Version} (.NET)

Busca datos de contacto y personas de referencia del
Ayuntamiento de Majadahonda (Plaza Mayor, 3 — 28220).

Uso:
  PaginasAmarillasAyuntamientoMajadahonda.exe [--datos <ruta.csv>] [opciones]
  PaginasAmarillasAyuntamientoMajadahonda.exe          (sin opciones: menú interactivo)

Opciones:
  --listar                 Lista todos los contactos (por defecto)
  --buscar <texto>         Busca en nombre, cargo, grupo, teléfono…
  --grupo <grupo>          Filtra por grupo (PP, Vox, PSOE…)
  --categoria <categoría>  Filtra por categoría
  --telefono <texto>       Busca por dígitos del teléfono
  --detalle <ID>           Muestra la ficha completa de un contacto
  --categorias             Lista las categorías disponibles
  --grupos                 Lista los grupos disponibles
  --exportar <fichero>     Exporta el resultado a CSV (;)
  --datos <ruta.csv>       Ruta alternativa a data\contactos.csv
  --ayuda                  Esta ayuda
  --version                Versión del programa

Ejemplos:
  --buscar alcaldesa
  --buscar ""policia local""
  --grupo Vox
  --categoria Gobierno
  --telefono 916349100
  --detalle PP-06
  --buscar mayore --exportar mayores.csv

Notas: la búsqueda ignora acentos y mayúsculas
(«María» encuentra «maria»). Códigos de salida:
0 = correcto, 1 = sin resultados, 2 = error de uso/datos.
";

/* ------------------------------------------------------------------ */
/*  Contacto                                                           */
/* ------------------------------------------------------------------ */
sealed record Contacto(
    string Id, string Nombre, string CargoRol, string Grupo, string Categoria,
    string Telefono, string Email, string Direccion, string Localidad,
    string Web, string Notas)
{
    public string TextoBuscable() => Directorio.Normalizar(string.Join(" ",
        Id, Nombre, CargoRol, Grupo, Categoria, Telefono, Email,
        Direccion, Localidad, Web, Notas));

    public string FormatoLinea() =>
        $"{Id,-8} | {Recortar(Nombre, 38),-38} | {Recortar(CargoRol, 55),-55} | {Telefono}";

    public string FormatoDetalle()
    {
        var sb = new StringBuilder();
        sb.AppendLine("ID        : " + Id);
        sb.AppendLine("Nombre    : " + Nombre);
        sb.AppendLine("Cargo     : " + CargoRol);
        sb.AppendLine("Grupo     : " + Grupo);
        sb.AppendLine("Categoría : " + Categoria);
        sb.AppendLine("Teléfono  : " + Telefono);
        if (!string.IsNullOrWhiteSpace(Email)) sb.AppendLine("Email     : " + Email);
        sb.AppendLine($"Dirección : {Direccion}, {Localidad}");
        if (!string.IsNullOrWhiteSpace(Web)) sb.AppendLine("Web       : " + Web);
        if (!string.IsNullOrWhiteSpace(Notas)) sb.AppendLine("Notas     : " + Notas);
        return sb.ToString().TrimEnd();
    }

    public string ACsv() => string.Join(";",
        Id, Nombre, CargoRol, Grupo, Categoria, Telefono, Email,
        Direccion, Localidad, Web, Notas);

    private static string Recortar(string s, int max) =>
        s.Length <= max ? s : s[..(max - 1)] + "…";
}

/* ------------------------------------------------------------------ */
/*  Directorio (carga + búsqueda)                                      */
/* ------------------------------------------------------------------ */
sealed class Directorio
{
    private readonly List<Contacto> _contactos;
    public string Origen { get; }
    public IReadOnlyList<Contacto> Contactos => _contactos;
    public int Tamano => _contactos.Count;

    private Directorio(List<Contacto> contactos, string origen)
    {
        _contactos = contactos;
        Origen = origen;
    }

    public static Directorio Cargar(string? rutaDatos)
    {
        var ruta = rutaDatos ?? LocalizarDatos()
            ?? throw new IOException(
                "No se encontró data\\contactos.csv. Ejecuta desde la raíz del " +
                "proyecto o usa --datos <ruta>.");
        if (!File.Exists(ruta))
            throw new IOException("No se encontró el fichero de datos: " + ruta);

        var lista = new List<Contacto>();
        var lineas = File.ReadAllLines(ruta, Encoding.UTF8);
        var primera = true;
        foreach (var linea in lineas)
        {
            if (string.IsNullOrWhiteSpace(linea)) continue;
            if (primera) { primera = false; continue; } // cabecera
            var p = linea.Split(';');
            if (p.Length < 11) continue; // fila incompleta: se ignora
            for (var i = 0; i < p.Length; i++) p[i] = p[i].Trim();
            lista.Add(new Contacto(p[0], p[1], p[2], p[3], p[4], p[5],
                p[6], p[7], p[8], p[9], p[10]));
        }
        if (lista.Count == 0)
            throw new IOException("El fichero de datos está vacío: " + ruta);
        return new Directorio(lista, ruta);
    }

    // Busca data\contactos.csv subiendo desde el cwd y desde la carpeta del .exe
    private static string? LocalizarDatos()
    {
        var anclas = new List<string>();
        var env = Environment.GetEnvironmentVariable("PAGINAS_DATOS");
        if (!string.IsNullOrWhiteSpace(env)) anclas.Add(env);
        anclas.Add(Directory.GetCurrentDirectory());
        var exe = AppContext.BaseDirectory;
        if (!string.IsNullOrWhiteSpace(exe)) anclas.Add(exe);

        foreach (var ancla in anclas)
        {
            var actual = ancla;
            for (var nivel = 0; nivel < 6 && !string.IsNullOrEmpty(actual); nivel++)
            {
                var candidato = Path.Combine(actual, "data", "contactos.csv");
                if (File.Exists(candidato)) return candidato;
                var alternativo = Path.GetFullPath(
                    Path.Combine(actual, "..", "data", "contactos.csv"));
                if (File.Exists(alternativo)) return alternativo;
                actual = Directory.GetParent(actual)?.FullName ?? "";
            }
        }
        return null;
    }

    public List<Contacto> Buscar(string texto)
    {
        var q = Normalizar(texto);
        return q.Length == 0
            ? new List<Contacto>(_contactos)
            : _contactos.Where(c => c.TextoBuscable().Contains(q)).ToList();
    }

    public List<Contacto> PorTelefono(string texto)
    {
        var q = SoloDigitos(texto);
        return q.Length == 0
            ? new List<Contacto>()
            : _contactos.Where(c =>
                SoloDigitos(c.Telefono).Contains(q) ||
                SoloDigitos(c.Notas).Contains(q)).ToList();
    }

    public List<Contacto> PorGrupo(string grupo) =>
        _contactos.Where(c => Normalizar(c.Grupo).Contains(Normalizar(grupo))).ToList();

    public List<Contacto> PorCategoria(string categoria) =>
        _contactos.Where(c => Normalizar(c.Categoria).Contains(Normalizar(categoria))).ToList();

    public Contacto? PorId(string id) =>
        _contactos.FirstOrDefault(c =>
            string.Equals(c.Id, id.Trim(), StringComparison.OrdinalIgnoreCase));

    public IEnumerable<string> Grupos() =>
        _contactos.Select(c => c.Grupo).Distinct();

    public IEnumerable<string> Categorias() =>
        _contactos.Select(c => c.Categoria).Distinct();

    // minúsculas + sin acentos + espacios simples: «María» == «maria»
    public static string Normalizar(string? texto)
    {
        if (string.IsNullOrWhiteSpace(texto)) return "";
        var sinAcentos = texto.Normalize(NormalizationForm.FormD);
        var sb = new StringBuilder();
        foreach (var ch in sinAcentos)
        {
            if (CharUnicodeInfo.GetUnicodeCategory(ch) != UnicodeCategory.NonSpacingMark)
                sb.Append(ch);
        }
        var minus = sb.ToString().ToLowerInvariant();
        return string.Join(" ", minus.Split(' ', StringSplitOptions.RemoveEmptyEntries));
    }

    public static string SoloDigitos(string? texto) =>
        string.IsNullOrEmpty(texto)
            ? ""
            : new string(texto.Where(char.IsDigit).ToArray());
}

/* ------------------------------------------------------------------ */
/*  Opciones de línea de comandos (combinables)                        */
/* ------------------------------------------------------------------ */
sealed class Opciones
{
    public string? Buscar, Grupo, Categoria, Telefono, DetalleId, Exportar, Datos, Error;
    public bool Categorias, Grupos;

    public bool SinFiltros() =>
        Buscar == null && Grupo == null && Categoria == null && Telefono == null
        && DetalleId == null && Exportar == null && !Categorias && !Grupos;

    public List<Contacto> AplicarFiltros(Directorio dir)
    {
        var r = new List<Contacto>(dir.Contactos);
        if (Buscar != null) r = dir.Buscar(Buscar);
        if (Grupo != null) r = r.Intersect(dir.PorGrupo(Grupo)).ToList();
        if (Categoria != null) r = r.Intersect(dir.PorCategoria(Categoria)).ToList();
        if (Telefono != null) r = r.Intersect(dir.PorTelefono(Telefono)).ToList();
        return r;
    }

    public static Opciones Parsear(string[] args)
    {
        var op = new Opciones();
        for (var i = 0; i < args.Length; i++)
        {
            var a = args[i];
            switch (a)
            {
                case "--listar":
                case "-l":
                    break; // por defecto
                case "--categorias": op.Categorias = true; break;
                case "--grupos": op.Grupos = true; break;
                case "--buscar":
                case "--grupo":
                case "--categoria":
                case "--telefono":
                case "--detalle":
                case "--exportar":
                case "--datos":
                    if (i + 1 >= args.Length)
                    {
                        op.Error = $"La opción {a} necesita un valor.";
                        return op;
                    }
                    var v = args[++i];
                    switch (a)
                    {
                        case "--buscar": op.Buscar = v; break;
                        case "--grupo": op.Grupo = v; break;
                        case "--categoria": op.Categoria = v; break;
                        case "--telefono": op.Telefono = v; break;
                        case "--detalle": op.DetalleId = v; break;
                        case "--exportar": op.Exportar = v; break;
                        case "--datos": op.Datos = v; break;
                    }
                    break;
                default:
                    if (a.StartsWith("--buscar=")) op.Buscar = a[9..];
                    else if (a.StartsWith("--grupo=")) op.Grupo = a[8..];
                    else if (a.StartsWith("--categoria=")) op.Categoria = a[12..];
                    else if (a.StartsWith("--telefono=")) op.Telefono = a[11..];
                    else if (a.StartsWith("--detalle=")) op.DetalleId = a[10..];
                    else if (a.StartsWith("--exportar=")) op.Exportar = a[11..];
                    else if (a.StartsWith("--datos=")) op.Datos = a[8..];
                    else if (!a.StartsWith("-"))
                    {
                        // Texto suelto = búsqueda libre (cómodo: «programa alcaldesa»)
                        op.Buscar = op.Buscar == null ? a : op.Buscar + " " + a;
                    }
                    else
                    {
                        op.Error = "Opción desconocida: " + a;
                        return op;
                    }
                    break;
            }
        }
        return op;
    }
}
