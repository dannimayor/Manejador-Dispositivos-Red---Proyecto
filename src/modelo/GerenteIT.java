package modelo;

/**
 *
 * @author Nikol Daniela
 */
public class GerenteIT extends Empleado {

    private String nivelAcceso;
    //private String contrasena;

    public GerenteIT(int id, String nombre, String apellido, String telefono, String correoCorporativo, String nivelAcceso, String contrasena) {
        super(id, nombre, apellido, telefono, correoCorporativo);
        this.nivelAcceso = nivelAcceso;
        super.contrasena = contrasena;
    }

    public GerenteIT() {
        super();
    }

    public String getNivelAcceso() {
        return nivelAcceso;
    }

    public void setNivelAcceso(String nivelAcceso) {
        this.nivelAcceso = nivelAcceso;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    @Override
    public String toString() {
        return "GerenteIT{" + "id=" + getId() + ", nombre=" + getNombre() + ", apellido=" + getApellido() + ", telefono=" + getTelefono() + ", correoCorporativo=" + getCorreoCorporativo() + ", nivelAcceso=" + nivelAcceso + ", contrasena=" + contrasena + '}';
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return super.equals(obj);
    }
}
        

    

