/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import Archivos.ObjetosCargados.Aerolinea;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class OrdenarAerolineas {
    
    private final OrdenamientoDeListas orden;
    private final ListaGenerica<Aerolinea> aerolineas;

    public OrdenarAerolineas(OrdenamientoDeListas orden, ListaGenerica<Aerolinea> aerolineas) {
        this.orden = orden;
        this.aerolineas = aerolineas;
    }
    
    public void ordenarAerolineas() throws ListaException {
        Aerolinea auxiliar;
        Aerolinea anterior;
        String nombreAux;
        String nombreAnt;
        int posicion;
        int repeticiones = aerolineas.getTamaño();
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            
            auxiliar = aerolineas.getContenido(i);
            nombreAux = auxiliar.getNombreAerolinea();
            
            anterior = aerolineas.getContenido(posicion-1);
            nombreAnt = anterior.getNombreAerolinea();
            
            while (posicion > 0 && orden.primeroMayor(nombreAnt, nombreAux)) {
                posicion--;
                anterior = aerolineas.getContenido(posicion);
                nombreAnt = anterior.getNombreAerolinea();
            }
            aerolineas.eliminarNodo(i);
            aerolineas.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
    }
    
}
