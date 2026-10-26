package vista;

import controlador.ControladorDispRed;
import java.util.Scanner;
import modelo.DispositivosRed;

/**
 * Vista para la gestión de Dispositivos de Red.
 *
 * @author Nikol Daniela
 */
public class VistaDispositivosRed {

    private ControladorDispRed contDispRed;
    private Scanner leerDatos;
    private DispositivosRed disRed;

    public VistaDispositivosRed() {
        contDispRed = new ControladorDispRed();
        leerDatos = new Scanner(System.in);
        insertarDatosDefecto();
    }

    private void insertarDatosDefecto() {
        this.disRed = new DispositivosRed(1, "Cisco", "Router123", "123", "192.168.1.1", 12, "Activo", "Router");
        if (contDispRed.insertar(disRed)) {
            System.out.println("Dispositivo de red insertado: " + disRed.getMarca());
        }

        this.disRed = new DispositivosRed(2, "Fortinet", "Firewall123", "4123", "192.168.1.2", 12, "Activo", "Firewall");
        if (contDispRed.insertar(disRed)) {
            System.out.println("Dispositivo de red insertado: " + disRed.getMarca());
        }

        DispositivosRed disRed1 = new DispositivosRed(3, "MikroTik", "RouterRB", "555", "192.168.1.3", 15, "Activo", "Router");
        if (contDispRed.insertar(disRed1)) {
            System.out.println("Dispositivo de red insertado: " + disRed1.getMarca());
        }
    }

    private void insertarUnDato() {
        DispositivosRed nuevoDis = new DispositivosRed();

        System.out.print("Digite el ID: ");
        nuevoDis.setId(leerDatos.nextInt());
        leerDatos.nextLine(); // Limpieza de buffer

        System.out.print("Digite la Marca: ");
        nuevoDis.setMarca(leerDatos.nextLine());

        System.out.print("Digite el Modelo: ");
        nuevoDis.setModelo(leerDatos.nextLine());

        System.out.print("Digite el Número de Serie: ");
        nuevoDis.setNumeroSerie(leerDatos.nextLine());

        System.out.print("Digite la Dirección IP: ");
        nuevoDis.setDireccionIP(leerDatos.nextLine());

        System.out.print("Digite el Consumo Eléctrico (W): ");
        nuevoDis.setConsumoElectrico(leerDatos.nextInt());
        leerDatos.nextLine();

        System.out.print("Digite el Estado (Activo/Inactivo): ");
        nuevoDis.setEstado(leerDatos.nextLine());

        System.out.print("Digite el Tipo (Router/Switch/Firewall): ");
        nuevoDis.setTipo(leerDatos.nextLine());

        if (contDispRed.insertar(nuevoDis)) {
            System.out.println("Dispositivo Insertado Exitosamente.");
        } else {
            System.out.println("Dispositivo no Insertado (posible ID duplicado).");
        }
    }

    public void menuVista() {
        boolean salir = false;
        do {
            System.out.println("\n--- MENÚ DISPOSITIVOS DE RED ---");
            System.out.println("1. Insertar datos Dispositivo");
            System.out.println("2. Mostrar Todos los Dispositivos");
            System.out.println("3. Mostrar un Dispositivo");
            System.out.println("4. Actualizar un Dispositivo");
            System.out.println("5. Borrar un Dispositivo");
            System.out.println("6. Ordenar por ID ascendente");
            System.out.println("7. Ordenar por ID descendente");
            System.out.println("8. Regresar al Menú Principal");
            System.out.print("Digite su opción: ");

            int var = leerDatos.nextInt();
            leerDatos.nextLine();

            switch (var) {
                case 1:
                    insertarUnDato();
                    break;
                case 2:
                    contDispRed.consultarTodos();
                    break;
                case 3:
                    buscarunDato();
                    break;
                case 4:
                    actualizarunDato();
                    break;
                case 5:
                    borrarunDato();
                    break;
                case 6:
                    System.out.println("--- ORDENAR ASCENDENTE ---");
                    contDispRed.ordenar(false);
                    contDispRed.consultarTodos();
                    break;
                case 7:
                    System.out.println("--- ORDENAR DESCENDENTE ---");
                    contDispRed.ordenar(true);
                    contDispRed.consultarTodos();
                    break;
                case 8:
                    salir = true;
                    System.out.println("Regresando al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (!salir);
    }

    private void buscarunDato() {
        System.out.print("Digite el ID a buscar: ");
        this.disRed = new DispositivosRed();
        this.disRed.setId(leerDatos.nextInt());
        leerDatos.nextLine();

        DispositivosRed resultado = (DispositivosRed) contDispRed.consultarUno(this.disRed);
        if (resultado == null) {
            System.out.println("Dato no encontrado :) ");
        } else {
            System.out.println(resultado.toString());
        }
    }

    private void actualizarunDato() {
        System.out.print("Digite el ID del dispositivo a actualizar: ");
        this.disRed = new DispositivosRed();
        this.disRed.setId(leerDatos.nextInt());
        leerDatos.nextLine();

        DispositivosRed encontrado = (DispositivosRed) contDispRed.consultarUno(this.disRed);

        if (encontrado == null) {
            System.out.println("Dato no encontrado :) ");
        } else {
            System.out.println("Dispositivo encontrado: " + encontrado.toString());
            System.out.println("1. Actualizar la marca del dispositivo");
            System.out.println("2. Actualizar el modelo del dispositivo");
            System.out.println("3. Actualizar el número de serie del dispositivo");
            System.out.println("4. Actualizar dirección IP del dispositivo");
            System.out.print("Digite una opción: ");

            int var = leerDatos.nextInt();
            leerDatos.nextLine();

            switch (var) {
                case 1 -> {
                    System.out.print("Digite la nueva marca del dispositivo: ");
                    encontrado.setMarca(leerDatos.nextLine());
                }
                case 2 -> {
                    System.out.print("Digite el nuevo modelo del dispositivo: ");
                    encontrado.setModelo(leerDatos.nextLine());
                }
                case 3 -> {
                    System.out.print("Digite el nuevo número de serie del dispositivo: ");
                    encontrado.setNumeroSerie(leerDatos.nextLine());
                }
                case 4 -> {
                    System.out.print("Digite la nueva dirección IP del dispositivo: ");
                    encontrado.setDireccionIP(leerDatos.nextLine());
                }
                default -> System.out.println("Esta opción NO existe");
            }
            contDispRed.update(encontrado);
            System.out.println("\n--- Lista Actualizada ---");
            contDispRed.consultarTodos();
        }
    }

    private void borrarunDato() {
        System.out.print("Digite el ID del dato a borrar: ");
        this.disRed = new DispositivosRed();
        this.disRed.setId(leerDatos.nextInt());
        leerDatos.nextLine();

        if (contDispRed.borrar(this.disRed)) {
            System.out.println("Dispositivo eliminado exitosamente.");
        } else {
            System.out.println("Dato no encontrado, no se pudo eliminar.");
        }
    }
}