/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.Ciudad;



/**
 *
 * @author Nikol Daniela
 */
public class ControladorCiudad implements ICRUD{
    //Hola Mundo x Fabi
    //HOLAAAAAAAAA X DANNENREDADA
    public ArrayList<Ciudad> listaCiudades = new ArrayList<>();
    
    
    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        Ciudad c = (Ciudad) obj; // Casting explícito
        if (!listaCiudades.contains(c)) {   
            listaCiudades.add(c);
            return true;
        }
        return false;
    
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        Ciudad objCiudad = (Ciudad) obj;
        ordenar();
        int pos = Collections.binarySearch (listaCiudades, objCiudad);
        
        if (pos >= 0) {
            return listaCiudades.get(pos);
        } else {
            return null;
        }
        
    }

    @Override
    public void consultarTodos() {
        if (listaCiudades.isEmpty()){
            System.out.println("No se puede consultar porque la lista de Ciudades está vacía");
        }
        System.out.println("\n=== LISTA DE CIUDADES ===");
        for (Ciudad c : listaCiudades) 
        {
            System.out.println(c.toString());
        }
        
            }

    @Override
    public Object update(Object obj) {
         if (obj == null) {
            return null;
        }
        Ciudad ciudad = (Ciudad) obj;
        ordenar();
        int pos = Collections.binarySearch(listaCiudades, ciudad);
        
        if (pos >= 0) {
           listaCiudades.set(pos, ciudad); 
           return ciudad;
        } else {
        return null;
          }
        
        
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        return listaCiudades.remove((Ciudad) obj);
    }

    @Override
    public void ordenar() {
        Collections.sort(listaCiudades);
        
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (listaCiudades.isEmpty()) {
            return false;
        }
        int n = listaCiudades.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = listaCiudades.get(j).compareTo(listaCiudades.get(j + 1));
                
                // Si descendente es true, intercambia cuando el elemento actual sea menor (< 0)
                // Si descendente es false, intercambia cuando el elemento actual sea mayor (> 0)
                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);
                
                if (debeIntercambiar) {
                    // Intercambio (swap) usando una variable auxiliar
                    Ciudad temp = listaCiudades.get(j);
                    listaCiudades.set(j, listaCiudades.get(j + 1));
                    listaCiudades.set(j + 1, temp);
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
        Ciudad pivote = listaCiudades.get(alto);
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            int comparacion = listaCiudades.get(j).compareTo(pivote);
            boolean condicion = descendente ? (comparacion > 0) : (comparacion < 0);
            if (condicion) {
                i++;
                Ciudad temp = listaCiudades.get(i);
                listaCiudades.set(i, listaCiudades.get(j));
                listaCiudades.set(j, temp);
            }
        }
        Ciudad temp = listaCiudades.get(i + 1);
        listaCiudades.set(i + 1, listaCiudades.get(alto));
        listaCiudades.set(alto, temp);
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

        ArrayList<Ciudad> izqLista = new ArrayList<>(n1);
        ArrayList<Ciudad> derLista = new ArrayList<>(n2);

        for (int i = 0; i < n1; i++) izqLista.add(listaCiudades.get(izquierda + i));
        for (int j = 0; j < n2; j++) derLista.add(listaCiudades.get(medio + 1 + j));

        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j < n2) {
            int comparacion = izqLista.get(i).compareTo(derLista.get(j));
            boolean tomarIzquierda = descendente ? (comparacion >= 0) : (comparacion <= 0);
            if (tomarIzquierda) {
                listaCiudades.set(k, izqLista.get(i));
                i++;
            } else {
                listaCiudades.set(k, derLista.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            listaCiudades.set(k, izqLista.get(i));
            i++; k++;
        }

        while (j < n2) {
            listaCiudades.set(k, derLista.get(j));
            j++; k++;
        }
    }
    
    
    
    
    
    
    
    
    
    
    
    
    public ArrayList<Ciudad> getListaCiudades() {
        return listaCiudades;
    
        
    }
    
}
