/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class OrdenarPasaportes {
    
    private final OrdenamientoDeListas orden;
    private final ListaGenerica<Pasaporte> pasaportes;

    public OrdenarPasaportes(OrdenamientoDeListas orden, ListaGenerica<Pasaporte> pasaportes) {
        this.orden = orden;
        this.pasaportes = pasaportes;
    }
    
    public void ordenarPasaportes() throws ListaException {
        Pasaporte auxiliar;
        Pasaporte anterior;
        String nombreAux;
        String nombreAnt;
        int posicion;
        int repeticiones = pasaportes.getTamaño();
        
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            
            auxiliar = pasaportes.getContenido(i);
            nombreAux = auxiliar.getNoPasaporte();
            
            anterior = pasaportes.getContenido(posicion-1);
            nombreAnt = anterior.getNoPasaporte();
            
            while (posicion > 0 && orden.primeroMayor(nombreAnt, nombreAux)) {
                posicion--;
                anterior = pasaportes.getContenido(i);
                nombreAnt = anterior.getNoPasaporte();
            }
            pasaportes.eliminarNodo(i);
            pasaportes.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
    }
    
}
