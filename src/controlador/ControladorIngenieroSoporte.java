/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.IngenieroSoporte;

/**
 * Controlador para la gestión de Ingenieros de Soporte.
 *
 * @author Nikol Daniela
 */
public class ControladorIngenieroSoporte implements ICRUD {

    public static ArrayList<IngenieroSoporte> arregloIngenieros = new ArrayList<>();

    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        IngenieroSoporte ingeniero = (IngenieroSoporte) obj;
        if (!arregloIngenieros.contains(ingeniero)) {
            arregloIngenieros.add(ingeniero);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        IngenieroSoporte ingeniero = (IngenieroSoporte) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIngenieros, ingeniero);

        if (pos >= 0) {
            return arregloIngenieros.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (arregloIngenieros.isEmpty()) {
            System.out.println("No hay ingenieros de soporte registrados en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE INGENIEROS DE SOPORTE ===");
        for (IngenieroSoporte ingeniero : arregloIngenieros) {
            System.out.println(ingeniero.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        IngenieroSoporte ingeniero = (IngenieroSoporte) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIngenieros, ingeniero);

        if (pos >= 0) {
            arregloIngenieros.set(pos, ingeniero);
            return ingeniero;
        } else {
            return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        IngenieroSoporte ingeniero = (IngenieroSoporte) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIngenieros, ingeniero);

        if (pos >= 0) {
            arregloIngenieros.remove(pos);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void ordenar() {
        if (!arregloIngenieros.isEmpty()) {
            quickSort(0, arregloIngenieros.size() - 1, false);
        }
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arregloIngenieros.isEmpty()) {
            return false;
        }
        quickSort(0, arregloIngenieros.size() - 1, descendente);
        return true;
    }

    // --- ALGORITMO QUICKSORT (Estrictamente por ID) ---
    public void quickSort(int bajo, int alto, boolean descendente) {
        if (bajo < alto) {
            int pi = particion(bajo, alto, descendente);
            quickSort(bajo, pi - 1, descendente);
            quickSort(pi + 1, alto, descendente);
        }
    }

    private int particion(int bajo, int alto, boolean descendente) {
        IngenieroSoporte pivote = arregloIngenieros.get(alto);
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            int comparacion = arregloIngenieros.get(j).compareTo(pivote);
            boolean condicion = descendente ? (comparacion > 0) : (comparacion < 0);
            if (condicion) {
                i++;
                IngenieroSoporte temp = arregloIngenieros.get(i);
                arregloIngenieros.set(i, arregloIngenieros.get(j));
                arregloIngenieros.set(j, temp);
            }
        }
        IngenieroSoporte temp = arregloIngenieros.get(i + 1);
        arregloIngenieros.set(i + 1, arregloIngenieros.get(alto));
        arregloIngenieros.set(alto, temp);
        return i + 1;
    }

    // --- ALGORITMO MERGESORT (Ordenamiento alfabético por Nombres) ---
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

        ArrayList<IngenieroSoporte> izqLista = new ArrayList<>(n1);
        ArrayList<IngenieroSoporte> derLista = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) izqLista.add(arregloIngenieros.get(izquierda + i));
        for (int j = 0; j < n2; j++) derLista.add(arregloIngenieros.get(medio + 1 + j));

        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j < n2) {
            // Compara alfabéticamente por NOMBRE en lugar del ID
            String nombre1 = izqLista.get(i).getNombre() != null ? izqLista.get(i).getNombre() : "";
            String nombre2 = derLista.get(j).getNombre() != null ? derLista.get(j).getNombre() : "";
            int comparacion = nombre1.compareToIgnoreCase(nombre2);

            boolean tomarIzquierda = descendente ? (comparacion >= 0) : (comparacion <= 0);
            if (tomarIzquierda) {
                arregloIngenieros.set(k, izqLista.get(i));
                i++;
            } else {
                arregloIngenieros.set(k, derLista.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            arregloIngenieros.set(k, izqLista.get(i));
            i++; 
            k++;
        }

        while (j < n2) {
            arregloIngenieros.set(k, derLista.get(j));
            j++; 
            k++;
        }
    }
}