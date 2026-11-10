/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.Pais;

/**
 *
 * @author Nikol Daniela
 */
public class ControladorPais implements ICRUD {

    public ArrayList<Pais> listaPaises = new ArrayList<>();

    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        Pais p = (Pais) obj;
        if (!listaPaises.contains(p)) {
            listaPaises.add(p);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) { 
        if (obj == null) {
            return null;
        }
        Pais objPais = (Pais) obj;
        ordenar(); // Ordena antes de aplicar búsqueda binaria
        int pos = Collections.binarySearch(listaPaises, objPais);
        
        if (pos >= 0) {
            return listaPaises.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (listaPaises.isEmpty()) {
            System.out.println("No hay países registrados en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE PAÍSES ===");
        for (Pais p : listaPaises) {
            System.out.println(p.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        Pais pais = (Pais) obj;
        ordenar();
        int pos = Collections.binarySearch(listaPaises, pais);
        
        if (pos >= 0) {
           listaPaises.set(pos, pais); 
           return pais;
        } else {
           return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        return listaPaises.remove((Pais) obj);
    }

    @Override
    public void ordenar() {
        if (!listaPaises.isEmpty()) {
            quickSort(0, listaPaises.size() - 1, false);
        }
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (listaPaises.isEmpty()) {
            return false;
        }
        quickSort(0, listaPaises.size() - 1, descendente);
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
        Pais pivote = listaPaises.get(alto);
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            int comparacion = listaPaises.get(j).compareTo(pivote);
            boolean condicion = descendente ? (comparacion > 0) : (comparacion < 0);
            if (condicion) {
                i++;
                Pais temp = listaPaises.get(i);
                listaPaises.set(i, listaPaises.get(j));
                listaPaises.set(j, temp);
            }
        }
        Pais temp = listaPaises.get(i + 1);
        listaPaises.set(i + 1, listaPaises.get(alto));
        listaPaises.set(alto, temp);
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

        ArrayList<Pais> izqLista = new ArrayList<>(n1);
        ArrayList<Pais> derLista = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) izqLista.add(listaPaises.get(izquierda + i));
        for (int j = 0; j < n2; j++) derLista.add(listaPaises.get(medio + 1 + j));

        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j < n2) {
            // Compara alfabéticamente por NOMBRE en lugar del ID
            String nombre1 = izqLista.get(i).getNombre() != null ? izqLista.get(i).getNombre() : "";
            String nombre2 = derLista.get(j).getNombre() != null ? derLista.get(j).getNombre() : "";
            int comparacion = nombre1.compareToIgnoreCase(nombre2);

            boolean tomarIzquierda = descendente ? (comparacion >= 0) : (comparacion <= 0);
            if (tomarIzquierda) {
                listaPaises.set(k, izqLista.get(i));
                i++;
            } else {
                listaPaises.set(k, derLista.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            listaPaises.set(k, izqLista.get(i));
            i++; 
            k++;
        }

        while (j < n2) {
            listaPaises.set(k, derLista.get(j));
            j++; 
            k++;
        }
    }
}