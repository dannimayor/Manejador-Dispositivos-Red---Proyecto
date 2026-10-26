package vista;

import controlador.ControladorCiudad;
import java.util.Scanner;
import modelo.Ciudad;
import modelo.Pais;

/**
 * @author Nikol Daniela
 */
public class VistaCiudad {
    
    private ControladorCiudad contCiudad;
    private Scanner leerDatos; 
    private Ciudad objCiudad;

    public VistaCiudad() {
        contCiudad = new ControladorCiudad();
        leerDatos = new Scanner(System.in);
        insertarDatosDefecto();
    }

    private void insertarDatosDefecto() {
        Pais paisBrasil = new Pais(1, "Brasil", "BRA");
        Pais paisColombia = new Pais(2, "Colombia", "COL");
        Pais paisArgentina = new Pais(3, "Argentina", "ARG"); 

        this.objCiudad = new Ciudad(61, "Brasilia", paisBrasil);
        contCiudad.insertar(objCiudad);

        Ciudad c2 = new Ciudad(10, "Bogotá", paisColombia);
        contCiudad.insertar(c2);
        
        Ciudad c3 = new Ciudad(80, "Buenos Aires", paisArgentina);
        contCiudad.insertar(c3);
    }

    private void insertarUnDato() {
        Ciudad nuevaCiudad = new Ciudad();
        
        System.out.println("Digite el ID de la Ciudad:");
        nuevaCiudad.setIdCiudad(leerDatos.nextInt());
        leerDatos.nextLine(); // Limpieza del buffer
        
        System.out.println("Digite el nombre de la Ciudad:");
        nuevaCiudad.setNombre(leerDatos.nextLine());
        
        System.out.println("Digite el nombre del País al que pertenece:");
        String nombrePais = leerDatos.nextLine();  
        
        // CORREGIDO: Se crea el objeto Pais y se asigna a la ciudad
        Pais pAsociado = new Pais();
        pAsociado.setNombre(nombrePais);
        nuevaCiudad.setP(pAsociado);
        
        if (contCiudad.insertar(nuevaCiudad)) { 
            System.out.println("Ciudad Insertada Exitosamente."); 
        } else { 
            System.out.println("Ciudad no Insertada (posible ID duplicado)."); 
        }
    }

    public void menuVista() {
        int opcion = 0;
        do {
            System.out.println("\n--- MENÚ CIUDADES ---"); 
            System.out.println("1. Insertar datos Ciudad"); 
            System.out.println("2. Mostrar Todas las Ciudades"); 
            System.out.println("3. Mostrar una Ciudad"); 
            System.out.println("4. Actualizar una Ciudad"); 
            System.out.println("5. Borrar una Ciudad"); 
            System.out.println("6. Ordenar por id ascendente las Ciudades"); 
            System.out.println("7. Ordenar por id descendente las Ciudades"); 
            System.out.println("8. Salir");
            System.out.println("Digite su opción:");
            
            opcion = leerDatos.nextInt(); 
            leerDatos.nextLine(); // Limpieza del buffer
            
            switch (opcion) {
                case 1:
                    insertarUnDato();
                    break;
                case 2: 
                    contCiudad.consultarTodos(); 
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
                    System.out.println("ORDENAR ASCENDENTE"); 
                    contCiudad.ordenar(false);
                    contCiudad.consultarTodos();
                    break; 
                case 7: 
                    System.out.println("ORDENAR DESCENDENTE");
                    contCiudad.ordenar(true);
                    contCiudad.consultarTodos();
                    break;
                case 8:
                    System.out.println("Saliendo del menú de ciudades...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 8);
    }
    
    private void buscarunDato() {
        System.out.println("Digite el ID de la Ciudad a Buscar: "); 
        this.objCiudad = new Ciudad(); 
        this.objCiudad.setIdCiudad(leerDatos.nextInt());
        leerDatos.nextLine(); // CORREGIDO: Limpieza de buffer agregada
        
        Ciudad resultado = (Ciudad) contCiudad.consultarUno(this.objCiudad);
        if (resultado == null) { 
            System.out.println("Dato no encontrado."); 
        } else { 
            System.out.println(resultado.toString()); 
        }       
    }

    private void actualizarunDato() { 
        System.out.println("Digite el ID de la ciudad a actualizar:");
        this.objCiudad = new Ciudad();
        this.objCiudad.setIdCiudad(leerDatos.nextInt());
        leerDatos.nextLine(); // Limpieza de buffer

        Ciudad encontrado = (Ciudad) contCiudad.consultarUno(this.objCiudad); 
        if (encontrado == null) { 
            System.out.println("Dato no encontrado."); 
        } else { 
            System.out.println("Ciudad seleccionada: " + encontrado.toString()); 
            System.out.println("1. Actualizar el nombre de la Ciudad");
            System.out.println("2. Actualizar el ID/Código de la Ciudad");
            System.out.println("Digite una opción: ");
            
            int opcion = leerDatos.nextInt();
            leerDatos.nextLine(); // Limpieza de buffer
            
            switch (opcion) {
                case 1:
                    System.out.println("Digite el nuevo nombre de la Ciudad: ");
                    encontrado.setNombre(leerDatos.nextLine());
                    break;
                case 2:
                    System.out.println("Digite el nuevo ID de la Ciudad: ");
                    // CORREGIDO: nextInt() en lugar de nextLine() para el ID que es entero
                    encontrado.setIdCiudad(leerDatos.nextInt());
                    leerDatos.nextLine();
                    break;
                default:
                    System.out.println("Esta opción NO existe");
                    break;
            }
            contCiudad.update(encontrado);
            System.out.println("\n--- Lista Actualizada ---");
            contCiudad.consultarTodos();
        } 
    } 

    private void borrarunDato() {
        System.out.println("Digite el ID de la ciudad a borrar:");
        this.objCiudad = new Ciudad();
        this.objCiudad.setIdCiudad(leerDatos.nextInt());
        leerDatos.nextLine();
        
        if (contCiudad.borrar(this.objCiudad)) {
            System.out.println("Ciudad eliminada exitosamente.");
        } else {
            System.out.println("Ciudad no encontrada, no se pudo eliminar.");
        }
    }
}
