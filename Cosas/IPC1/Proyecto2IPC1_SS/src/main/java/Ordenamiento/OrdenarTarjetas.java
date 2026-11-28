/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import Archivos.ObjetosCargados.Tarjeta;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class OrdenarTarjetas {
    
    private final OrdenamientoDeListas orden;
    private final ListaGenerica<Tarjeta> tarjetas;

    public OrdenarTarjetas(OrdenamientoDeListas orden, ListaGenerica<Tarjeta> tarjetas) {
        this.orden = orden;
        this.tarjetas = tarjetas;
    }
    
    public void ordenarTarjetas() throws ListaException {
        Tarjeta auxiliar;
        Tarjeta anterior;
        String codigoAux;
        String codigoAnt;
        int posicion;
        int repeticiones = tarjetas.getTamaño();
        
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            
            auxiliar = tarjetas.getContenido(i);
            codigoAux = auxiliar.getNumeroTarjeta();
            
            anterior = tarjetas.getContenido(posicion - 1);
            codigoAnt = anterior.getNumeroTarjeta();
            
            while (posicion > 0 && orden.primeroMayor(codigoAnt, codigoAux)) {
                posicion--;
                anterior = tarjetas.getContenido(posicion);
                codigoAnt = anterior.getNumeroTarjeta();
            }
            tarjetas.eliminarNodo(i);
            tarjetas.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
    }
    
}
