package listaDeTareas;

public class Main {

    public static void main(String[] args) {

        ListaTareas lista = new ListaTareas();

        // Agregar tareas
        lista.agregarTarea("Hacer ejercicio");
        lista.agregarTarea("Regar las plantas");
        lista.agregarTarea("Hacer mercado");

        // Mostrar tareas
        lista.mostrarTareas();

        // Completar una tarea
        lista.completarTarea("Regar las plantas");

        // Mostrar nuevamente
        lista.mostrarTareas();

        // Mostrar pendientes
        lista.mostrarPendientes();
    }
}


