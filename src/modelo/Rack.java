package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Nikol Daniela
 */
public class Rack implements Comparable<Rack> {

    private int idRack;
    private String codigoAlfanumerico;
    private int capacidadUnidades; // Capacidad en unidades (U)
    private DataCenter dataCenter; // Data Center al que pertenece
    private List<DispositivosRed> listaDispositivos; // Agregación: Dispositivos instalados

    public Rack() {
        this.listaDispositivos = new ArrayList<>();
    }

    public Rack(int idRack, String codigoAlfanumerico, int capacidadUnidades, DataCenter dataCenter) {
        this.idRack = idRack;
        this.codigoAlfanumerico = codigoAlfanumerico;
        this.capacidadUnidades = capacidadUnidades;
        this.dataCenter = dataCenter;
        this.listaDispositivos = new ArrayList<>();
    }

    public Rack(int idRack, String codigoAlfanumerico, int capacidadUnidades) {
        this(idRack, codigoAlfanumerico, capacidadUnidades, null);
    }

    public int getIdRack() {
        return idRack;
    }

    public void setIdRack(int idRack) {
        this.idRack = idRack;
    }

    public String getCodigoAlfanumerico() {
        return codigoAlfanumerico;
    }

    public void setCodigoAlfanumerico(String codigoAlfanumerico) {
        this.codigoAlfanumerico = codigoAlfanumerico;
    }

    public int getCapacidadUnidades() {
        return capacidadUnidades;
    }

    public void setCapacidadUnidades(int capacidadUnidades) {
        this.capacidadUnidades = capacidadUnidades;
    }

    public DataCenter getDataCenter() {
        return dataCenter;
    }

    public void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public List<DispositivosRed> getListaDispositivos() {
        return listaDispositivos;
    }

    public void setListaDispositivos(List<DispositivosRed> listaDispositivos) {
        this.listaDispositivos = listaDispositivos;
    }

    public void instalarDispositivo(DispositivosRed dispositivo) {
        this.listaDispositivos.add(dispositivo);
    }

    @Override
    public String toString() {
        return "Rack{" + "idRack=" + idRack + ", codigoAlfanumerico=" + codigoAlfanumerico + 
               ", capacidadUnidades=" + capacidadUnidades + "U, dataCenter=" + 
               (dataCenter != null ? dataCenter.getNombre() : "Sin asignar") + '}';
    }

    @Override
    public int compareTo(Rack o) {
        if (this.idRack == o.idRack) {
            return 0;
        } else if (this.idRack < o.idRack) {
            return -1;
        } else {
            return 1;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(idRack);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final Rack other = (Rack) obj;
        return this.idRack == other.idRack;
    }
}