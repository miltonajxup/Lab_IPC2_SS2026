/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pasajero.EfectosVentana;

import Pasajero.ComprarBoletos;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ListaException;

/**
 *
 * @author millin-115
 */
public class EfectoAerolinea extends EfectoBotonPlantilla {
    
    public EfectoAerolinea(ComprarBoletos comprarBoletos) {
        super(comprarBoletos);
    }

    @Override
    protected void settearAccion(String texto) throws BusquedaIncorrectaException, ListaException {
        getAccionBoletos().setAerolinea(texto);
    }

    @Override
    protected void cancelarAccion() {
        getAccionBoletos().cancelarAerolinea();
        getComprarBoletos().limpiarAlCambiar();
    }
    
}
