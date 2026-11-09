package modelo;

/**
 *
 * @author Nikol Daniela
 */
public class IngenieroSoporte extends Empleado {

    private String especialidad; // [Redes, Servidores, Storage]
    private double salario;
    private String turno;

    public IngenieroSoporte(int id, String nombre, String apellido, String telefono, String correoCorporativo, String especialidad, double salario, String turno) {
        super(id, nombre, apellido, telefono, correoCorporativo);
        this.especialidad = especialidad;
        this.salario = salario;
        this.turno = turno;
    }

    public IngenieroSoporte() {
        super();
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return "IngenieroSoporte{" + "id=" + getId() + ", Contrasena=" +super.contrasena +", nombre=" + getNombre() + ", apellido=" + getApellido() + ", telefono=" + getTelefono() + ", correoCorporativo=" + getCorreoCorporativo() + ", especialidad=" + especialidad + ", salario=" + salario + ", turno=" + turno + '}';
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