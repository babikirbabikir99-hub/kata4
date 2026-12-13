package software.ulpgc.kata4.catalogo;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class Catalogo {
    private final Map<Integer, Libro> libros = new HashMap<>();
    private int siguienteId = 1;

    public synchronized Libro crear(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }

        String tituloLimpio = titulo.strip();
        if (tituloLimpio.length() > 80) {
            throw new IllegalArgumentException("El título puede tener hasta 80 caracteres");
        }

        Libro libro = new Libro(siguienteId++, tituloLimpio);        libros.put(libro.id(), libro);
        return libro;
    }

    public synchronized Optional<Libro> buscar(int id) {
        return Optional.ofNullable(libros.get(id));
    }
}