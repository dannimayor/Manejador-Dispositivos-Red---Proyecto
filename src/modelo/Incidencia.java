package modelo;

import java.util.Objects;

/**
 * Clase que representa una incidencia de red o hardware reportada en el sistema.
 *
 * @author Nikol Daniela
 */
public class Incidencia implements Comparable<Incidencia> {
    private int id;
    private String codigoError;
    private String descripcionFalla;
    private String nivelSeveridad; 
    private String fecha;
    private String estado;         
    private int idDispositivoAfectado; 
    private int idIngenieroAtendio;   

    public Incidencia() {
    }

    public Incidencia(int id, String codigoError, String descripcionFalla, String nivelSeveridad, 
                      String fecha, String estado, int idDispositivoAfectado, int idIngenieroAtendio) {
        this.id = id;
        this.codigoError = codigoError;
        this.descripcionFalla = descripcionFalla;
        this.nivelSeveridad = nivelSeveridad;
        this.fecha = fecha;
        this.estado = estado;
        this.idDispositivoAfectado = idDispositivoAfectado;
        this.idIngenieroAtendio = idIngenieroAtendio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoError() {
        return codigoError;
    }

    public void setCodigoError(String codigoError) {
        this.codigoError = codigoError;
    }

    public String getDescripcionFalla() {
        return descripcionFalla;
    }

    public void setDescripcionFalla(String descripcionFalla) {
        this.descripcionFalla = descripcionFalla;
    }

    public String getNivelSeveridad() {
        return nivelSeveridad;
    }

    public void setNivelSeveridad(String nivelSeveridad) {
        this.nivelSeveridad = nivelSeveridad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdDispositivoAfectado() {
        return idDispositivoAfectado;
    }

    public void setIdDispositivoAfectado(int idDispositivoAfectado) {
        this.idDispositivoAfectado = idDispositivoAfectado;
    }

    public int getIdIngenieroAtendio() {
        return idIngenieroAtendio;
    }

    public void setIdIngenieroAtendio(int idIngenieroAtendio) {
        this.idIngenieroAtendio = idIngenieroAtendio;
    }

    @Override
    public String toString() {
        return "Incidencia{" + "id=" + id + ", codigoError=" + codigoError + 
               ", descripcionFalla=" + descripcionFalla + ", nivelSeveridad=" + nivelSeveridad + 
               ", fecha=" + fecha + ", estado=" + estado + 
               ", idDispositivoAfectado=" + idDispositivoAfectado + 
               ", idIngenieroAtendio=" + idIngenieroAtendio + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 89 * hash + this.id;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final Incidencia other = (Incidencia) obj;
        return this.id == other.id;
    }

    @Override
    public int compareTo(Incidencia o) {
        if (this.id == o.id) {
            return 0;
        } else if (this.id < o.id) {
            return -1;
        } else {
            return 1;
        }
    }
}