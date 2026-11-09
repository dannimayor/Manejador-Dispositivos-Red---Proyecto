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

    private static ArrayList<Rack> arregloRacks = new ArrayList<>(); 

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
        Collections.sort(arregloRacks);
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arregloRacks.isEmpty()) {
            return false;
        }

        int n = arregloRacks.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = arregloRacks.get(j).compareTo(arregloRacks.get(j + 1));

                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);

                if (debeIntercambiar) {
                    Rack temp = arregloRacks.get(j);
                    arregloRacks.set(j, arregloRacks.get(j + 1));
                    arregloRacks.set(j + 1, temp);
                }
            }
        }
        return true;
    }
    
    public ArrayList<Rack> getArregloRacks(){
        return arregloRacks;
    }
}