package bibliotecaDeLibrosUnicos;

import java.util.HashSet;
import java.util.Set;

public class Biblioteca {

    private Set<String> libros = new HashSet<>();

    // 1. Agregar libro
    public void agregarLibro(String libro) {
        libros.add(libro);
        System.out.println("Libro agregado: " + libro);
    }

    // 2. Mostrar libros
    public void mostrarLibros() {
        System.out.println("\n--- LIBROS DISPONIBLES ---");

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            for (String libro : libros) {
                System.out.println(libro);
            }
        }
    }

    // 3. Verificar libro
    public void verificarLibro(String libro) {

        if (libros.contains(libro)) {
            System.out.println("El libro si esta disponible: " + libro);
        } else {
            System.out.println("El libro no esta disponible.");
        }

    }

    // 4. Contar libros únicos
    public void mostrarTotalLibros() {
        System.out.println("Total de libros es:  " + libros.size());
    }
}