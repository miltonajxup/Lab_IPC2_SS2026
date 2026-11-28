/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Avion;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class VerificacionAvion {
    
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionAvion(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarAvion(String nombreAerolinea, String aeropuertoActual, String codigoDeAvion, String capacidadPasajeros, String capacidadGasolina, String consumoPorMilla) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(nombreAerolinea);
        espacioBlanco.verificar(aeropuertoActual);
        espacioBlanco.verificar(codigoDeAvion);
        espacioBlanco.verificar(capacidadPasajeros);
        espacioBlanco.verificar(capacidadGasolina);
        espacioBlanco.verificar(consumoPorMilla);
        
        int numCapPasajeros;
        int numCapGasolina;
        double numConsumoMilla;
        try {
            numCapPasajeros = Integer.parseInt(capacidadPasajeros);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("La cantidad de pasajeros tiene que ser un numero");
        }
        try {
            numCapGasolina = Integer.parseInt(capacidadGasolina);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("La capacidad de gasolina tiene que ser un numero");
        }
        try {
            numConsumoMilla = Double.parseDouble(consumoPorMilla);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El consumo por millas tiene que ser un numero");
        }
        if (numCapPasajeros < 1 || numCapGasolina < 1 || numConsumoMilla < 1) {
            throw new CreacionDeElementoException("Los valores numericos tienen que ser mayores a 0");
        }
        
        Avion nuevo = new Avion(nombreAerolinea, aeropuertoActual, codigoDeAvion, numCapGasolina, numConsumoMilla);
        gestorSistema.getServAviones().agregarAvion(nuevo);
    }
    
}
