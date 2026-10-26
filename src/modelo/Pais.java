package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Nikol Daniela
 */
public class Pais implements Comparable<Pais> {
    private int idPais;
    private String nombre;
    private String codigoISO;
    private String decrip;
    private List<Ciudad> listaCiudades; // Relación: Un País contiene muchas Ciudades

    public Pais() {
        this.listaCiudades = new ArrayList<>();
    }

    public Pais(int idPais, String nombre, String codigoISO, String decrip) {
        this.idPais = idPais;
        this.nombre = nombre;
        this.codigoISO = codigoISO;
        this.decrip = decrip;
        this.listaCiudades = new ArrayList<>();
    }

    public Pais(int idPais, String nombre, String codigoISO) {
        this(idPais, nombre, codigoISO, "");
    }

    public int getIdPais() { return idPais; }
    public void setIdPais(int idPais) { this.idPais = idPais; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigoISO() { return codigoISO; }
    public void setCodigoISO(String codigoISO) { this.codigoISO = codigoISO; }

    public String getDecrip() { return decrip; }
    public void setDecrip(String decrip) { this.decrip = decrip; }

    public List<Ciudad> getListaCiudades() { return listaCiudades; }
    public void setListaCiudades(List<Ciudad> listaCiudades) { this.listaCiudades = listaCiudades; }

    public void agregarCiudad(Ciudad c) {
        this.listaCiudades.add(c);
        c.setP(this);
    }

    @Override
    public String toString() {
        return "Pais{" + "idPais=" + idPais + ", nombre=" + nombre + ", codigoISO=" + codigoISO + '}';
    }

    @Override
    public int compareTo(Pais otroPais) {
        if (otroPais == null) return 1;
        // Se compara por idPais para coincidir con las búsquedas por ID en el controlador/vista
        return Integer.compare(this.idPais, otroPais.idPais);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPais);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final Pais other = (Pais) obj;
        return this.idPais == other.idPais;
    }
}