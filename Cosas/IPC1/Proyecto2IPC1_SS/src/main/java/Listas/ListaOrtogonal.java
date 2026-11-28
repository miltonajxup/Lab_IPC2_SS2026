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
 * @param <T>
 */
public class ListaOrtogonal<T> implements Serializable {
    
    private final ListaGenerica<NodoOrtogonal<T>> filas;
    private final ListaGenerica<NodoOrtogonal<T>> columnas;
    
    public ListaGenerica<NodoOrtogonal<T>> getFilas() {
        return filas;
    }
    
    public ListaGenerica<NodoOrtogonal<T>> getColumnas() {
        return columnas;
    }
    
    public ListaOrtogonal() {
        this.filas = new ListaGenerica<>();
        this.columnas = new ListaGenerica<>();
    }
    
    public void agregarNodo(T contenido, int fila, int columna) throws ListaException {
        evitarIndicesNegativos(fila, columna);
        //obtenerSiExiste(fila, columna) == null
        if (nodoVacio(fila, columna)) {
            NodoOrtogonal<T> nuevo = new NodoOrtogonal<>(contenido, fila, columna);
            agregarALista(nuevo);
            if (fila > 0) {
                NodoOrtogonal<T> nodoArriba = buscarNodo(fila-1, columna);
                if (nodoArriba != null) {
                    nuevo.setArriba(nodoArriba);
                    nodoArriba.setAbajo(nuevo);
                }
            }
            if (columna > 0) {
                NodoOrtogonal<T> nodoIzquierda = buscarNodo(fila, columna-1);
                if (nodoIzquierda != null) {
                    nuevo.setIzquierda(nodoIzquierda);
                    nodoIzquierda.setDerecha(nuevo);
                }
            }
            NodoOrtogonal<T> nodoAbajo = buscarNodo(fila+1, columna);
            if (nodoAbajo != null) {
                nuevo.setAbajo(nodoAbajo);
                nodoAbajo.setArriba(nuevo);
            }
            NodoOrtogonal<T> nodoDerecha = buscarNodo(fila, columna+1);
            if (nodoDerecha != null) {
                nuevo.setDerecha(nodoDerecha);
                nodoDerecha.setIzquierda(nuevo);
            }
        } else {
            NodoOrtogonal<T> nodo = obtenerSiExiste(fila, columna);
            nodo.setContenido(contenido);
        }
    }
    
    public NodoOrtogonal<T> obtenerNodo(int fila, int columna) throws ListaException {
        evitarIndicesNegativos(fila, columna);
        return obtenerSiExiste(fila, columna);
    }
    
    public T obtenerContenido(int fila, int columna) throws ListaException {
        evitarIndicesNegativos(fila, columna);
        return obtenerSiExiste(fila, columna).getContenido();
    }
    
    private NodoOrtogonal<T> obtenerSiExiste(int fila, int columna) throws ListaException {
        NodoOrtogonal<T> nodo = buscarNodo(fila, columna);
        if (nodo == null) {
            throw new ListaException("En ("+fila+" , "+columna+") no existe un elemento");
        }
        return nodo;
    }
    
    private boolean nodoVacio(int fila, int columna) throws ListaException {
        NodoOrtogonal<T> nodo = buscarNodo(fila, columna);
        return nodo == null;
    }
    
    public void eliminarNodo (int fila, int columna) throws ListaException {
        evitarIndicesNegativos(fila, columna);
        NodoOrtogonal<T> nodoAEliminar = obtenerSiExiste(fila, columna);
        NodoOrtogonal<T> nodoArriba = nodoAEliminar.getArriba();
        if (nodoArriba != null) {
            nodoArriba.setAbajo(null);
        }
        NodoOrtogonal<T> nodoAbajo = nodoAEliminar.getAbajo();
        if (nodoAbajo != null) {
            nodoAbajo.setArriba(null);
        }
        NodoOrtogonal<T> nodoDerecha = nodoAEliminar.getDerecha();
        if (nodoDerecha != null) {
            nodoDerecha.setIzquierda(null);
        }
        NodoOrtogonal<T> nodoIzquierda = nodoAEliminar.getIzquierda();
        if (nodoIzquierda != null) {
            nodoIzquierda.setDerecha(null);
        }
        if (nodoIzquierda == null) {
            filas.eliminarPorContenido(nodoAEliminar);
        }
        if (nodoArriba == null) {
            columnas.eliminarPorContenido(nodoAEliminar);
        }
    }
    
    public ListaGenerica<NodoOrtogonal<T>> getContenidoMatriz() throws ListaException {
        ListaGenerica<NodoOrtogonal<T>> contenidoMatriz = new ListaGenerica<>();
        for (int i = 0; i < filas.getTamaño(); i++) {
            NodoOrtogonal<T> contenido = filas.getContenido(i);
            contenidoMatriz.agregarElemento(contenido);
            while (contenido.getDerecha() != null) {
                contenido = contenido.getDerecha();
                contenidoMatriz.agregarElemento(contenido);
            }
        }
        return contenidoMatriz;
    }
    
    private void agregarALista(NodoOrtogonal<T> nuevo) throws ListaException {
        if (filas.getTamaño() == 0 && columnas.getTamaño() == 0) {
            filas.agregarElemento(nuevo);
            columnas.agregarElemento(nuevo);
            return;
        }
        if (nuevo.getFila() < filas.getTamaño()) {
            for (int i = 0; i < filas.getTamaño(); i++) {
                if (nuevo.getFila() < filas.getContenido(i).getFila()) {
                    filas.agregarEnIndice(nuevo, i);
                    break;
                } else if (nuevo.getFila() == filas.getContenido(i).getFila()) {
                    filas.eliminarNodo(i);
                    filas.agregarElemento(nuevo);
                    break;
                }
            }
        } else {
            filas.agregarElemento(nuevo);
        }
        
        if (nuevo.getColumna() < columnas.getTamaño()) {
            for (int i = 0; i < columnas.getTamaño(); i++) {
                if (nuevo.getColumna() < columnas.getContenido(i).getColumna()) {
                    columnas.agregarEnIndice(nuevo, i);
                    break;
                } else if (nuevo.getColumna() == columnas.getContenido(i).getColumna()) {
                    columnas.eliminarNodo(i);
                    columnas.agregarElemento(nuevo);
                }
            }
        } else {
            columnas.agregarElemento(nuevo);
        }
    }
    
    private NodoOrtogonal<T> buscarNodo(int fila, int columna) throws ListaException {
        NodoOrtogonal<T> nodoEncontrado = null;
        NodoOrtogonal<T> nodoFila = null;
        boolean cambio = false;
        for (int i = 0; i < filas.getTamaño(); i++) {
            if (fila == filas.getContenido(i).getFila()) {
                nodoEncontrado = filas.getContenido(i);
                nodoFila = filas.getContenido(i);
                break;
            }
        }
        if (nodoEncontrado != null) {
            cambio = true;
            while (nodoEncontrado.getDerecha() != null && columna != nodoEncontrado.getColumna()) {
                nodoEncontrado = nodoEncontrado.getDerecha();
            }
        }
        //nodoEncontrado == nodoFila
        if (!cambio) {
            nodoEncontrado = null;
        }
        return nodoEncontrado;
    }
    
    private void evitarIndicesNegativos(int fila, int columna) throws ListaException {
        if (fila < 0) {
            throw new ListaException("No puedes ingresar indices negativos");
        }
        if (columna < 0) {
            throw new ListaException("No puedes ingresar indices negativos");
        }
    }
    
}
