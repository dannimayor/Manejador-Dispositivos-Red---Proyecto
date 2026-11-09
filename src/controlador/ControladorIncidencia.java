package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.Incidencia;

/**
 * Controlador para la gestión de Incidencias.
 *
 * @author Nikol Daniela
 */
public class ControladorIncidencia implements ICRUD {

    public static ArrayList<Incidencia> arregloIncidencias = new ArrayList<>();

    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        Incidencia incidencia = (Incidencia) obj;
        if (!arregloIncidencias.contains(incidencia)) {
            arregloIncidencias.add(incidencia);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        Incidencia incidencia = (Incidencia) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIncidencias, incidencia);

        if (pos >= 0) {
            return arregloIncidencias.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (arregloIncidencias.isEmpty()) {
            System.out.println("No hay incidencias registradas en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE INCIDENCIAS ===");
        for (Incidencia incidencia : arregloIncidencias) {
            System.out.println(incidencia.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        Incidencia incidencia = (Incidencia) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIncidencias, incidencia);

        if (pos >= 0) {
            arregloIncidencias.set(pos, incidencia);
            return incidencia;
        } else {
            return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        Incidencia incidencia = (Incidencia) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIncidencias, incidencia);

        if (pos >= 0) {
            arregloIncidencias.remove(pos);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void ordenar() {
        if (!arregloIncidencias.isEmpty()) {
            quickSort(0, arregloIncidencias.size() - 1, false);
        }
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arregloIncidencias.isEmpty()) {
            return false;
        }
        quickSort(0, arregloIncidencias.size() - 1, descendente);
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
        Incidencia pivote = arregloIncidencias.get(alto);
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            int comparacion = arregloIncidencias.get(j).compareTo(pivote);
            boolean condicion = descendente ? (comparacion > 0) : (comparacion < 0);
            if (condicion) {
                i++;
                Incidencia temp = arregloIncidencias.get(i);
                arregloIncidencias.set(i, arregloIncidencias.get(j));
                arregloIncidencias.set(j, temp);
            }
        }
        Incidencia temp = arregloIncidencias.get(i + 1);
        arregloIncidencias.set(i + 1, arregloIncidencias.get(alto));
        arregloIncidencias.set(alto, temp);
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

        ArrayList<Incidencia> izqLista = new ArrayList<>(n1);
        ArrayList<Incidencia> derLista = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) izqLista.add(arregloIncidencias.get(izquierda + i));
        for (int j = 0; j < n2; j++) derLista.add(arregloIncidencias.get(medio + 1 + j));

        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j < n2) {
            int comparacion = izqLista.get(i).compareTo(derLista.get(j));
            boolean tomarIzquierda = descendente ? (comparacion >= 0) : (comparacion <= 0);
            if (tomarIzquierda) {
                arregloIncidencias.set(k, izqLista.get(i));
                i++;
            } else {
                arregloIncidencias.set(k, derLista.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            arregloIncidencias.set(k, izqLista.get(i));
            i++; 
            k++;
        }

        while (j < n2) {
            arregloIncidencias.set(k, derLista.get(j));
            j++; 
            k++;
        }
    }

    
}