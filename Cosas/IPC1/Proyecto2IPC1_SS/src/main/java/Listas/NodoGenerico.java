/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Listas;

import java.io.Serializable;

/**
 *
 * @author millin-115
 */
public class NodoGenerico <T> implements Serializable {
    
    private final T contenido;
    private NodoGenerico<T> anterior;
    private NodoGenerico<T> siguiente;
    
    public NodoGenerico (T contenido) {
        this.contenido = contenido;
    }
    
    public T getContenido() {
        return contenido;
    }
    
    public NodoGenerico<T> getAnterior() {
        return anterior;
    }
    
    public void setAnterior (NodoGenerico<T> anterior) {
        this.anterior = anterior;
    }
    
    public NodoGenerico<T> getSiguiente() {
        return siguiente;
    }
    
    public void setSiguiente (NodoGenerico<T> siguiente) {
        this.siguiente = siguiente;
    }
    
}
