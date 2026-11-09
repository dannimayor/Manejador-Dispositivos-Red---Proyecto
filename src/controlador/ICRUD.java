/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package controlador;

/**
 *
 * @author Nikol Daniela
 */
public interface ICRUD {
    //TODOS SUS MÉTODOS SON ABSTRACTOS
    //¿? No tienen comportamiento
    
    public boolean insertar(Object obj); //C
    public Object consultarUno(Object obj);  //R
    public void consultarTodos();  //R
    public Object update (Object obj); //U
    public boolean borrar (Object obj); //D
    public void ordenar (); //D
    public boolean ordenar (boolean descendente); //D
    public void quickSort(int bajo, int alto, boolean descendente);
    public void mergeSort(int izquierda, int derecha, boolean descendente);
    
    
    
}
