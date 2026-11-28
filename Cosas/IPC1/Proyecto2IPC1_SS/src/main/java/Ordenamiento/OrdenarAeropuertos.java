/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ordenamiento;

import Archivos.ObjetosCargados.Aeropuerto;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class OrdenarAeropuertos {
    
    private final OrdenamientoDeListas orden;
    private final ListaGenerica<Aeropuerto> aeropuertos;

    public OrdenarAeropuertos(OrdenamientoDeListas orden, ListaGenerica<Aeropuerto> aeropuertos) {
        this.orden = orden;
        this.aeropuertos = aeropuertos;
    }
    
    public void ordenarAeropuertos() throws ListaException {
        Aeropuerto auxiliar;
        Aeropuerto anterior;
        String nombreAux;
        String nombreAnt;
        int posicion;
        int repeticiones = aeropuertos.getTamaño();
        
        for (int i = 1; i < repeticiones; i++) {
            posicion = i;
            
            auxiliar = aeropuertos.getContenido(i);
            nombreAux = auxiliar.getNombreAeropuerto();
            
            anterior = aeropuertos.getContenido(posicion-1);
            nombreAnt = anterior.getNombreAeropuerto();
            
            while (posicion > 0 && orden.primeroMayor(nombreAnt, nombreAux)) {
                posicion--;
                anterior = aeropuertos.getContenido(posicion);
                nombreAnt = anterior.getNombreAeropuerto();
            }
            aeropuertos.eliminarNodo(i);
            aeropuertos.agregarEnIndice(auxiliar, posicion);
            
            if (posicion < i) {
                i = posicion;
            }
        }
        
    }
    
}
/*

        for (int i = 1; i < aeropuertos.getTamaño(); i++) {
            Aeropuerto aux = aeropuertos.getContenido(i);
            nombreAux = aux.getNombreAeropuerto();

            int j = i - 1;
            while (j >= 0 && orden.primeroMayor(aeropuertos.getContenido(j).getNombreAeropuerto(), nombreAux)) {
                j--;
            }

            // eliminar nodo original (ahora en posición i)
            aeropuertos.eliminarNodo(i);
            // insertar en su nueva posición (j+1)
            aeropuertos.agregarEnIndice(aux, j + 1);
        }
        
*/