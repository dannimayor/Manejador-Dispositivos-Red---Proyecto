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

    private static ArrayList<IngenieroSoporte> arregloIngenieros = new ArrayList<>(); //private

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
        Collections.sort(arregloIngenieros);
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arregloIngenieros.isEmpty()) {
            return false;
        }

        int n = arregloIngenieros.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = arregloIngenieros.get(j).compareTo(arregloIngenieros.get(j + 1));

                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);

                if (debeIntercambiar) {
                    IngenieroSoporte temp = arregloIngenieros.get(j);
                    arregloIngenieros.set(j, arregloIngenieros.get(j + 1));
                    arregloIngenieros.set(j + 1, temp);
                }
            }
        }
        return true;
    }
}
