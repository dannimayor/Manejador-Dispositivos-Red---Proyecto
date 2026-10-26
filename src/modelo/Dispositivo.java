package modelo;

/**
 * Superclase abstracta base para todo hardware o equipo del sistema.
 * @author Nikol Daniela
 */
public abstract class Dispositivo implements Comparable<Dispositivo> {

    protected int id;
    protected String marca;
    protected String modelo;
    protected String numeroSerie;
    protected int consumoElectrico; // En Watts (W)
    protected String estado; // Activo/Inactivo

    public Dispositivo(int id, String marca, String modelo, String numeroSerie, int consumoElectrico, String estado) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.numeroSerie = numeroSerie;
        this.consumoElectrico = consumoElectrico;
        this.estado = estado;
    }

    public Dispositivo() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public int getConsumoElectrico() {
        return consumoElectrico;
    }

    public void setConsumoElectrico(int consumoElectrico) {
        this.consumoElectrico = consumoElectrico;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Dispositivo{" + "id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", numeroSerie=" + numeroSerie + ", consumoElectrico=" + consumoElectrico + ", estado=" + estado + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + this.id;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final Dispositivo other = (Dispositivo) obj;
        return this.id == other.id;
    }

    @Override
    public int compareTo(Dispositivo o) {
        if (this.id == o.id) {
            return 0;
        } else if (this.id < o.id) {
            return -1;
        } else {
            return 1;
        }
    }
}