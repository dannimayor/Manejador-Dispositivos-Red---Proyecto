package vista; 

import java.util.Scanner; 

/** 
 * @author Nikol Daniela 
 */ 
public class Principal {    
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n=============================================");
            System.out.println("   SISTEMA DE GESTIÓN DE CENTROS DE DATOS   ");
            System.out.println("=============================================");
            System.out.println("1. Manejar Países");
            System.out.println("2. Manejar Ciudades");
            System.out.println("3. Manejar Data Centers");
            System.out.println("4. Manejar Racks");
            System.out.println("5. Manejar Dispositivos de Red");
            System.out.println("6. Manejar Gerentes de IT");
            System.out.println("7. Manejar Ingenieros de Soporte");
            System.out.println("8. Manejar Incidencias / Tickets");
            System.out.println("9. Salir del Programa");
            System.out.print("Digite una opción: ");
            
            int opcion = leerDatos.nextInt();
            
            switch (opcion) {
                case 1:
                    VistaPais objVP = new VistaPais();
                    objVP.menuVista();
                    break;
                case 2:
                    VistaCiudad objVC = new VistaCiudad();
                    objVC.menuVista();
                    break;
                case 3:
                    VistaDataCenter objVDC = new VistaDataCenter();
                    objVDC.menuVista();
                    break;
                case 4:
                    VistaRack objVR = new VistaRack();
                    objVR.menuVista();
                    break;
                case 5:
                    VistaDispositivosRed objVDR = new VistaDispositivosRed();
                    objVDR.menuVista();
                    break;
                case 6:
                    VistaGerenteIT objVGIT = new VistaGerenteIT();
                    objVGIT.menuVista();
                    break;
                case 7:
                    VistaIngenieroSoporte objVIS = new VistaIngenieroSoporte();
                    objVIS.menuVista();
                    break;
                case 8:
                    VistaIncidencia objVI = new VistaIncidencia();
                    objVI.menuVista();
                    break;
                case 9:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
                    break;
            }
        }
        leerDatos.close();
    }   
}
        
    



        /* 
        // Código de prueba e instancias (puedes descomentarlo cuando lo necesites):
        
        // Instancia de la clase son los objetos
        // 1. Instanciar los tres controladores
        ControladorPais controlPais = new ControladorPais();
        ControladorCiudad controlCiudad = new ControladorCiudad();
        ControladorDispRed controlDisp = new ControladorDispRed();

        // 2. Crear las entidades jerárquicamente
        Pais pais1 = new Pais(57, "Colombia");
        controlPais.insertar(pais1);

        Ciudad ciudad1 = new Ciudad(170001, "Manizales", pais1);
        controlCiudad.insertar(ciudad1);

        DispositivosRed disp1 = new DispositivosRed(1, "CISCO", "C9300", 9988.0, "192.168.1.1", 120, "Activo", "Switch");
        controlDisp.insertar(disp1);

        // 3. Consultar los datos en consola
        controlPais.consultarTodos();
        controlCiudad.consultarTodos();
        controlDisp.consultarTodos();
        */

