/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import Archivos.ObjetosCargados.Distancia;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class OrdenarDistancias {
    
    private final OrdenamientoDeListas orden;
    private final ListaGenerica<Distancia> distancias;

    public OrdenarDistancias(OrdenamientoDeListas orden, ListaGenerica<Distancia> distancias) {
        this.orden = orden;
        this.distancias = distancias;
    }
    
    public void ordenarDistancias() throws ListaException {
        Distancia auxiliar;
        Distancia anterior;
        String nombreAux;
        String nombreAnt;
        int posicion;
        int repeticiones = distancias.getTamaño();
        
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            
            auxiliar = distancias.getContenido(i);
            nombreAux = auxiliar.getAeropuertoDestino();
            
            anterior = distancias.getContenido(posicion-1);
            nombreAnt = anterior.getAeropuertoDestino();
            
            while (posicion > 0 && orden.primeroMayor(nombreAnt, nombreAux)) {
                posicion--;
                anterior = distancias.getContenido(posicion);
                nombreAnt = anterior.getAeropuertoDestino();
            }
            distancias.eliminarNodo(i);
            distancias.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
    }
    
}
