/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ControladorGerenteIT;
import modelo.GerenteIT;
import java.util.Scanner;

/**
 *
 * @author fmont
 */
public class VistaGerenteIT {
    private ControladorGerenteIT controlGerente;
    private Scanner leerDatos;

    public VistaGerenteIT() {
        this.controlGerente = new ControladorGerenteIT();
        this.leerDatos = new Scanner(System.in);
        cargarDatosDefecto();
    }

    private void cargarDatosDefecto() {
        // Datos de prueba iniciales
        controlGerente.insertar(new GerenteIT(1, "Carlos", "Gómez", "3001234567", "carlos.gomez@empresa.com", "Alto", "Admin123"));
        controlGerente.insertar(new GerenteIT(2, "Ana", "Martínez", "3109876543", "ana.martinez@empresa.com", "Medio", "Pass456"));
    }

    public void menuVista() {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n=== GESTIÓN DE GERENTES DE IT ===");
            System.out.println("1. Registrar nuevo Gerente de IT");
            System.out.println("2. Consultar un Gerente de IT (Búsqueda Binaria)");
            System.out.println("3. Consultar todos los Gerentes de IT");
            System.out.println("4. Ordenar Gerentes de IT (Algoritmo Burbuja)");
            System.out.println("5. Actualizar Gerente de IT");
            System.out.println("6. Eliminar Gerente de IT");
            System.out.println("7. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            int opcion = leerDatos.nextInt();
            leerDatos.nextLine(); // Limpieza de buffer

            switch (opcion) {
                case 1:
                    registrarGerente();
                    break;
                case 2:
                    consultarUno();
                    break;
                case 3:
                    controlGerente.consultarTodos();
                    break;
                case 4:
                    ordenarBurbuja();
                    break;
                case 5:
                    actualizarGerente();
                    break;
                case 6:
                    eliminarGerente();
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

    private void registrarGerente() {
        System.out.println("\n--- REGISTRAR GERENTE DE IT ---");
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

        System.out.print("Ingrese Nivel de Acceso (Ej: Alto, Medio, Total): ");
        String nivelAcceso = leerDatos.nextLine();

        System.out.print("Ingrese Contraseña: ");
        String contrasena = leerDatos.nextLine();

        GerenteIT nuevoGerente = new GerenteIT(id, nombre, apellido, telefono, correo, nivelAcceso, contrasena);

        if (controlGerente.insertar(nuevoGerente)) {
            System.out.println("Gerente de IT registrado exitosamente.");
        } else {
            System.out.println("Error: Ya existe un Gerente de IT con ese ID.");
        }
    }

    private void consultarUno() {
        System.out.println("\n--- BÚSQUEDA BINARIA DE GERENTE DE IT ---");
        System.out.print("Ingrese el ID a buscar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        GerenteIT criterio = new GerenteIT(id, "", "", "", "", "", "");
        GerenteIT encontrado = (GerenteIT) controlGerente.consultarUno(criterio);

        if (encontrado != null) {
            System.out.println("Gerente Encontrado: " + encontrado);
        } else {
            System.out.println("No se encontró ningún Gerente de IT con ese ID.");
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
        if (controlGerente.ordenar(descendente)) {
            System.out.println("Lista ordenada correctamente.");
            controlGerente.consultarTodos();
        } else {
            System.out.println("La lista está vacía.");
        }
    }

    private void actualizarGerente() {
        System.out.println("\n--- ACTUALIZAR GERENTE DE IT ---");
        System.out.print("Ingrese el ID del Gerente a modificar: ");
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

        System.out.print("Ingrese el nuevo Nivel de Acceso: ");
        String nivelAcceso = leerDatos.nextLine();

        System.out.print("Ingrese la nueva Contraseña: ");
        String contrasena = leerDatos.nextLine();

        GerenteIT actualizado = new GerenteIT(id, nombre, apellido, telefono, correo, nivelAcceso, contrasena);
        Object resultado = controlGerente.update(actualizado);

        if (resultado != null) {
            System.out.println("Gerente de IT actualizado exitosamente.");
        } else {
            System.out.println("Error: No se encontró el Gerente de IT con ese ID.");
        }
    }

    private void eliminarGerente() {
        System.out.println("\n--- ELIMINAR GERENTE DE IT ---");
        System.out.print("Ingrese el ID del Gerente a eliminar: ");
        int id = leerDatos.nextInt();
        leerDatos.nextLine();

        GerenteIT criterio = new GerenteIT(id, "", "", "", "", "", "");
        if (controlGerente.borrar(criterio)) {
            System.out.println("Gerente de IT eliminado correctamente.");
        } else {
            System.out.println("Error: No se encontró el Gerente de IT con ese ID.");
        }
    }
}
