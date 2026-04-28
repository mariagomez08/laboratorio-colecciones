package listaDeTareas;

public class Main {

    public static void main(String[] args) {

        ListaTareas lista = new ListaTareas();

        // Agregar tareas
        lista.agregarTarea("Hacer ejercicio");
        lista.agregarTarea("Estudiar Java");
        lista.agregarTarea("Comprar comida");

        // Mostrar tareas
        lista.mostrarTareas();

        // Completar una tarea
        lista.completarTarea("Comprar comida");

        // Mostrar nuevamente
        lista.mostrarTareas();

        // Mostrar pendientes
        lista.mostrarPendientes();
    }
}


