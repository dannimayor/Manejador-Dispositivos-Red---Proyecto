package vista;

import modelo.Pais;
import controlador.ControladorPais;
import java.util.Scanner;
/**
 *
 * @author Nikol Daniela
 */
public class VistaPais {
 
    private ControladorPais contPais; 
    private Scanner leerDatos; 
    Pais objPais; 

    public VistaPais() { 
        contPais = new ControladorPais(); 
        leerDatos = new Scanner(System.in); 
        insertarDatosDefecto();
    }
    private void insertarDatosDefecto() {
        this.objPais = new Pais (1, "Brasil", "BRA");
        if (contPais.insertar(objPais)){ 
            System.out.println("País insertado: " + objPais.getNombre()); 
        }
        
        this.objPais = new Pais(2, "COLOMBIA", "COL");
        if (contPais.insertar(objPais)){ 
            System.out.println("País insertado: " + objPais.getNombre()); 
        }
        Pais objPais1= new Pais(3, "Argentina", "ARG"); 
        if (contPais.insertar(objPais1)){ 
            System.out.println("País insertado: " + objPais1.getNombre()); 
        }
    }
    
    private void insertarUnDato(){
    Pais nuevoPais = new Pais();
    
    System.out.println("Digite el ID");
    nuevoPais.setIdPais(leerDatos.nextInt());

    leerDatos.nextLine(); 
    
    System.out.println("Digite el nombre del Pais");
    nuevoPais.setNombre(leerDatos.nextLine());
    
    System.out.println("Digite el CODIGO ISO (letras mayúsculas)");
    nuevoPais.setCodigoISO(leerDatos.nextLine());  
    
    if (contPais.insertar(nuevoPais)) { 
        System.out.println("País Insertado Exitosamente."); 
    } else { 
        System.out.println("País no Insertado (posible ID duplicado)."); 
    }
}
    public void menuVista(){ 
        System.out.println("\n--- MENÚ PAÍSES ---"); 
        System.out.println("1. Insertar datos País"); 
        System.out.println("2. Mostrar Todos los Países"); 
        System.out.println("3. Mostrar un País"); 
        System.out.println("4. Actualizar un País"); 
        System.out.println("5. Borrar un País"); 
        System.out.println("6. Ordenar por id ascendente los Países"); 
        System.out.println("7. Ordenar por id descendente los Países"); 
        System.out.println("Digite su opción:");
        
        int var = leerDatos.nextInt(); 
        leerDatos.nextLine();
        
        
        switch (var) {
            case 1:
                insertarUnDato();
                break;
            case 2: 
                contPais.consultarTodos(); 
                break; 
            case 3: 
                System.out.println("Dato a Buscar:"); 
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
                contPais.ordenar(false);
                contPais.consultarTodos();
                break; 
            case 7: 
                System.out.println("ORDENAR DESCENDENTE");
                contPais.ordenar(true); // Corregido a true para descendente
                contPais.consultarTodos();
                break;
            default:
                throw new AssertionError();
        }
    }
    private void buscarunDato() {
        System.out.println("Digite el valor a Buscar: "); 
        this.objPais = new Pais(); 
        this.objPais.setIdPais(leerDatos.nextInt());
        Pais resultado = (Pais) contPais.consultarUno(this.objPais);
        if (resultado == null){ 
            System.out.println("Dato no encontrado :) "); 
        } else { 
            System.out.println(resultado.toString()); 
        } 
        
        
            
    }

    private void actualizarunDato() { 
        System.out.println("Digite el ID del país a actualizar:");
        this.objPais = new Pais();
        this.objPais.setIdPais(leerDatos.nextInt());
        leerDatos.nextLine();

        Pais encontrado = (Pais) contPais.consultarUno(this.objPais); 
        if (encontrado == null) { 
            System.out.println("Dato no encontrado :)"); 
        } else { 
            System.out.println("País seleccionado: " + encontrado.toString()); 
            System.out.println("1. Actualizar el nombre del país");
            System.out.println("2. Actualizar el código ISO del país");
            System.out.println("Digite una opción: ");
            
            int opcion = leerDatos.nextInt();
            leerDatos.nextLine(); // Limpieza de buffer
            
            switch (opcion) {
                case 1:
                    System.out.println("Digite el nuevo nombre del país: ");
                    encontrado.setNombre(leerDatos.nextLine());
                    break;
                case 2:
                    System.out.println("Digite el nuevo código ISO del país: ");
                    encontrado.setCodigoISO(leerDatos.nextLine());
                    break;
                default:
                    System.out.println("Esta opción NO existe");
                    break;
            }
            contPais.update(encontrado);
            System.out.println("\n--- Lista Actualizada ---");
            contPais.consultarTodos();
        } 
    } 

    private void borrarunDato() {
        System.out.println("Digite el ID del país a borrar:");
        this.objPais = new Pais();
        this.objPais.setIdPais(leerDatos.nextInt());
        leerDatos.nextLine();
        
        if (contPais.borrar(this.objPais)) {
            System.out.println("País eliminado exitosamente.");
        } else {
            System.out.println("Dato no encontrado, no se pudo eliminar.");
        }
        
        
        
        
        
    }
    

    
    
}
