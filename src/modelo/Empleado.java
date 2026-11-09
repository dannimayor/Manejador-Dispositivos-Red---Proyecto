package modelo;

/**
 *
 * @author Nikol Daniela
 */
public abstract class Empleado implements Comparable<Empleado> {

    protected int id;
    protected String nombre;
    protected String apellido;
    protected String telefono;
    protected String correoCorporativo;
    public String contrasena;

    public Empleado(int id, String nombre, String apellido, String telefono, String correoCorporativo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correoCorporativo = correoCorporativo;
    }

    public Empleado() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreoCorporativo() {
        return correoCorporativo;
    }

    public void setCorreoCorporativo(String correoCorporativo) {
        this.correoCorporativo = correoCorporativo;
    }

    @Override
    public String toString() {
        return "Empleado{" + "id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono=" + telefono + ", correoCorporativo=" + correoCorporativo + '}';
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
        final Empleado other = (Empleado) obj;
        return this.id == other.id;
    }

    @Override
    public int compareTo(Empleado o) {
        // SI LOS OBJETOS SON IGUALES -> RETORNA 0
        // SI EL OBJETO ACTUAL ES MENOR QUE EL OTRO -> RETORNA UN NÚMERO NEGATIVO
        // SI EL OBJETO ACTUAL ES MAYOR QUE EL OTRO -> RETORNA UN NÚMERO POSITIVO
        if (this.id == o.id) {
            return 0;
        } else if (this.id < o.id) {
            return -1;
        } else {
            return 1;
        }
    }
}
