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
public class NodoOrtogonal<T> implements Serializable {
    
    private T contenido;
    private NodoOrtogonal<T> arriba;
    private NodoOrtogonal<T> abajo;
    private NodoOrtogonal<T> derecha;
    private NodoOrtogonal<T> izquierda;
    private int fila;
    private int columna;
    
    public NodoOrtogonal(T contenido, int fila, int columna) {
        this.contenido = contenido;
        this.fila = fila;
        this.columna = columna;
    }

    public T getContenido() {
        return contenido;
    }

    public void setContenido(T contenido) {
        this.contenido = contenido;
    }

    public NodoOrtogonal<T> getArriba() {
        return arriba;
    }

    public void setArriba(NodoOrtogonal<T> arriba) {
        this.arriba = arriba;
    }

    public NodoOrtogonal<T> getAbajo() {
        return abajo;
    }

    public void setAbajo(NodoOrtogonal<T> abajo) {
        this.abajo = abajo;
    }

    public NodoOrtogonal<T> getDerecha() {
        return derecha;
    }

    public void setDerecha(NodoOrtogonal<T> derecha) {
        this.derecha = derecha;
    }

    public NodoOrtogonal<T> getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(NodoOrtogonal<T> izquierda) {
        this.izquierda = izquierda;
    }

    public int getFila() {
        return fila;
    }
    
    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }
    
    public void setColumna(int columna) {
        this.columna = columna;
    }

}
