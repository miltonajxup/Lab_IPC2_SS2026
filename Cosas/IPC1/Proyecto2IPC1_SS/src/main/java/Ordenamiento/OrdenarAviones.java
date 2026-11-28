/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import Archivos.ObjetosCargados.Avion;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class OrdenarAviones {
    
    private final OrdenamientoDeListas orden;
    private final ListaGenerica<Avion> aviones;

    public OrdenarAviones(OrdenamientoDeListas ordenar, ListaGenerica<Avion> aviones) {
        this.orden = ordenar;
        this.aviones = aviones;
    }
    
    public void ordenarAviones() throws ListaException {
        Avion auxiliar;
        Avion anterior;
        String nombreAux;
        String nombreAnt;
        int posicion;
        int repeticiones = aviones.getTamaño();
        
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            
            auxiliar = aviones.getContenido(i);
            nombreAux = auxiliar.getCodigoDeAvion();
            
            anterior = aviones.getContenido(posicion-1);
            nombreAnt = anterior.getCodigoDeAvion();
            
            while (posicion > 0 && orden.primeroMayor(nombreAnt, nombreAux)) {
                posicion--;
                anterior = aviones.getContenido(posicion);
                nombreAnt = anterior.getCodigoDeAvion();
            }
            aviones.eliminarNodo(i);
            aviones.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
    }
    
}
