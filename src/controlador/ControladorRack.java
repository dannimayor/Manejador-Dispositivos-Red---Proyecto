package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.Rack;

/**
 * Controlador para la gestión de Racks.
 *
 * @author Nikol Daniela
 */
public class ControladorRack implements ICRUD {

    public static ArrayList<Rack> arregloRacks = new ArrayList<>(); 

    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        Rack rack = (Rack) obj;
        if (!arregloRacks.contains(rack)) {
            arregloRacks.add(rack);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        Rack rack = (Rack) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloRacks, rack);

        if (pos >= 0) {
            return arregloRacks.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (arregloRacks.isEmpty()) {
            System.out.println("No hay racks registrados en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE RACKS ===");
        for (Rack rack : arregloRacks) {
            System.out.println(rack.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        Rack rack = (Rack) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloRacks, rack);

        if (pos >= 0) {
            arregloRacks.set(pos, rack);
            return rack;
        } else {
            return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        Rack rack = (Rack) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloRacks, rack);

        if (pos >= 0) {
            arregloRacks.remove(pos);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void ordenar() {
        if (!arregloRacks.isEmpty()) {
            quickSort(0, arregloRacks.size() - 1, false);
        }
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arregloRacks.isEmpty()) {
            return false;
        }
        quickSort(0, arregloRacks.size() - 1, descendente);
        return true;
    }

    // --- ALGORITMO QUICKSORT ---
    @Override
    public void quickSort(int bajo, int alto, boolean descendente) {
        if (bajo < alto) {
            int pi = particion(bajo, alto, descendente);
            quickSort(bajo, pi - 1, descendente);
            quickSort(pi + 1, alto, descendente);
        }
    }

    private int particion(int bajo, int alto, boolean descendente) {
        Rack pivote = arregloRacks.get(alto);
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            int comparacion = arregloRacks.get(j).compareTo(pivote);
            boolean condicion = descendente ? (comparacion > 0) : (comparacion < 0);
            if (condicion) {
                i++;
                Rack temp = arregloRacks.get(i);
                arregloRacks.set(i, arregloRacks.get(j));
                arregloRacks.set(j, temp);
            }
        }
        Rack temp = arregloRacks.get(i + 1);
        arregloRacks.set(i + 1, arregloRacks.get(alto));
        arregloRacks.set(alto, temp);
        return i + 1;
    }

    // --- ALGORITMO MERGESORT ---
    @Override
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

        ArrayList<Rack> izqLista = new ArrayList<>(n1);
        ArrayList<Rack> derLista = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) izqLista.add(arregloRacks.get(izquierda + i));
        for (int j = 0; j < n2; j++) derLista.add(arregloRacks.get(medio + 1 + j));

        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j < n2) {
            int comparacion = izqLista.get(i).compareTo(derLista.get(j));
            boolean tomarIzquierda = descendente ? (comparacion >= 0) : (comparacion <= 0);
            if (tomarIzquierda) {
                arregloRacks.set(k, izqLista.get(i));
                i++;
            } else {
                arregloRacks.set(k, derLista.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            arregloRacks.set(k, izqLista.get(i));
            i++; 
            k++;
        }

        while (j < n2) {
            arregloRacks.set(k, derLista.get(j));
            j++; 
            k++;
        }
    }
}