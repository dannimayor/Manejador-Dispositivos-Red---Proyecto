package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.DispositivosRed;

/**
 *
 * @author Nikol Daniela
 */
public class ControladorDispRed implements ICRUD {

    public static ArrayList<DispositivosRed> arreglodisp = new ArrayList<>();

    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        DispositivosRed objDis = (DispositivosRed) obj;
        if (!arreglodisp.contains(objDis)) {
            arreglodisp.add(objDis);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        DispositivosRed objDis = (DispositivosRed) obj;
        ordenar();
        int pos = Collections.binarySearch(arreglodisp, objDis);

        if (pos >= 0) {
            return arreglodisp.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (arreglodisp.isEmpty()) {
            System.out.println("No hay dispositivos de red registrados en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE DISPOSITIVOS DE RED ===");
        for (DispositivosRed objDis : arreglodisp) {
            System.out.println(objDis.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        // Se realiza directamente el cast sin hacer new DispositivosRed()
        DispositivosRed dis = (DispositivosRed) obj;
        ordenar();
        int pos = Collections.binarySearch(arreglodisp, dis);
        if (pos >= 0) {
            arreglodisp.set(pos, dis);
            return dis;
        } else {
            return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        DispositivosRed dis = (DispositivosRed) obj;
        ordenar();
        int pos = Collections.binarySearch(arreglodisp, dis);

        if (pos >= 0) {
            arreglodisp.remove(pos);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void ordenar() {
        Collections.sort(arreglodisp);
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arreglodisp.isEmpty()) {
            return false;
        }

        int n = arreglodisp.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = arreglodisp.get(j).compareTo(arreglodisp.get(j + 1));

                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);

                if (debeIntercambiar) {
                    DispositivosRed temp = arreglodisp.get(j);
                    arreglodisp.set(j, arreglodisp.get(j + 1));
                    arreglodisp.set(j + 1, temp);
                }
            }
        }
        return true;
    }
}



///// POR SI DISPOSITIVOS RED TIENE QUE SER ABSTRACTA
//
//package controlador;
//
//import java.util.ArrayList;
//import java.util.Collections;
//import modelo.DispositivosRed;
//
///**
// *
// * @author Nikol Daniela
// */
//public class ControladorDispRed implements ICRUD {
//
//    public static ArrayList<DispositivosRed> arreglodisp = new ArrayList<>();
//
//    @Override
//    public boolean insertar(Object obj) {
//        if (obj == null) {
//            return false;
//        }
//        DispositivosRed objDis = (DispositivosRed) obj;
//        if (!arreglodisp.contains(objDis)) {
//            arreglodisp.add(objDis);
//            return true;
//        }
//        return false;
//    }
//
//    @Override
//    public Object consultarUno(Object obj) {
//        if (obj == null) {
//            return null;
//        }
//        DispositivosRed objDis = (DispositivosRed) obj;
//        ordenar();
//        int pos = Collections.binarySearch(arreglodisp, objDis);
//
//        if (pos >= 0) {
//            return arreglodisp.get(pos);
//        } else {
//            return null;
//        }
//    }
//
//    @Override
//    public void consultarTodos() {
//        if (arreglodisp.isEmpty()) {
//            System.out.println("No hay dispositivos de red registrados en el sistema.");
//            return;
//        }
//        System.out.println("\n=== LISTA DE DISPOSITIVOS DE RED ===");
//        for (DispositivosRed objDis : arreglodisp) {
//            System.out.println(objDis.toString());
//        }
//    }
//
//    @Override
//    public Object update(Object obj) {
//        if (obj == null) {
//            return null;
//        }
//        // Se realiza directamente el cast sin hacer new DispositivosRed()
//        DispositivosRed dis = (DispositivosRed) obj;
//        ordenar();
//        int pos = Collections.binarySearch(arreglodisp, dis);
//        if (pos >= 0) {
//            arreglodisp.set(pos, dis);
//            return dis;
//        } else {
//            return null;
//        }
//    }
//
//    @Override
//    public boolean borrar(Object obj) {
//        if (obj == null) {
//            return false;
//        }
//        DispositivosRed dis = (DispositivosRed) obj;
//        ordenar();
//        int pos = Collections.binarySearch(arreglodisp, dis);
//
//        if (pos >= 0) {
//            arreglodisp.remove(pos);
//            return true;
//        } else {
//            return false;
//        }
//    }
//
//    @Override
//    public void ordenar() {
//        Collections.sort(arreglodisp);
//    }
//
//    @Override
//    public boolean ordenar(boolean descendente) {
//        if (arreglodisp.isEmpty()) {
//            return false;
//        }
//
//        int n = arreglodisp.size();
//        for (int i = 0; i < n - 1; i++) {
//            for (int j = 0; j < n - 1 - i; j++) {
//                int comparacion = arreglodisp.get(j).compareTo(arreglodisp.get(j + 1));
//
//                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);
//
//                if (debeIntercambiar) {
//                    DispositivosRed temp = arreglodisp.get(j);
//                    arreglodisp.set(j, arreglodisp.get(j + 1));
//                    arreglodisp.set(j + 1, temp);
//                }
//            }
//        }
//        return true;
//    }
//}
