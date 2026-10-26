package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.DataCenter;

/**
 *
 * @author Nikol Daniela
 */
public class ControladorDataCenter implements ICRUD {

    private ArrayList<DataCenter> listaDataCenters = new ArrayList<>();

    @Override
    public boolean insertar(Object obj) {
        if (obj == null) {
            return false;
        }
        DataCenter dc = (DataCenter) obj;
        if (!listaDataCenters.contains(dc)) {
            listaDataCenters.add(dc);
            return true;
        }
        return false;
    }

    @Override
    public Object consultarUno(Object obj) {
        if (obj == null) {
            return null;
        }
        DataCenter objDC = (DataCenter) obj;
        ordenar();
        int pos = Collections.binarySearch(listaDataCenters, objDC);

        if (pos >= 0) {
            return listaDataCenters.get(pos);
        } else {
            return null;
        }
    }

    @Override
    public void consultarTodos() {
        if (listaDataCenters.isEmpty()) {
            System.out.println("No hay Data Centers registrados en el sistema.");
            return;
        }
        System.out.println("\n=== LISTA DE DATA CENTERS ===");
        for (DataCenter dc : listaDataCenters) {
            System.out.println(dc.toString());
        }
    }

    @Override
    public Object update(Object obj) {
        if (obj == null) {
            return null;
        }
        DataCenter dc = (DataCenter) obj;
        ordenar();
        int pos = Collections.binarySearch(listaDataCenters, dc);

        if (pos >= 0) {
            listaDataCenters.set(pos, dc);
            return dc;
        } else {
            return null;
        }
    }

    @Override
    public boolean borrar(Object obj) {
        if (obj == null) {
            return false;
        }
        return listaDataCenters.remove((DataCenter) obj);
    }

    @Override
    public void ordenar() {
        Collections.sort(listaDataCenters);
    }

    @Override
    public boolean ordenar(boolean descendente) {
        if (listaDataCenters.isEmpty()) {
            return false;
        }

        int n = listaDataCenters.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int comparacion = listaDataCenters.get(j).compareTo(listaDataCenters.get(j + 1));

                boolean debeIntercambiar = descendente ? (comparacion < 0) : (comparacion > 0);

                if (debeIntercambiar) {
                    DataCenter temp = listaDataCenters.get(j);
                    listaDataCenters.set(j, listaDataCenters.get(j + 1));
                    listaDataCenters.set(j + 1, temp);
                }
            }
        }
        return true;
    }

    public ArrayList<DataCenter> getListaDataCenters() {
        return listaDataCenters;
    }
}