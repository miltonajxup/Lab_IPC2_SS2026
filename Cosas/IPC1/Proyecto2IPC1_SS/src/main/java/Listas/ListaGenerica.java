/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Listas;

import Exceptions.ListaException;
import java.io.Serializable;

/**
 *
 * @author millin-115
 */
public class ListaGenerica<T> implements Serializable {
    
    private int tamaño;
    private NodoGenerico<T> inicio;
    private NodoGenerico<T> fin;
    
    public int getTamaño() {
        return tamaño;
    }
    
    public void agregarElemento(T nuevoElemento) {
        NodoGenerico<T> nodo = new NodoGenerico<>(nuevoElemento);
        if (inicio == null) {
            inicio = nodo;
        } else {
            nodo.setAnterior(fin);
            fin.setSiguiente(nodo);
        }
        fin = nodo;
        tamaño++;
    }
    
    public void agregarEnIndice(T nuevoElemento, int indice) throws ListaException {
        if (indice < 0 || indice > tamaño) {
            throw new ListaException("El indice debe de estar entre 0 y "+tamaño);
        }
        NodoGenerico<T> nuevo = new NodoGenerico<>(nuevoElemento);
        if (indice == 0) {
            if (inicio == null) {
                inicio = nuevo;
                fin = nuevo;
            } else {
                inicio.setAnterior(nuevo);
                nuevo.setSiguiente(inicio);
                inicio = nuevo;
            }
        } else if (indice == tamaño) {
            if (inicio == null) {
                inicio = nuevo;
            } else {
                nuevo.setAnterior(fin);
                fin.setSiguiente(nuevo);
            } 
            fin = nuevo;
        } else {
            NodoGenerico<T> nodoAMover = buscarNodo(indice);
            NodoGenerico<T> nodoAnterior = nodoAMover.getAnterior();
            
            nodoAnterior.setSiguiente(nuevo);
            nuevo.setAnterior(nodoAnterior);
            nodoAMover.setAnterior(nuevo);
            nuevo.setSiguiente(nodoAMover);
        }
        tamaño++;
    }
    
    public T getContenido(int indice) throws ListaException {
        T contenido = obtenerNodo(indice).getContenido();
        return contenido;
    }
    
    public NodoGenerico<T> obtenerNodo(int indice) throws ListaException {
        
        validacionDeIndice(indice);
        
        NodoGenerico<T> nodoABuscar = buscarNodo(indice);
        return nodoABuscar;
    }
    
    public void eliminarPorContenido (T contenido) throws ListaException {
        int indice = buscarPorContenido(contenido);
        eliminarNodo(indice);
    }
    
    public void eliminarNodo (int indice) throws ListaException {
        
        validacionDeIndice(indice);
        
        if (indice == 0) {
            inicio = inicio.getSiguiente();
            if (inicio == null) {
                fin = null;
            } else {
                inicio.setAnterior(null);
            }
        } else if (indice == tamaño-1) {
            fin = fin.getAnterior();
            if (fin != null) {
                fin.setSiguiente(null);
            }
        } else {
            NodoGenerico<T> nodoAEliminar = buscarNodo(indice);
            NodoGenerico<T> nodoAnterior = nodoAEliminar.getAnterior();
            NodoGenerico<T> nodoSiguiente = nodoAEliminar.getSiguiente();
            
            nodoAnterior.setSiguiente(nodoSiguiente);
            nodoSiguiente.setAnterior(nodoAnterior);
        }
        tamaño--;
    }
    
    private NodoGenerico<T> buscarNodo (int indice) throws ListaException {
        if (inicio != null) {
            NodoGenerico<T> nodoABuscar;
            if (indice < tamaño/2) {
                nodoABuscar = inicio;
                for (int i = 0; i < indice; i++) {
                    nodoABuscar = nodoABuscar.getSiguiente();
                }
            } else {
                nodoABuscar = fin;
                for (int i = tamaño-1; i > indice; i--) {
                    nodoABuscar = nodoABuscar.getAnterior();
                }
            }
            return nodoABuscar;
        } else {
            throw new ListaException("La lista esta vacia");
        }
    }
    
    public int buscarPorContenido (T contenido) throws ListaException {
        if (inicio != null) {
            NodoGenerico<T> nodoActual = inicio;
            for (int i = 0; i < tamaño; i++) {
                if (nodoActual.getContenido().equals(contenido)) {
                    return i;
                }
                nodoActual = nodoActual.getSiguiente();
            }
        } else {
            throw new ListaException("La lista esta vacia");
        }
        throw new ListaException("El contenido no esta guardado en la lista");
    }
    
    private void validacionDeIndice(int indice) throws ListaException {
        if (indice < 0 || indice >= tamaño) {
            throw new ListaException("El indice es invalido, solo existen "+tamaño+" elementos");
        }
    }
    
}
