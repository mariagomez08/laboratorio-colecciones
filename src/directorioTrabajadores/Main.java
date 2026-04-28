package directorioTrabajadores;

public class Main {

    public static void main(String[] args) {

        DirectorioTrabajadores directorio = new DirectorioTrabajadores();

        // 1. Agregar trabajadores
        directorio.agregarTrabajador("Maria", 2500);
        directorio.agregarTrabajador("Carlos", 3200);
        directorio.agregarTrabajador("Laura", 2800);

        // 2. Mostrar trabajadores
        directorio.mostrarTrabajadores();

        // 3. Actualizar salario
        directorio.actualizarSalario("Carlos", 3500);

        // Mostrar nuevamente
        directorio.mostrarTrabajadores();

        // 4. Calcular promedio
        directorio.mostrarPromedioSalarios();
    }
}