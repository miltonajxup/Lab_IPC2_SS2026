/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import Archivos.ObjetosCargados.Reservacion;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class OrdenarReservaciones {
    
    private final OrdenamientoDeListas orden;
    private final ListaGenerica<Reservacion> reservaciones;

    public OrdenarReservaciones(OrdenamientoDeListas orden, ListaGenerica<Reservacion> reservaciones) {
        this.orden = orden;
        this.reservaciones = reservaciones;
    }
    
    public void ordenarReservaciones() throws ListaException {
        Reservacion auxiliar;
        Reservacion anterior;
        String codigoAux;
        String codigoAnt;
        int posicion;
        int repeticiones = reservaciones.getTamaño();
        
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            
            auxiliar = reservaciones.getContenido(i);
            codigoAux = auxiliar.getNoPasaporte();
            
            anterior = reservaciones.getContenido(posicion-1);
            codigoAnt = anterior.getNoPasaporte();
            
            while (posicion > 0 && orden.primeroMayor(codigoAnt, codigoAux)) {
                posicion--;
                anterior = reservaciones.getContenido(posicion);
                codigoAnt = anterior.getNoPasaporte();
            }
            reservaciones.eliminarNodo(i);
            reservaciones.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
    }
    
}
