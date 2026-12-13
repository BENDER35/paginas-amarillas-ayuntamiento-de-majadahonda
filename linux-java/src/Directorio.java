import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/** Carga data/contactos.csv y ofrece búsquedas insensibles a acentos/mayúsculas. */
public final class Directorio {

    private final List<Contacto> contactos;
    private final Path origen;

    private Directorio(List<Contacto> contactos, Path origen) {
        this.contactos = contactos;
        this.origen = origen;
    }

    public List<Contacto> contactos() { return contactos; }
    public Path origen() { return origen; }
    public int tamano() { return contactos.size(); }

    public static Directorio cargar(Path rutaDatos) throws IOException {
        Path ruta = (rutaDatos != null) ? rutaDatos : localizarDatos();
        if (ruta == null || !Files.isRegularFile(ruta)) {
            throw new IOException("No se encontró data/contactos.csv. "
                    + "Ejecuta desde la raíz del proyecto o usa --datos <ruta>.");
        }
        List<String> lineas = Files.readAllLines(ruta, StandardCharsets.UTF_8);
        List<Contacto> lista = new ArrayList<>();
        boolean primera = true;
        for (String linea : lineas) {
            if (linea.isBlank()) continue;
            if (primera) { primera = false; continue; } // cabecera
            String[] p = linea.split(";", -1);
            if (p.length < 11) continue; // fila incompleta: se ignora
            for (int i = 0; i < p.length; i++) p[i] = p[i].trim();
            lista.add(new Contacto(p[0], p[1], p[2], p[3], p[4], p[5],
                    p[6], p[7], p[8], p[9], p[10]));
        }
        if (lista.isEmpty()) throw new IOException("El fichero de datos está vacío: " + ruta);
        return new Directorio(List.copyOf(lista), ruta);
    }

    /** Busca data/contactos.csv subiendo desde el cwd y desde la ubicación del .jar/.class. */
    static Path localizarDatos() {
        String env = System.getenv("PAGINAS_DATOS");
        List<Path> anclas = new ArrayList<>();
        if (env != null && !env.isBlank()) anclas.add(Path.of(env));
        anclas.add(Path.of("").toAbsolutePath());
        try {
            Path codigo = Path.of(Directorio.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI());
            anclas.add(Files.isDirectory(codigo) ? codigo : codigo.getParent());
        } catch (URISyntaxException | RuntimeException ignored) {
            // sin ancla adicional: se usan solo el cwd y la variable de entorno
        }
        for (Path ancla : anclas) {
            if (ancla == null) continue;
            Path actual = ancla;
            for (int nivel = 0; nivel < 6 && actual != null; nivel++) {
                Path candidato = actual.resolve("data/contactos.csv");
                if (Files.isRegularFile(candidato)) return candidato;
                // También vale desde linux-java/ o windows-dotnet/ (data en ../data)
                Path alternativo = actual.resolve("../data/contactos.csv").normalize();
                if (Files.isRegularFile(alternativo)) return alternativo;
                actual = actual.getParent();
            }
        }
        return null;
    }

    public List<Contacto> buscar(String texto) {
        String q = normalizar(texto);
        if (q.isBlank()) return contactos;
        return contactos.stream()
                .filter(c -> c.textoBuscable().contains(q))
                .collect(Collectors.toList());
    }

    public List<Contacto> porTelefono(String texto) {
        String q = soloDigitos(texto);
        if (q.isBlank()) return List.of();
        return contactos.stream()
                .filter(c -> soloDigitos(c.telefono()).contains(q)
                        || soloDigitos(c.notas()).contains(q))
                .collect(Collectors.toList());
    }

    public List<Contacto> porGrupo(String grupo) {
        String q = normalizar(grupo);
        return contactos.stream()
                .filter(c -> normalizar(c.grupo()).contains(q))
                .collect(Collectors.toList());
    }

    public List<Contacto> porCategoria(String categoria) {
        String q = normalizar(categoria);
        return contactos.stream()
                .filter(c -> normalizar(c.categoria()).contains(q))
                .collect(Collectors.toList());
    }

    public Optional<Contacto> porId(String id) {
        return contactos.stream()
                .filter(c -> c.id().equalsIgnoreCase(id.trim()))
                .findFirst();
    }

    public Set<String> grupos() {
        Set<String> s = new LinkedHashSet<>();
        contactos.forEach(c -> s.add(c.grupo()));
        return s;
    }

    public Set<String> categorias() {
        Set<String> s = new LinkedHashSet<>();
        contactos.forEach(c -> s.add(c.categoria()));
        return s;
    }

    /** minúsculas + sin acentos + espacios simples: «María» == «maria» */
    public static String normalizar(String texto) {
        if (texto == null) return "";
        String n = Normalizer.normalize(texto, Normalizer.Form.NFD);
        n = n.replaceAll("\\p{M}+", "");
        return n.toLowerCase(Locale.ROOT).trim().replaceAll("\\s+", " ");
    }

    public static String soloDigitos(String texto) {
        return texto == null ? "" : texto.replaceAll("\\D", "");
    }
}
