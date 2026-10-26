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
private ArrayList<Pais> listaPaises = new ArrayList<>();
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
            Collections.sort(listaPaises);
        
    }
    @Override
    public boolean ordenar(boolean descendente) {
        if (listaPaises.isEmpty()) {
            return false;
        }

        int n = listaPaises.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = listaPaises.get(j).compareTo(listaPaises.get(j + 1));
                
                // Si descendente es true, intercambia cuando el elemento actual sea menor (< 0)
                // Si descendente es false, intercambia cuando el elemento actual sea mayor (> 0)
                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);
                
                if (debeIntercambiar) {
                    // Intercambio (swap) usando una variable auxiliar
                    Pais temp = listaPaises.get(j);
                    listaPaises.set(j, listaPaises.get(j + 1));
                    listaPaises.set(j + 1, temp);
                }
            }
        }
        return true;
    }
    public ArrayList<Pais> getListaPaises() {
        return listaPaises;
    }
    

    
    
}
