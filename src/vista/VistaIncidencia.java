/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ControladorIncidencia;
import java.util.Scanner;
import modelo.Incidencia;

/**
 *
 * @author fmont
 */
public class VistaIncidencia {
    private ControladorIncidencia controlador;
    private Scanner leer;

    public VistaIncidencia() {
        controlador = new ControladorIncidencia();
        leer = new Scanner(System.in);
    }

    public void menuVista() {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n=============================================");
            System.out.println("       GESTIÓN DE INCIDENCIAS / TICKETS      ");
            System.out.println("=============================================");
            System.out.println("1. Registrar Incidencia");
            System.out.println("2. Consultar Incidencia por ID");
            System.out.println("3. Listar todas las Incidencias");
            System.out.println("4. Actualizar Incidencia");
            System.out.println("5. Eliminar Incidencia");
            System.out.println("6. Ordenar por Nivel de Severidad (Burbuja)");
            System.out.println("7. Regresar al Menú Principal");
            System.out.print("Digite una opción: ");

            int opcion = leer.nextInt();
            leer.nextLine(); // Limpiar búfer de lectura

            switch (opcion) {
                case 1:
                    registrarIncidencia();
                    break;
                case 2:
                    consultarIncidencia();
                    break;
                case 3:
                    controlador.consultarTodos();
                    break;
                case 4:
                    actualizarIncidencia();
                    break;
                case 5:
                    eliminarIncidencia();
                    break;
                case 6:
                    ordenarPorSeveridad();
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

    private void registrarIncidencia() {
        System.out.println("\n--- REGISTRAR NUEVA INCIDENCIA ---");
        System.out.print("Digite el ID de la incidencia: ");
        int id = leer.nextInt();
        leer.nextLine();

        System.out.print("Digite el código de error: ");
        String codigoError = leer.nextLine();

        System.out.print("Digite la descripción de la falla: ");
        String descripcionFalla = leer.nextLine();

        System.out.print("Digite el nivel de severidad (Bajo, Medio, Crítico): ");
        String nivelSeveridad = leer.nextLine();

        System.out.print("Digite la fecha (DD/MM/AAAA): ");
        String fecha = leer.nextLine();

        System.out.print("Digite el estado (ABIERTA, EN_PROCESO, RESUELTA): ");
        String estado = leer.nextLine();

        System.out.print("Digite el ID del dispositivo afectado: ");
        int idDispositivo = leer.nextInt();

        System.out.print("Digite el ID del ingeniero asignado/que atendió: ");
        int idIngeniero = leer.nextInt();
        leer.nextLine();

        Incidencia nuevaIncidencia = new Incidencia(id, codigoError, descripcionFalla, nivelSeveridad, fecha, estado, idDispositivo, idIngeniero);

        if (controlador.insertar(nuevaIncidencia)) {
            System.out.println("Incidencia registrada exitosamente.");
        } else {
            System.out.println("Error: Ya existe una incidencia con ese ID.");
        }
    }

    private void consultarIncidencia() {
        System.out.println("\n--- CONSULTAR INCIDENCIA POR ID ---");
        System.out.print("Digite el ID de la incidencia a buscar: ");
        int id = leer.nextInt();
        leer.nextLine();

        Incidencia incBusqueda = new Incidencia();
        incBusqueda.setId(id);

        Object resultado = controlador.consultarUno(incBusqueda);

        if (resultado != null) {
            System.out.println("Incidencia encontrada:");
            System.out.println(resultado.toString());
        } else {
            System.out.println("No se encontró ninguna incidencia con el ID " + id);
        }
    }

    private void actualizarIncidencia() {
        System.out.println("\n--- ACTUALIZAR INCIDENCIA ---");
        System.out.print("Digite el ID de la incidencia a actualizar: ");
        int id = leer.nextInt();
        leer.nextLine();

        Incidencia incBusqueda = new Incidencia();
        incBusqueda.setId(id);

        Object resultado = controlador.consultarUno(incBusqueda);

        if (resultado == null) {
            System.out.println("Incidencia no encontrada.");
            return;
        }

        System.out.println("Incidencia actual encontrada: " + resultado.toString());
        System.out.println("Ingrese los nuevos datos:");

        System.out.print("Nuevo código de error: ");
        String codigoError = leer.nextLine();

        System.out.print("Nueva descripción de falla: ");
        String descripcionFalla = leer.nextLine();

        System.out.print("Nuevo nivel de severidad (Bajo, Medio, Crítico): ");
        String nivelSeveridad = leer.nextLine();

        System.out.print("Nueva fecha (DD/MM/AAAA): ");
        String fecha = leer.nextLine();

        System.out.print("Nuevo estado (ABIERTA, EN_PROCESO, RESUELTA): ");
        String estado = leer.nextLine();

        System.out.print("Nuevo ID del dispositivo afectado: ");
        int idDispositivo = leer.nextInt();

        System.out.print("Nuevo ID del ingeniero asignado: ");
        int idIngeniero = leer.nextInt();
        leer.nextLine();

        Incidencia incActualizada = new Incidencia(id, codigoError, descripcionFalla, nivelSeveridad, fecha, estado, idDispositivo, idIngeniero);

        if (controlador.update(incActualizada) != null) {
            System.out.println("Incidencia actualizada con éxito.");
        } else {
            System.out.println("No se pudo actualizar la incidencia.");
        }
    }

    private void eliminarIncidencia() {
        System.out.println("\n--- ELIMINAR INCIDENCIA ---");
        System.out.print("Digite el ID de la incidencia a eliminar: ");
        int id = leer.nextInt();
        leer.nextLine();

        Incidencia incBusqueda = new Incidencia();
        incBusqueda.setId(id);

        if (controlador.borrar(incBusqueda)) {
            System.out.println("Incidencia eliminada exitosamente.");
        } else {
            System.out.println("No se encontró la incidencia con ID " + id);
        }
    }

    private void ordenarPorSeveridad() {
        System.out.println("\n--- ORDENAR INCIDENCIAS POR SEVERIDAD (BURBUJA) ---");
        System.out.println("1. Ascendente");
        System.out.println("2. Descendente");
        System.out.print("Seleccione el orden: ");
        int opt = leer.nextInt();
        leer.nextLine();

        boolean descendente = (opt == 2);
        if (controlador.ordenar(descendente)) {
            System.out.println("Incidencias ordenadas por nivel de severidad exitosamente.");
            controlador.consultarTodos();
        } else {
            System.out.println("No hay incidencias para ordenar.");
        }
    }
}
