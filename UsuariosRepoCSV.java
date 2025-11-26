import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * UsuariosRepoCSV
 * ---------------
 * Almacena usuarios en un fichero CSV plano (users.csv) con el formato:
 *   nombre;saltB64;hashB64
 *
 * - Ventajas: simple, sin dependencias, suficiente para la práctica.
 * - Inconvenientes: sin concurrencia avanzada ni índices; para demo/entorno local.
 */
public class UsuariosRepoCSV {

    private final Path fichero; // ruta al CSV (p. ej., ./users.csv)

    public UsuariosRepoCSV(Path fichero) {
        this.fichero = fichero;
    }

    /**
     * Busca un usuario por nombre (case-insensitive). Devuelve Optional<Usuario>.
     * - Lee el CSV línea a línea y compara el primer campo.
     */
    public synchronized Optional<Usuario> buscar(String nombre) throws IOException {
        if (!Files.exists(fichero)) return Optional.empty();

        try (BufferedReader br = Files.newBufferedReader(fichero, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Formato esperado: nombre;saltB64;hashB64
                String[] p = linea.split(";", -1);
                if (p.length == 3 && p[0].equalsIgnoreCase(nombre)) {
                    return Optional.of(new Usuario(p[0], p[1], p[2]));
                }
            }
        }
        return Optional.empty();
    }

    /**
     * Guarda un nuevo usuario al final del CSV.
     * - Evita duplicados: si el nombre ya existe, lanza IOException.
     */
    public synchronized void guardarNuevo(Usuario u) throws IOException {
        // Asegura carpeta (si tuviera directorio padre); si es sólo "users.csv", parent puede ser null
        Path parent = fichero.getParent();
        if (parent != null) Files.createDirectories(parent);

        // Evita usuarios repetidos
        if (buscar(u.nombre()).isPresent()) {
            throw new IOException("Usuario ya existe: " + u.nombre());
        }

        // Escribe al final si existe; o crea si no
        try (BufferedWriter bw = Files.newBufferedWriter(
                fichero,
                StandardCharsets.UTF_8,
                Files.exists(fichero) ? StandardOpenOption.APPEND : StandardOpenOption.CREATE
        )) {
            bw.write(u.nombre() + ";" + u.saltB64() + ";" + u.hashB64());
            bw.newLine();
        }
    }
}