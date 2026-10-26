/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Nikol Daniela
 */
public class Ciudad implements Comparable<Ciudad> {
    private int idCiudad; // ATRIBUTOS 
    private String nombre;
    private Pais p; 

    public Ciudad() {
    }

    public Ciudad(int idCiudad, String nombre, Pais p) {
        this.idCiudad = idCiudad;
        this.nombre = nombre;
        this.p = p;
    }

    public int getIdCiudad() {
        return idCiudad;
    }

    public void setIdCiudad(int idCiudad) {
        this.idCiudad = idCiudad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Pais getP() {
        return p;
    }

    public void setP(Pais p) {
        this.p = p;
    }

    @Override
    public String toString() {
        return "Ciudad{" + "idCiudad=" + idCiudad + ", nombre=" + nombre + ", p=" + p + '}';
    }


    @Override
    public int compareTo(Ciudad o) {
        if (o == null) return 1;
        // Permite usar Collections.binarySearch y Bubble Sort por idCiudad
        return Integer.compare(this.idCiudad, o.idCiudad);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + this.idCiudad; // Basado en idCiudad igual que el equals
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Ciudad other = (Ciudad) obj;
        return this.idCiudad == other.idCiudad;
    }
    

  
    
    
    
}
