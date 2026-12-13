import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Páginas Amarillas del Ayuntamiento de Majadahonda — versión Linux (Java).
 *
 * Uso:
 *   java PaginasAmarillasMajadahonda --listar
 *   java PaginasAmarillasMajadahonda --buscar "alcaldesa"
 *   java PaginasAmarillasMajadahonda --grupo Vox
 *   java PaginasAmarillasMajadahonda --categoria "Servicios municipales"
 *   java PaginasAmarillasMajadahonda --telefono 916349100
 *   java PaginasAmarillasMajadahonda --detalle PP-06
 *   java PaginasAmarillasMajadahonda --buscar policia --exportar salida.csv
 *   java PaginasAmarillasMajadahonda            (menú interactivo)
 */
public final class PaginasAmarillasMajadahonda {

    static final String VERSION = "1.0.0";
    static final String TITULO = "Páginas Amarillas del Ayuntamiento de Majadahonda";

    public static void main(String[] args) {
        int codigo;
        try {
            codigo = ejecutar(args);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            codigo = 2;
        }
        System.exit(codigo);
    }

    static int ejecutar(String[] args) throws IOException {
        // --ayuda / --version no necesitan cargar los datos
        for (String a : args) {
            if (a.equals("--version") || a.equals("-v")) {
                System.out.println(TITULO + " v" + VERSION + " (Java)");
                return 0;
            }
            if (a.equals("--ayuda") || a.equals("-h") || a.equals("--help") || a.equals("help")) {
                System.out.println(ayuda());
                return 0;
            }
        }

        Opciones op = Opciones.parsear(args);
        if (op.error != null) {
            System.err.println("Error de uso: " + op.error);
            System.err.println("Prueba con --ayuda");
            return 2;
        }

        Directorio dir = Directorio.cargar(op.datos == null ? null : Path.of(op.datos));

        if (op.categorias) {
            op.categoriasList(dir);
            return 0;
        }
        if (op.grupos) {
            dir.grupos().forEach(g -> System.out.println("- " + g));
            return 0;
        }
        if (op.detalleId != null) {
            var encontrado = dir.porId(op.detalleId);
            if (encontrado.isEmpty()) {
                System.out.println("Sin resultados para el id: " + op.detalleId);
                return 1;
            }
            System.out.println(encontrado.get().formatDetalle());
            return 0;
        }

        List<Contacto> resultados = op.aplicarFiltros(dir);

        if (op.exportar != null) {
            exportar(resultados, Path.of(op.exportar));
            System.out.println("Exportados " + resultados.size()
                    + " contactos a " + op.exportar);
            return resultados.isEmpty() ? 1 : 0;
        }

        // Sin argumentos: menú interactivo (útil en terminal)
        if (op.sinFiltros() && System.console() != null) {
            return menuInteractivo(dir);
        }

        System.out.println(TITULO + " — " + resultados.size()
                + " contacto(s) en " + dir.origen());
        for (Contacto c : resultados) System.out.println(c.formatLinea());
        return resultados.isEmpty() ? 1 : 0;
    }

    private static int menuInteractivo(Directorio dir) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        System.out.println("== " + TITULO + " v" + VERSION + " (Java) ==");
        System.out.println("Directorio: " + dir.tamano() + " contactos");
        while (true) {
            System.out.print("""
                    \n--- Menú ---
                    1) Listar todo
                    2) Buscar texto (nombre, cargo, teléfono…)
                    3) Ver por grupo político
                    4) Ver por categoría
                    5) Detalle por ID
                    0) Salir
                    Elige una opción: """);
            String opcion = sc.hasNextLine() ? sc.nextLine().trim() : "0";
            switch (opcion) {
                case "1" -> dir.contactos().forEach(c -> System.out.println(c.formatLinea()));
                case "2" -> {
                    System.out.print("Texto a buscar: ");
                    String q = sc.hasNextLine() ? sc.nextLine().trim() : "";
                    var r = dir.buscar(q);
                    r.forEach(c -> System.out.println(c.formatLinea()));
                    if (r.isEmpty()) System.out.println("Sin resultados.");
                }
                case "3" -> {
                    System.out.println("Grupos: " + dir.grupos());
                    System.out.print("Grupo: ");
                    String q = sc.hasNextLine() ? sc.nextLine().trim() : "";
                    dir.porGrupo(q).forEach(c -> System.out.println(c.formatLinea()));
                }
                case "4" -> {
                    System.out.println("Categorías: " + dir.categorias());
                    System.out.print("Categoría: ");
                    String q = sc.hasNextLine() ? sc.nextLine().trim() : "";
                    dir.porCategoria(q).forEach(c -> System.out.println(c.formatLinea()));
                }
                case "5" -> {
                    System.out.print("ID (ej. PP-06): ");
                    String id = sc.hasNextLine() ? sc.nextLine().trim() : "";
                    dir.porId(id).ifPresentOrElse(
                            c -> System.out.println(c.formatDetalle()),
                            () -> System.out.println("Sin resultados."));
                }
                case "0", "" -> { System.out.println("¡Hasta luego!"); return 0; }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    static void exportar(List<Contacto> lista, Path destino) throws IOException {
        String cabecera = "id;nombre;cargo_rol;grupo;categoria;telefono;email;direccion;localidad;web;notas";
        List<String> lineas = new ArrayList<>();
        lineas.add(cabecera);
        lista.forEach(c -> lineas.add(c.aCsv()));
        if (destino.getParent() != null) Files.createDirectories(destino.getParent());
        Files.write(destino, lineas, StandardCharsets.UTF_8);
    }

    static String ayuda() {
        return """
                %s v%s (Java)

                Busca datos de contacto y personas de referencia del
                Ayuntamiento de Majadahonda (Plaza Mayor, 3 — 28220).

                Uso:
                  PaginasAmarillasMajadahonda [--datos <ruta.csv>] [opciones]
                  PaginasAmarillasMajadahonda          (sin opciones: menú interactivo)

                Opciones:
                  --listar                 Lista todos los contactos (por defecto)
                  --buscar <texto>         Busca en nombre, cargo, grupo, teléfono…
                  --grupo <grupo>          Filtra por grupo (PP, Vox, PSOE…)
                  --categoria <categoría>  Filtra por categoría
                  --telefono <texto>       Busca por dígitos del teléfono
                  --detalle <ID>           Muestra la ficha completa de un contacto
                  --categorias             Lista las categorías disponibles
                  --grupos                 Lista los grupos disponibles
                  --exportar <fichero>     Exporta el resultado a CSV (; )
                  --datos <ruta.csv>       Ruta alternativa a data/contactos.csv
                  --ayuda                  Esta ayuda
                  --version                Versión del programa

                Ejemplos:
                  --buscar alcaldesa
                  --buscar "policia local"
                  --grupo Vox
                  --categoria Gobierno
                  --telefono 916349100
                  --detalle PP-06
                  --buscar mayore --exportar mayores.csv

                Notas: la búsqueda ignora acentos y mayúsculas
                («María» encuentra «maria»). Códigos de salida:
                0 = correcto, 1 = sin resultados, 2 = error de uso/datos.
                """.formatted(TITULO, VERSION);
    }

    /** Opciones de línea de comandos (combinables). */
    static final class Opciones {
        String buscar, grupo, categoria, telefono, detalleId, exportar, datos, error;
        boolean categorias, grupos;

        boolean sinFiltros() {
            return buscar == null && grupo == null && categoria == null
                    && telefono == null && detalleId == null && exportar == null
                    && !categorias && !grupos;
        }

        List<Contacto> aplicarFiltros(Directorio dir) {
            List<Contacto> r = dir.contactos();
            if (buscar != null) r = dir.buscar(buscar);
            if (grupo != null) r = intersectar(r, dir.porGrupo(grupo));
            if (categoria != null) r = intersectar(r, dir.porCategoria(categoria));
            if (telefono != null) r = intersectar(r, dir.porTelefono(telefono));
            return r;
        }

        private List<Contacto> intersectar(List<Contacto> a, List<Contacto> b) {
            return a.stream().filter(b::contains).toList();
        }

        void categoriasList(Directorio dir) { dir.categorias().forEach(c -> System.out.println("- " + c)); }

        static Opciones parsear(String[] args) {
            Opciones op = new Opciones();
            for (int i = 0; i < args.length; i++) {
                String a = args[i];
                switch (a) {
                    case "--listar", "-l" -> { /* por defecto */ }
                    case "--categorias" -> op.categorias = true;
                    case "--grupos" -> op.grupos = true;
                    case "--buscar", "--grupo", "--categoria", "--telefono",
                         "--detalle", "--exportar", "--datos" -> {
                        if (i + 1 >= args.length) {
                            op.error = "La opción " + a + " necesita un valor.";
                            return op;
                        }
                        String v = args[++i];
                        switch (a) {
                            case "--buscar" -> op.buscar = v;
                            case "--grupo" -> op.grupo = v;
                            case "--categoria" -> op.categoria = v;
                            case "--telefono" -> op.telefono = v;
                            case "--detalle" -> op.detalleId = v;
                            case "--exportar" -> op.exportar = v;
                            case "--datos" -> op.datos = v;
                        }
                    }
                    case "--buscar=" -> op.buscar = valorTrasIgual(args, a);
                    default -> {
                        if (a.startsWith("--buscar=")) op.buscar = a.substring(9);
                        else if (a.startsWith("--grupo=")) op.grupo = a.substring(8);
                        else if (a.startsWith("--categoria=")) op.categoria = a.substring(12);
                        else if (a.startsWith("--telefono=")) op.telefono = a.substring(11);
                        else if (a.startsWith("--detalle=")) op.detalleId = a.substring(10);
                        else if (a.startsWith("--exportar=")) op.exportar = a.substring(11);
                        else if (a.startsWith("--datos=")) op.datos = a.substring(8);
                        else if (!a.startsWith("-")) {
                            // Texto suelto = búsqueda libre (cómodo: «programa alcaldesa»)
                            op.buscar = (op.buscar == null) ? a : op.buscar + " " + a;
                        } else {
                            op.error = "Opción desconocida: " + a;
                            return op;
                        }
                    }
                }
            }
            return op;
        }

        private static String valorTrasIgual(String[] args, String a) { return a.substring(9); }
    }
}
