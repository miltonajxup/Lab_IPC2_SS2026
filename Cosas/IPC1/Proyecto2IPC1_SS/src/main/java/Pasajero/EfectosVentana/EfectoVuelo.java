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
public class EfectoVuelo extends EfectoBotonPlantilla {
    
    public EfectoVuelo(ComprarBoletos comprarBoletos) {
        super(comprarBoletos);
    }

    @Override
    protected void settearAccion(String texto) throws BusquedaIncorrectaException, ListaException {
        getAccionBoletos().setVuelo(texto);
    }

    @Override
    protected void cancelarAccion() {
        getAccionBoletos().cancelarVuelo();
    }

}
