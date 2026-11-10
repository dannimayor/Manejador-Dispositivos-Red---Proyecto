/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.DataCenter;

/**
 *
 * @author Nikol Daniela
 */
public class ControladorDataCenter implements ICRUD {

    public ArrayList<DataCenter> listaDataCenters = new ArrayList<>();

    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        DataCenter dc = (DataCenter) obj;
        if (!listaDataCenters.contains(dc)) {
            listaDataCenters.add(dc);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        DataCenter objDC = (DataCenter) obj;
        ordenar();
        int pos = Collections.binarySearch(listaDataCenters, objDC);

        if (pos >= 0) {
            return listaDataCenters.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (listaDataCenters.isEmpty()) {
            System.out.println("No hay Data Centers registrados en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE DATA CENTERS ===");
        for (DataCenter dc : listaDataCenters) {
            System.out.println(dc.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        DataCenter dc = (DataCenter) obj;
        ordenar();
        int pos = Collections.binarySearch(listaDataCenters, dc);

        if (pos >= 0) {
            listaDataCenters.set(pos, dc);
            return dc;
        } else {
            return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        return listaDataCenters.remove((DataCenter) obj);
    }

    @Override
    public void ordenar() {
        Collections.sort(listaDataCenters);
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (listaDataCenters.isEmpty()) {
            return false;
        }

        int n = listaDataCenters.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = listaDataCenters.get(j).compareTo(listaDataCenters.get(j + 1));
                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);

                if (debeIntercambiar) {
                    DataCenter temp = listaDataCenters.get(j);
                    listaDataCenters.set(j, listaDataCenters.get(j + 1));
                    listaDataCenters.set(j + 1, temp);
                }
            }
        }
        return true;
    }

    // --- ALGORITMO QUICKSORT (Estrictamente por ID) ---
    @Override
    public void quickSort(int bajo, int alto, boolean descendente) {
        if (bajo < alto) {
            int pi = particion(bajo, alto, descendente);
            quickSort(bajo, pi - 1, descendente);
            quickSort(pi + 1, alto, descendente);
        }
    }

    private int particion(int bajo, int alto, boolean descendente) {
        DataCenter pivote = listaDataCenters.get(alto);
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            int comparacion = listaDataCenters.get(j).compareTo(pivote);
            boolean condicion = descendente ? (comparacion > 0) : (comparacion < 0);
            if (condicion) {
                i++;
                DataCenter temp = listaDataCenters.get(i);
                listaDataCenters.set(i, listaDataCenters.get(j));
                listaDataCenters.set(j, temp);
            }
        }
        DataCenter temp = listaDataCenters.get(i + 1);
        listaDataCenters.set(i + 1, listaDataCenters.get(alto));
        listaDataCenters.set(alto, temp);
        return i + 1;
    }

    // --- ALGORITMO MERGESORT (Ordenamiento alfabético por Nombres) ---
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

        ArrayList<DataCenter> izqLista = new ArrayList<>(n1);
        ArrayList<DataCenter> derLista = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) izqLista.add(listaDataCenters.get(izquierda + i));
        for (int j = 0; j < n2; j++) derLista.add(listaDataCenters.get(medio + 1 + j));

        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j < n2) {
            // Compara alfabéticamente por NOMBRE en lugar del ID
            String nombre1 = izqLista.get(i).getNombre() != null ? izqLista.get(i).getNombre() : "";
            String nombre2 = derLista.get(j).getNombre() != null ? derLista.get(j).getNombre() : "";
            int comparacion = nombre1.compareToIgnoreCase(nombre2);

            boolean tomarIzquierda = descendente ? (comparacion >= 0) : (comparacion <= 0);
            if (tomarIzquierda) {
                listaDataCenters.set(k, izqLista.get(i));
                i++;
            } else {
                listaDataCenters.set(k, derLista.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            listaDataCenters.set(k, izqLista.get(i));
            i++; 
            k++;
        }

        while (j < n2) {
            listaDataCenters.set(k, derLista.get(j));
            j++; 
            k++;
        }
    }

}