/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import Archivos.ObjetosCargados.Vuelo;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class OrdenarVuelos {
    
    private final OrdenamientoDeListas orden;
    private final ListaGenerica<Vuelo> vuelos;

    public OrdenarVuelos(OrdenamientoDeListas orden, ListaGenerica<Vuelo> vuelos) {
        this.orden = orden;
        this.vuelos = vuelos;
    }
    
    public void ordenarVuelos() throws ListaException {
        Vuelo auxiliar;
        Vuelo anterior;
        String nombreAux;
        String nombreAnt;
        int posicion;
        int repeticiones = vuelos.getTamaño();
        
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            
            auxiliar = vuelos.getContenido(i);
            nombreAux = auxiliar.getCodigoVuelo();
            
            anterior = vuelos.getContenido(posicion-1);
            nombreAnt = anterior.getCodigoVuelo();
            
            while (posicion > 0 && orden.primeroMayor(nombreAnt, nombreAux)) {
                posicion--;
                anterior = vuelos.getContenido(posicion);
                nombreAnt = anterior.getCodigoVuelo();
            }
            vuelos.eliminarNodo(i);
            vuelos.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
    }
    
}
