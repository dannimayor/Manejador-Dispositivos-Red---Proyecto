/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.Ciudad;
import modelo.Pais;



/**
 *
 * @author Nikol Daniela
 */
public class ControladorCiudad implements ICRUD{
    //Hola Mundo x Fabi
    //HOLAAAAAAAAA X DANNENREDADA
    private ArrayList<Ciudad> listaCiudades = new ArrayList<>();
    
    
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
    public ArrayList<Ciudad> getListaCiudades() {
        return listaCiudades;
    
        
    }
    
}
