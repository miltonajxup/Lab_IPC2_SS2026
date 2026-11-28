/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Vuelo;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class VerificacionVuelo {
    
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionVuelo(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarVuelo(String codigoVuelo, String codigoAvion, String aeropuertoOrigen, String aeropuertoDestino, String precioBoleto, String fechaSalida) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(codigoVuelo);
        espacioBlanco.verificar(codigoAvion);
        espacioBlanco.verificar(aeropuertoOrigen);
        espacioBlanco.verificar(aeropuertoDestino);
        espacioBlanco.verificar(precioBoleto);
        espacioBlanco.verificar(fechaSalida);
        
        gestorSistema.getServAeropuerto().busquedaAeropuertoNombre(aeropuertoOrigen);
        gestorSistema.getServAeropuerto().busquedaAeropuertoNombre(aeropuertoDestino);
        if (aeropuertoOrigen.toLowerCase().equals(aeropuertoDestino.toLowerCase())) {
            throw new CreacionDeElementoException("No se puede crear un vuelo hacia el mismo destino");
        }
        
        double numeroPrecio;
        try {
            numeroPrecio = Double.parseDouble(precioBoleto);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El precio del boleto tiene que ser un numero");
        }
        if (numeroPrecio < 1) {
            throw new CreacionDeElementoException("El precio debe ser mayor a 0");
        }
        
        //gestorSistema.getFechaPrograma().esFechaValida(fechaSalida);
        gestorSistema.getFechaPrograma().getEsFecha().revisar(fechaSalida);
        
        Vuelo nuevo = new Vuelo(codigoVuelo, codigoAvion, aeropuertoOrigen, aeropuertoDestino, numeroPrecio, fechaSalida);
        gestorSistema.getServVuelos().agregarVuelo(nuevo);
    }
    
}
