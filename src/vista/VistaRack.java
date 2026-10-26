/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ControladorRack;
import modelo.Rack;
import java.util.Scanner;

/**
 *
 * @author fmont
 */
public class VistaRack {
    private ControladorRack controlRack;
    private Scanner leerDatos;

    public VistaRack() {
        this.controlRack = new ControladorRack();
        this.leerDatos = new Scanner(System.in);
        cargarDatosDefecto();
    }

    private void cargarDatosDefecto() {
        // Datos de prueba iniciales
        controlRack.insertar(new Rack(1, "RK-A101", 42));
        controlRack.insertar(new Rack(2, "RK-B202", 24));
    }

    public void menuVista() {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n=== GESTIÓN DE RACKS ===");
            System.out.println("1. Registrar nuevo Rack");
            System.out.println("2. Consultar un Rack (Búsqueda Binaria)");
            System.out.println("3. Consultar todos los Racks");
            System.out.println("4. Ordenar Racks (Algoritmo Burbuja)");
            System.out.println("5. Actualizar Rack");
            System.out.println("6. Eliminar Rack");
            System.out.println("7. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            int opcion = leerDatos.nextInt();
            leerDatos.nextLine(); // Limpieza de buffer

            switch (opcion) {
                case 1:
                    registrarRack();
                    break;
                case 2:
                    consultarUno();
                    break;
                case 3:
                    controlRack.consultarTodos();
                    break;
                case 4:
                    ordenarBurbuja();
                    break;
                case 5:
                    actualizarRack();
                    break;
                case 6:
                    eliminarRack();
                    break;
                case 7:
                    regresar = true;
                    System.out.println("Regresando al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
                    break;
            }
        }
    }

    private void registrarRack() {
        System.out.println("\n--- REGISTRAR RACK ---");
        System.out.print("Ingrese ID del Rack: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        System.out.print("Ingrese Código Alfanumérico (Ej: RK-A101): ");
        String codigo = leerDatos.nextLine();

        System.out.print("Ingrese Capacidad en Unidades (U): ");
        int capacidad = leerDatos.nextInt();
        leerDatos.nextLine();

        Rack nuevoRack = new Rack(id, codigo, capacidad);

        if (controlRack.insertar(nuevoRack)) {
            System.out.println("Rack registrado exitosamente.");
        } else {
            System.out.println("Error: Ya existe un Rack con ese ID.");
        }
    }

    private void consultarUno() {
        System.out.println("\n--- BÚSQUEDA BINARIA DE RACK ---");
        System.out.print("Ingrese el ID del Rack a buscar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        Rack criterio = new Rack(id, "", 0);
        Rack encontrado = (Rack) controlRack.consultarUno(criterio);

        if (encontrado != null) {
            System.out.println("Rack Encontrado: " + encontrado);
        } else {
            System.out.println("No se encontró ningún Rack con ese ID.");
        }
    }

    private void ordenarBurbuja() {
        System.out.println("\n--- ORDENAR CON ALGORITMO BURBUJA ---");
        System.out.println("1. Ascendente (Menor a Mayor ID)");
        System.out.println("2. Descendente (Mayor a Menor ID)");
        System.out.print("Seleccione orden: ");
        int op = leerDatos.nextInt();
        leerDatos.nextLine();

        boolean descendente = (op == 2);
        if (controlRack.ordenar(descendente)) {
            System.out.println("Lista ordenada correctamente.");
            controlRack.consultarTodos();
        } else {
            System.out.println("La lista está vacía.");
        }
    }

    private void actualizarRack() {
        System.out.println("\n--- ACTUALIZAR RACK ---");
        System.out.print("Ingrese el ID del Rack a modificar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        System.out.print("Ingrese el nuevo Código Alfanumérico: ");
        String codigo = leerDatos.nextLine();

        System.out.print("Ingrese la nueva Capacidad en Unidades (U): ");
        int capacidad = leerDatos.nextInt();
        leerDatos.nextLine();

        Rack actualizado = new Rack(id, codigo, capacidad);
        Object resultado = controlRack.update(actualizado);

        if (resultado != null) {
            System.out.println("Rack actualizado exitosamente.");
        } else {
            System.out.println("Error: No se encontró el Rack con ese ID.");
        }
    }

    private void eliminarRack() {
        System.out.println("\n--- ELIMINAR RACK ---");
        System.out.print("Ingrese el ID del Rack a eliminar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        Rack criterio = new Rack(id, "", 0);
        if (controlRack.borrar(criterio)) {
            System.out.println("Rack eliminado correctamente.");
        } else {
            System.out.println("Error: No se encontró el Rack con ese ID.");
        }
    }
}
