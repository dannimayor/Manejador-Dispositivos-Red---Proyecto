package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Nikol Daniela
 */
public class DataCenter implements Comparable<DataCenter> {

    private int idDataCenter;
    private String nombre;
    private Ciudad ciudad; // Relación con Ciudad
    private GerenteIT gerenteAsignado; // Relación con GerenteIT
    private List<Rack> listaRacks; // Composición: Un DataCenter contiene múltiples Racks

    public DataCenter() {
        this.listaRacks = new ArrayList<>();
    }

    public DataCenter(int idDataCenter, String nombre, Ciudad ciudad, GerenteIT gerenteAsignado) {
        this.idDataCenter = idDataCenter;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.gerenteAsignado = gerenteAsignado;
        this.listaRacks = new ArrayList<>();
    }

    public int getIdDataCenter() {
        return idDataCenter;
    }

    public void setIdDataCenter(int idDataCenter) {
        this.idDataCenter = idDataCenter;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    public GerenteIT getGerenteAsignado() {
        return gerenteAsignado;
    }

    public void setGerenteAsignado(GerenteIT gerenteAsignado) {
        this.gerenteAsignado = gerenteAsignado;
    }

    public List<Rack> getListaRacks() {
        return listaRacks;
    }

    public void setListaRacks(List<Rack> listaRacks) {
        this.listaRacks = listaRacks;
    }

    public void agregarRack(Rack rack) {
        this.listaRacks.add(rack);
        rack.setDataCenter(this);
    }

    @Override
    public String toString() {
        return "DataCenter{" + "idDataCenter=" + idDataCenter + ", nombre=" + nombre + 
               ", ciudad=" + (ciudad != null ? ciudad.getNombre() : "Sin asignar") + 
               ", gerenteAsignado=" + (gerenteAsignado != null ? gerenteAsignado.getNombre() + " " + gerenteAsignado.getApellido() : "Sin asignar") + '}';
    }

    @Override
    public int compareTo(DataCenter o) {
        if (this.idDataCenter == o.idDataCenter) {
            return 0;
        } else if (this.idDataCenter < o.idDataCenter) {
            return -1;
        } else {
            return 1;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDataCenter);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final DataCenter other = (DataCenter) obj;
        return this.idDataCenter == other.idDataCenter;
    }
}
