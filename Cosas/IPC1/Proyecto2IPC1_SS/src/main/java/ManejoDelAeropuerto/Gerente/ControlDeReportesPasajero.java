/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Gerente;

import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class ControlDeReportesPasajero {
    
    private ListaGenerica<String> nacionalidades;
    
    
    public void revisarNacionalidad(Pasaporte pasaporte) throws ListaException {
        for (int i = 0; i < nacionalidades.getTamaño(); i++) {
            if (comparar(pasaporte.getNacionalidad(), nacionalidades.getContenido(i))) {
                return;
            }
        }
        nacionalidades.agregarElemento(pasaporte.getNacionalidad().toLowerCase());
    }
    
    private boolean comparar(String texto1, String texto2) {
        return texto1.toLowerCase().equals(texto2.toLowerCase());
    }
    
}
