package directorioTrabajadores;
import java.util.HashMap;
import java.util.Map;

/*
3. Directorio de Trabajadores con Salarios (HashMap)
• Crear un directorio de trabajadores usando un HashMap, donde:
• La clave sea el nombre del trabajador.
• El valor sea su salario.
• Implementar los siguientes pasos:
• Agregar trabajadores con su salario al directorio.
• Mostrar todos los trabajadores y sus salarios.
• Actualizar el salario de un trabajador específico.
• Calcular el salario promedio de todos los trabajadores.
 */
public class DirectorioTrabajadores {

    private Map<String, Double> trabajadores = new HashMap<>();

    // 1. Agregar trabajador
    public void agregarTrabajador(String nombre, double salario) {
        trabajadores.put(nombre, salario);
        System.out.println("Trabajador agregado: " + nombre);
    }

    // 2. Mostrar trabajadores
    public void mostrarTrabajadores() {
        System.out.println("\n---DIRECTORIO TRABAJADORES---");

        if (trabajadores.isEmpty()) {
            System.out.println("No hay trabajadores registrados.");
        } else {
            for (String nombre : trabajadores.keySet()) {
                System.out.println(nombre + "Salario:" + trabajadores.get(nombre));
            }
        }
    }

    // 3. Actualizar salario
    public void actualizarSalario(String nombre, double nuevoSalario) {

        if (trabajadores.containsKey(nombre)) {
            trabajadores.put(nombre, nuevoSalario);
            System.out.println("Salario actualizado de " + nombre);
        } else {
            System.out.println("El trabajador no existe.");
        }

    }

    // 4. Calcular promedio
    public void mostrarPromedioSalarios() {

        double suma = 0;

        for (double salario : trabajadores.values()) {
            suma += salario;
        }

        double promedio = suma / trabajadores.size();

        System.out.println("Salario promedio: " + promedio);
    }
}