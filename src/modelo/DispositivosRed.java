package modelo;

/**
 * Subclase concreta que extiende Dispositivo agregando conectividad IP y tipo.
 * @author Nikol Daniela
 */
public class DispositivosRed extends Dispositivo {

    protected String direccionIP; // IPv4 / IPv6
    protected String tipo; // SERVIDOR, ROUTER, SWITCH

    public DispositivosRed() {
        super();
    }

    public DispositivosRed(int id, String marca, String modelo, String numeroSerie, String direccionIP, int consumoElectrico, String estado, String tipo) {
        super(id, marca, modelo, numeroSerie, consumoElectrico, estado);
        this.direccionIP = direccionIP;
        this.tipo = tipo;
    }

    public String getDireccionIP() {
        return direccionIP;
    }

    public void setDireccionIP(String direccionIP) {
        this.direccionIP = direccionIP;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    @Override
    public String toString() {
        return "DispositivosRed{" + "id=" + getId() + ", marca=" + getMarca() + ", modelo=" + getModelo() + ", numeroSerie=" + getNumeroSerie() + ", direccionIP=" + direccionIP + ", consumoElectrico=" + getConsumoElectrico() + ", estado=" + getEstado() + ", tipo=" + tipo + '}';
    }
}