/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ControladorIngenieroSoporte;
import modelo.IngenieroSoporte;
import java.util.Scanner;

/**
 *
 * @author fmont
 */
public class VistaIngenieroSoporte {
    private ControladorIngenieroSoporte controlIngeniero;
    private Scanner leerDatos;

    public VistaIngenieroSoporte() {
        this.controlIngeniero = new ControladorIngenieroSoporte();
        this.leerDatos = new Scanner(System.in);
        cargarDatosDefecto();
    }

    private void cargarDatosDefecto() {
        // Datos de prueba iniciales
        controlIngeniero.insertar(new IngenieroSoporte(1, "David", "Torres", "3151112233", "david.torres@empresa.com", "Redes", 3500000, "Diurno"));
        controlIngeniero.insertar(new IngenieroSoporte(2, "Laura", "Ríos", "3164445566", "laura.rios@empresa.com", "Servidores", 3800000, "Nocturno"));
    }

    public void menuVista() {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n=== GESTIÓN DE INGENIEROS DE SOPORTE ===");
            System.out.println("1. Registrar nuevo Ingeniero de Soporte");
            System.out.println("2. Consultar un Ingeniero de Soporte (Búsqueda Binaria)");
            System.out.println("3. Consultar todos los Ingenieros de Soporte");
            System.out.println("4. Ordenar Ingenieros de Soporte (Algoritmo Burbuja)");
            System.out.println("5. Actualizar Ingeniero de Soporte");
            System.out.println("6. Eliminar Ingeniero de Soporte");
            System.out.println("7. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            int opcion = leerDatos.nextInt();
            leerDatos.nextLine(); // Limpieza de buffer

            switch (opcion) {
                case 1:
                    registrarIngeniero();
                    break;
                case 2:
                    consultarUno();
                    break;
                case 3:
                    controlIngeniero.consultarTodos();
                    break;
                case 4:
                    ordenarBurbuja();
                    break;
                case 5:
                    actualizarIngeniero();
                    break;
                case 6:
                    eliminarIngeniero();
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

    private void registrarIngeniero() {
        System.out.println("\n--- REGISTRAR INGENIERO DE SOPORTE ---");
        System.out.print("Ingrese ID: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        System.out.print("Ingrese Nombre: ");
        String nombre = leerDatos.nextLine();

        System.out.print("Ingrese Apellido: ");
        String apellido = leerDatos.nextLine();

        System.out.print("Ingrese Teléfono: ");
        String telefono = leerDatos.nextLine();

        System.out.print("Ingrese Correo Corporativo: ");
        String correo = leerDatos.nextLine();

        System.out.print("Ingrese Especialidad (Ej: Redes, Servidores, Storage): ");
        String especialidad = leerDatos.nextLine();

        System.out.print("Ingrese Salario: ");
        double salario = leerDatos.nextDouble();
        leerDatos.nextLine();

        System.out.print("Ingrese Turno (Ej: Diurno, Nocturno, Rotativo): ");
        String turno = leerDatos.nextLine();

        IngenieroSoporte nuevoIngeniero = new IngenieroSoporte(id, nombre, apellido, telefono, correo, especialidad, salario, turno);

        if (controlIngeniero.insertar(nuevoIngeniero)) {
            System.out.println("Ingeniero de Soporte registrado exitosamente.");
        } else {
            System.out.println("Error: Ya existe un Ingeniero de Soporte con ese ID.");
        }
    }

    private void consultarUno() {
        System.out.println("\n--- BÚSQUEDA BINARIA DE INGENIERO DE SOPORTE ---");
        System.out.print("Ingrese el ID a buscar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        IngenieroSoporte criterio = new IngenieroSoporte(id, "", "", "", "", "", 0, "");
        IngenieroSoporte encontrado = (IngenieroSoporte) controlIngeniero.consultarUno(criterio);

        if (encontrado != null) {
            System.out.println("Ingeniero Encontrado: " + encontrado);
        } else {
            System.out.println("No se encontró ningún Ingeniero de Soporte con ese ID.");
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
        if (controlIngeniero.ordenar(descendente)) {
            System.out.println("Lista ordenada correctamente.");
            controlIngeniero.consultarTodos();
        } else {
            System.out.println("La lista está vacía.");
        }
    }

    private void actualizarIngeniero() {
        System.out.println("\n--- ACTUALIZAR INGENIERO DE SOPORTE ---");
        System.out.print("Ingrese el ID del Ingeniero a modificar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        System.out.print("Ingrese el nuevo Nombre: ");
        String nombre = leerDatos.nextLine();

        System.out.print("Ingrese el nuevo Apellido: ");
        String apellido = leerDatos.nextLine();

        System.out.print("Ingrese el nuevo Teléfono: ");
        String telefono = leerDatos.nextLine();

        System.out.print("Ingrese el nuevo Correo Corporativo: ");
        String correo = leerDatos.nextLine();

        System.out.print("Ingrese la nueva Especialidad: ");
        String especialidad = leerDatos.nextLine();

        System.out.print("Ingrese el nuevo Salario: ");
        double salario = leerDatos.nextDouble();
        leerDatos.nextLine();

        System.out.print("Ingrese el nuevo Turno: ");
        String turno = leerDatos.nextLine();

        IngenieroSoporte actualizado = new IngenieroSoporte(id, nombre, apellido, telefono, correo, especialidad, salario, turno);
        Object resultado = controlIngeniero.update(actualizado);

        if (resultado != null) {
            System.out.println("Ingeniero de Soporte actualizado exitosamente.");
        } else {
            System.out.println("Error: No se encontró el Ingeniero de Soporte con ese ID.");
        }
    }

    private void eliminarIngeniero() {
        System.out.println("\n--- ELIMINAR INGENIERO DE SOPORTE ---");
        System.out.print("Ingrese el ID del Ingeniero a eliminar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        IngenieroSoporte criterio = new IngenieroSoporte(id, "", "", "", "", "", 0, "");
        if (controlIngeniero.borrar(criterio)) {
            System.out.println("Ingeniero de Soporte eliminado correctamente.");
        } else {
            System.out.println("Error: No se encontró el Ingeniero de Soporte con ese ID.");
        }
    }
}
