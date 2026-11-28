/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Tarjeta;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class VerificacionTarjeta {
    
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionTarjeta(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarTarjeta(String numeroTarjeta, String numeroPasaporte, String dineroActual, String codigoCVC) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(numeroTarjeta);
        espacioBlanco.verificar(numeroPasaporte);
        espacioBlanco.verificar(dineroActual);
        espacioBlanco.verificar(codigoCVC);
        
        long numTarjeta;
        int numPasaporte;
        double numDinero;
        int numCodigo;
        
        if (numeroTarjeta.length() != 12) {
            throw new CreacionDeElementoException("El numero de la tarjeta debe de ser de 12 digitos");
        }
        if (numeroPasaporte.length() != 8) {
            throw new CreacionDeElementoException("El numero del pasaporte debe de ser de 8 digitos");
        }
        if (codigoCVC.length() != 3) {
            throw new CreacionDeElementoException("El codigoCVC tiene que ser de 3 digitos");
        }
        try {
            numTarjeta = Long.parseLong(numeroTarjeta);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El numero de tarjeta tiene que ser un numero");
        }
        try {
            numPasaporte = Integer.parseInt(numeroPasaporte);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El numero del pasaporte tiene que ser un numero");
        }
        try {
            numDinero = Double.parseDouble(dineroActual);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El dinero actual debe ser ingresado en numeros");
        }
        try {
            numCodigo = Integer.parseInt(codigoCVC);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El codigo CVC debe ser ingresado en numeros");
        }
        if (numTarjeta < 0 || numPasaporte < 0 || numDinero < 0 || numCodigo < 0) {
            throw new CreacionDeElementoException("Los numeros no pueden ser negativos");
        }
        
        Tarjeta nuevo = new Tarjeta(numeroTarjeta, numeroPasaporte, numDinero, numCodigo);
        gestorSistema.getServTarjetas().agregarTarjeta(nuevo);
    }
    
}
