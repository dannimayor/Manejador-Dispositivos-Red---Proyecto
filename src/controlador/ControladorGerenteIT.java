package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.GerenteIT;

/**
 *
 * @author Nikol Daniela
 */
public class ControladorGerenteIT implements ICRUD {

    public static ArrayList<GerenteIT> arregloGerentes = new ArrayList<>(); //Debe ser private
    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        GerenteIT gerente = (GerenteIT) obj;
        if (!arregloGerentes.contains(gerente)) {
            arregloGerentes.add(gerente);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        GerenteIT gerente = (GerenteIT) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloGerentes, gerente);

        if (pos >= 0) {
            return arregloGerentes.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (arregloGerentes.isEmpty()) {
            System.out.println("No hay gerentes de IT registrados en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE GERENTES DE IT ===");
        for (GerenteIT gerente : arregloGerentes) {
            System.out.println(gerente.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        GerenteIT gerente = (GerenteIT) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloGerentes, gerente);

        if (pos >= 0) {
            arregloGerentes.set(pos, gerente);
            return gerente;
        } else {
            return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        GerenteIT gerente = (GerenteIT) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloGerentes, gerente);

        if (pos >= 0) {
            arregloGerentes.remove(pos);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void ordenar() {
        Collections.sort(arregloGerentes);
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arregloGerentes.isEmpty()) {
            return false;
        }

        int n = arregloGerentes.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = arregloGerentes.get(j).compareTo(arregloGerentes.get(j + 1));

                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);

                if (debeIntercambiar) {
                    GerenteIT temp = arregloGerentes.get(j);
                    arregloGerentes.set(j, arregloGerentes.get(j + 1));
                    arregloGerentes.set(j + 1, temp);
                }
            }
        }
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
        GerenteIT pivote = arregloGerentes.get(alto);
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            int comparacion = arregloGerentes.get(j).compareTo(pivote);
            boolean condicion = descendente ? (comparacion > 0) : (comparacion < 0);
            if (condicion) {
                i++;
                GerenteIT temp = arregloGerentes.get(i);
                arregloGerentes.set(i, arregloGerentes.get(j));
                arregloGerentes.set(j, temp);
            }
        }
        GerenteIT temp = arregloGerentes.get(i + 1);
        arregloGerentes.set(i + 1, arregloGerentes.get(alto));
        arregloGerentes.set(alto, temp);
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

        ArrayList<GerenteIT> izqLista = new ArrayList<>(n1);
        ArrayList<GerenteIT> derLista = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) izqLista.add(arregloGerentes.get(izquierda + i));
        for (int j = 0; j < n2; j++) derLista.add(arregloGerentes.get(medio + 1 + j));

        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j < n2) {
            int comparacion = izqLista.get(i).compareTo(derLista.get(j));
            boolean tomarIzquierda = descendente ? (comparacion >= 0) : (comparacion <= 0);
            if (tomarIzquierda) {
                arregloGerentes.set(k, izqLista.get(i));
                i++;
            } else {
                arregloGerentes.set(k, derLista.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            arregloGerentes.set(k, izqLista.get(i));
            i++; 
            k++;
        }

        while (j < n2) {
            arregloGerentes.set(k, derLista.get(j));
            j++; 
            k++;
        }
    }

    
}