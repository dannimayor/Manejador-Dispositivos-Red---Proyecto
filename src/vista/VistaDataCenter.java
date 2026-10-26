/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ControladorDataCenter;
import modelo.DataCenter;
import java.util.Scanner;


/**
 *
 * @author fmont
 */
public class VistaDataCenter {
    private ControladorDataCenter controlDC;
    private Scanner leerDatos;

    public VistaDataCenter() {
        this.controlDC = new ControladorDataCenter();
        this.leerDatos = new Scanner(System.in);
        cargarDatosDefecto(); // Para Pruebas Rapidas
    }

    private void cargarDatosDefecto() {
        controlDC.insertar(new DataCenter(1, "DC Bogotá Central", null, null));
        controlDC.insertar(new DataCenter(2, "DC Medellín Sur", null, null));
    }

    public void menuVista() {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n=== GESTIÓN DE DATA CENTERS ===");
            System.out.println("1. Registrar nuevo DataCenter");
            System.out.println("2. Consultar un DataCenter (Búsqueda Binaria)");
            System.out.println("3. Consultar todos los DataCenters");
            System.out.println("4. Ordenar DataCenters (Algoritmo Burbuja)");
            System.out.println("5. Actualizar DataCenter");
            System.out.println("6. Eliminar DataCenter");
            System.out.println("7. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            int opcion = leerDatos.nextInt();
            leerDatos.nextLine(); 

            switch (opcion) {
                case 1:
                    registrarDataCenter();
                    break;
                case 2:
                    consultarUno();
                    break;
                case 3:
                    
                    controlDC.consultarTodos();
                    break;
                case 4:
                    ordenarBurbuja();
                    break;
                case 5:
                    actualizarDataCenter();
                    break;
                case 6:
                    eliminarDataCenter();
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

    private void registrarDataCenter() {
        System.out.println("\n--- REGISTRAR DATA CENTER ---");
        System.out.print("Ingrese ID del DataCenter: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine(); 

        System.out.print("Ingrese Nombre del DataCenter: ");
        String nombre = leerDatos.nextLine();

        DataCenter nuevoDC = new DataCenter(id, nombre, null, null);

        if (controlDC.insertar(nuevoDC)) {
            System.out.println("DataCenter registrado exitosamente.");
        } else {
            System.out.println("Error: Ya existe un DataCenter con ese ID.");
        }
    }

    private void consultarUno() {
        System.out.println("\n--- BÚSQUEDA BINARIA DE DATA CENTER ---");
        System.out.print("Ingrese el ID a buscar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        DataCenter criterio = new DataCenter(id, "", null, null);
        DataCenter encontrado = (DataCenter) controlDC.consultarUno(criterio);

        if (encontrado != null) {
            System.out.println("DataCenter Encontrado: " + encontrado);
        } else {
            System.out.println("No se encontró ningún DataCenter con ese ID.");
        }
    }

    private void ordenarBurbuja() {
        System.out.println("\n--- ORDENAR CON ALGORITMO BURBUJA ---");
        System.out.println("1. Ascendente (Menor a Mayor)");
        System.out.println("2. Descendente (Mayor a Menor)");
        System.out.print("Seleccione orden: ");
        int op = leerDatos.nextInt();
        leerDatos.nextLine();

        boolean descendente = (op == 2);
        if (controlDC.ordenar(descendente)) {
            System.out.println("Lista ordenada correctamente.");
            controlDC.consultarTodos();
        } else {
            System.out.println("La lista está vacía.");
        }
    }

    private void actualizarDataCenter() {
        System.out.println("\n--- ACTUALIZAR DATA CENTER ---");
        System.out.print("Ingrese el ID del DataCenter a modificar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        System.out.print("Ingrese el nuevo Nombre: ");
        String nuevoNombre = leerDatos.nextLine();

        DataCenter actualizado = new DataCenter(id, nuevoNombre, null, null);
        Object resultado = controlDC.update(actualizado);

        if (resultado != null) {
            System.out.println("DataCenter actualizado exitosamente.");
        } else {
            System.out.println("Error: No se encontró el DataCenter a actualizar.");
        }
    }

    private void eliminarDataCenter() {
        System.out.println("\n--- ELIMINAR DATA CENTER ---");
        System.out.print("Ingrese el ID del DataCenter a eliminar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        DataCenter criterio = new DataCenter(id, "", null, null);
        if (controlDC.borrar(criterio)) {
            System.out.println("DataCenter eliminado correctamente.");
        } else {
            System.out.println("Error: No se encontró el DataCenter con ese ID.");
        }
    }
}

