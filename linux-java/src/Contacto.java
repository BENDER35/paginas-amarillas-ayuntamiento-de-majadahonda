/** Contacto del directorio. Campos alineados con data/contactos.csv (separador ';'). */
public record Contacto(
        String id,
        String nombre,
        String cargoRol,
        String grupo,
        String categoria,
        String telefono,
        String email,
        String direccion,
        String localidad,
        String web,
        String notas) {

    /** Texto completo normalizado para búsquedas sin acentos ni mayúsculas. */
    String textoBuscable() {
        return Directorio.normalizar(String.join(" ",
                id, nombre, cargoRol, grupo, categoria, telefono, email,
                direccion, localidad, web, notas));
    }

    String formatLinea() {
        return String.format("%-8s | %-38s | %-55s | %s",
                id, recortar(nombre, 38), recortar(cargoRol, 55), telefono);
    }

    String formatDetalle() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID        : ").append(id).append('\n');
        sb.append("Nombre    : ").append(nombre).append('\n');
        sb.append("Cargo     : ").append(cargoRol).append('\n');
        sb.append("Grupo     : ").append(grupo).append('\n');
        sb.append("Categoría : ").append(categoria).append('\n');
        sb.append("Teléfono  : ").append(telefono).append('\n');
        if (!email.isBlank()) sb.append("Email     : ").append(email).append('\n');
        sb.append("Dirección : ").append(direccion).append(", ").append(localidad).append('\n');
        if (!web.isBlank()) sb.append("Web       : ").append(web).append('\n');
        if (!notas.isBlank()) sb.append("Notas     : ").append(notas).append('\n');
        return sb.toString().stripTrailing();
    }

    /** Línea CSV de salida (separador ';'). */
    String aCsv() {
        return String.join(";", id, nombre, cargoRol, grupo, categoria, telefono,
                email, direccion, localidad, web, notas);
    }

    static String recortar(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max - 1) + "…";
    }
}
