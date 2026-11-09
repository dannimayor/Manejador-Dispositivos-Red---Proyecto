package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.GerenteIT;

/**
 *
 * @author Nikol Daniela
 */
public class ControladorGerenteIT implements ICRUD {

    private static ArrayList<GerenteIT> arregloGerentes = new ArrayList<>(); //Debe ser private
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

    public ArrayList<GerenteIT> getArregloGerentes() {
        return arregloGerentes;
    }
    
}