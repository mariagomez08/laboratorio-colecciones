package bibliotecaDeLibrosUnicos;
/*
Biblioteca de Libros Únicos (HashSet)
• Crear una colección de libros usando un HashSet para asegurar que no haya
títulos duplicados.
• Implementar los siguientes pasos:
1. Agregar libros al conjunto.
2. Mostrar todos los libros disponibles.
3. Verificar si un libro específico está disponible.
4. Contar el número total de libros únicos en la biblioteca.
 */

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        // 1. Agregar libros
        biblioteca.agregarLibro("Cien años de soledad");
        biblioteca.agregarLibro("Orgullo y prejuicio");
        biblioteca.agregarLibro("El Principito");
        biblioteca.agregarLibro("Orgullo y prejuicio");

        // 2. Mostrar libros
        biblioteca.mostrarLibros();

        // 3. Verificar libro
        biblioteca.verificarLibro("El Principito");

        // 4. Contar libros únicos
        biblioteca.mostrarTotalLibros();
    }
}
