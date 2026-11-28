/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Avion;
import Archivos.ObjetosCargados.Pasaporte;
import Archivos.ObjetosCargados.Reservacion;
import Archivos.ObjetosCargados.Tarjeta;
import Archivos.ObjetosCargados.Vuelo;
import DisposicionesDelAvion.LugarDelAvion;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class VerificacionReservacion {
    
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionReservacion(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarReservacion(String numeroPasaporte, String codigoVuelo, String numeroTarjeta, String numeroDeAsiento)  throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(numeroPasaporte);
        espacioBlanco.verificar(codigoVuelo);
        espacioBlanco.verificar(numeroTarjeta);
        espacioBlanco.verificar(numeroDeAsiento);
        
        int numPasaporte;
        long numTarjeta;
        int numAsiento;
        
        if (numeroPasaporte.length() != 8) {
            throw new CreacionDeElementoException("Los pasaportes son de 8 digitos");
        }
        if (numeroTarjeta.length() != 12) {
            throw new CreacionDeElementoException("Las tarjetas estan registradas con 12 digitos");
        }
        try {
            numPasaporte = Integer.parseInt(numeroPasaporte);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El numero del pasaporte tiene que ser ingresado en numeros");
        }
        try {
            numTarjeta = Long.parseLong(numeroTarjeta);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El numero de tarjeta tiene que ser ingresado en numeros");
        }
        try {
            numAsiento = Integer.parseInt(numeroDeAsiento);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El numero de asiento tiene que ser ingresado en numeros");
        }
        
        if (numAsiento < 1) {
            throw new CreacionDeElementoException("Los numeros de asientos empiezan en 1");
        }
        if (numPasaporte < 0) {
            throw new CreacionDeElementoException("Los numeros de los pasaportes no son negativos");
        }
        if (numTarjeta < 0) {
            throw new CreacionDeElementoException("Los numeros de las tarjetas no son negativos");
        }
        
        Vuelo vuelo = gestorSistema.getServVuelos().buscarPorCodigo(codigoVuelo);
        Avion avion = gestorSistema.getServAviones().buscarPorCodigo(vuelo.getCodigoAvion());
        LugarDelAvion[][] lugares = avion.getLugares();
        
        if (numAsiento > avion.getCapacidadPasajeros()) {
            throw new CreacionDeElementoException("El avion solo cuenta con "+avion.getCapacidadPasajeros()+" espacios, no existe un asiento con numero superior");
        }
        
        for (int i = 0; i < lugares.length; i++) {
            for (int j = 0; j < lugares[0].length; j++) {
                if (numAsiento == lugares[i][j].getNumeroDeAsiento() && lugares[i][j].getEstaOcupado()) {
                    throw new CreacionDeElementoException("No se puede ocupar este lugar porque ya esta ocupado");
                } else if (numAsiento == lugares[i][j].getNumeroDeAsiento() && !lugares[i][j].getEstaOcupado()) {
                    //Significa que el lugar esta disponible
                    break;
                }
            }
        }
        
        Reservacion nuevo = new Reservacion(numeroPasaporte, codigoVuelo, numeroTarjeta, numAsiento);
        gestorSistema.getServReservaciones().agregarReservacion(nuevo);
        
        Pasaporte pasaporte = gestorSistema.getServPasaportes().buscarPasaporte(numeroPasaporte);
        avion.agregarPasajero(nuevo);
        pasaporte.setGastosTarjeta(vuelo.getPrecioBoleto());
        pasaporte.setBoletosComprados(1);
        Tarjeta tarjeta = gestorSistema.getServTarjetas().buscarPorCodigo(numeroTarjeta);
        tarjeta.setDineroActual(-vuelo.getPrecioBoleto());
        LugarDelAvion lugar = avion.buscarLugar(numAsiento);
        lugar.ocuparLugar(true);
    }
    
}
