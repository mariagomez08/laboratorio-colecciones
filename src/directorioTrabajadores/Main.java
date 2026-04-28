package directorioTrabajadores;

public class Main {

    public static void main(String[] args) {

        DirectorioTrabajadores directorio = new DirectorioTrabajadores();

        // 1. Agregar trabajadores
        directorio.agregarTrabajador("Maria", 300000);
        directorio.agregarTrabajador("Carlos", 400000);
        directorio.agregarTrabajador("Laura", 500000);

        // 2. Mostrar trabajadores
        directorio.mostrarTrabajadores();

        // 3. Actualizar salario
        directorio.actualizarSalario("Carlos", 5000000);

        // Mostrar nuevamente
        directorio.mostrarTrabajadores();

        // 4. Calcular promedio
        directorio.mostrarPromedioSalarios();
    }
}