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
        if (!arreglodisp.isEmpty()) {
            quickSort(0, arreglodisp.size() - 1, false);
        }
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arreglodisp.isEmpty()) {
            return false;
        }
        quickSort(0, arreglodisp.size() - 1, descendente);
        return true;
    }

    // --- ALGORITMO QUICKSORT ---
    public void quickSort(int bajo, int alto, boolean descendente) {
        if (bajo < alto) {
            int pi = particion(bajo, alto, descendente);
            quickSort(bajo, pi - 1, descendente);
            quickSort(pi + 1, alto, descendente);
        }
    }

    private int particion(int bajo, int alto, boolean descendente) {
        DispositivosRed pivote = arreglodisp.get(alto);
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            int comparacion = arreglodisp.get(j).compareTo(pivote);
            boolean condicion = descendente ? (comparacion > 0) : (comparacion < 0);
            if (condicion) {
                i++;
                DispositivosRed temp = arreglodisp.get(i);
                arreglodisp.set(i, arreglodisp.get(j));
                arreglodisp.set(j, temp);
            }
        }
        DispositivosRed temp = arreglodisp.get(i + 1);
        arreglodisp.set(i + 1, arreglodisp.get(alto));
        arreglodisp.set(alto, temp);
        return i + 1;
    }

    // --- ALGORITMO MERGESORT ---
    public void mergeSort(int izquierda, int derecha, boolean descendente) {
        if (izquierda < derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            mergeSort(izquierda, medio, descendente);
            mergeSort(medio + 1, derecha, descendente);
            merge(izquierda, medio, derecha, descendente);
        }
    }

    private void merge(int izquierda, int medio, int derecha, boolean descendente) {
        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;

        ArrayList<DispositivosRed> izqLista = new ArrayList<>(n1);
        ArrayList<DispositivosRed> derLista = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) izqLista.add(arreglodisp.get(izquierda + i));
        for (int j = 0; j < n2; j++) derLista.add(arreglodisp.get(medio + 1 + j));

        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j < n2) {
            int comparacion = izqLista.get(i).compareTo(derLista.get(j));
            boolean tomarIzquierda = descendente ? (comparacion >= 0) : (comparacion <= 0);
            if (tomarIzquierda) {
                arreglodisp.set(k, izqLista.get(i));
                i++;
            } else {
                arreglodisp.set(k, derLista.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            arreglodisp.set(k, izqLista.get(i));
            i++; 
            k++;
        }

        while (j < n2) {
            arreglodisp.set(k, derLista.get(j));
            j++; 
            k++;
        }
    }
}