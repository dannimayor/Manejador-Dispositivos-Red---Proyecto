package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.Incidencia;

/**
 * Controlador para la gestión de Incidencias.
 *
 * @author Nikol Daniela
 */
public class ControladorIncidencia implements ICRUD {

    private static ArrayList<Incidencia> arregloIncidencias = new ArrayList<>();

    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        Incidencia incidencia = (Incidencia) obj;
        if (!arregloIncidencias.contains(incidencia)) {
            arregloIncidencias.add(incidencia);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        Incidencia incidencia = (Incidencia) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIncidencias, incidencia);

        if (pos >= 0) {
            return arregloIncidencias.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (arregloIncidencias.isEmpty()) {
            System.out.println("No hay incidencias registradas en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE INCIDENCIAS ===");
        for (Incidencia incidencia : arregloIncidencias) {
            System.out.println(incidencia.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        Incidencia incidencia = (Incidencia) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIncidencias, incidencia);

        if (pos >= 0) {
            arregloIncidencias.set(pos, incidencia);
            return incidencia;
        } else {
            return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        Incidencia incidencia = (Incidencia) obj;
        ordenar();
        int pos = Collections.binarySearch(arregloIncidencias, incidencia);

        if (pos >= 0) {
            arregloIncidencias.remove(pos);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void ordenar() {
        Collections.sort(arregloIncidencias);
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (arregloIncidencias.isEmpty()) {
            return false;
        }

        int n = arregloIncidencias.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = arregloIncidencias.get(j).compareTo(arregloIncidencias.get(j + 1));

                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);

                if (debeIntercambiar) {
                    Incidencia temp = arregloIncidencias.get(j);
                    arregloIncidencias.set(j, arregloIncidencias.get(j + 1));
                    arregloIncidencias.set(j + 1, temp);
                }
            }
        }
        return true;
    }
    public ArrayList<Incidencia> getArregloIncidencias() {
        return arregloIncidencias;
    }
}