package listaDeTareas;

import java.util.ArrayList;
import java.util.List;

public class ListaTareas {


    private List<String> tareas = new ArrayList<>();

    // 1. Agregar tarea
    public void agregarTarea(String tarea) {
        tareas.add(tarea);
        System.out.println("Tarea agregada: " + tarea);
    }

    // 2. Mostrar tareas
    public void mostrarTareas() {
        System.out.println("\n--- LISTA DE TAREAS ---");

        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            for (String tarea : tareas) {
                System.out.println(tarea);

            }
        }
    }

    // 3. Marcar completada
    public void completarTarea(String tarea) {

        if (tareas.contains(tarea)) {
            tareas.remove(tarea);
            System.out.println("Tarea completada: " + tarea);
        } else {
            System.out.println("La tarea no existe");
        }

    }

    // 4. Contar pendientes
    public void mostrarPendientes() {
        System.out.println("Tareas pendientes: " + tareas.size());
    }
}