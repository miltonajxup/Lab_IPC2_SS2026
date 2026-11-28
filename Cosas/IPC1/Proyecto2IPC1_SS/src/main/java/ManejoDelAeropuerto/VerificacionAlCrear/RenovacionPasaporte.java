/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EsUnaFecha;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class RenovacionPasaporte {
    
    private final GestorDelSistema gestorSistema;
    private final EsUnaFecha esFecha;
    private final EspacioEnBlanco espacioBlanco;

    public RenovacionPasaporte(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.esFecha = gestorSistema.getFechaPrograma().getEsFecha();
        this.espacioBlanco = espacioBlanco;
    }

    public void revisarRenovacion(String numeroPasaporte, String fechaNuevoVencimiento) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(numeroPasaporte);
        espacioBlanco.verificar(fechaNuevoVencimiento);
        
        if (numeroPasaporte.length() != 8) {
            throw new CreacionDeElementoException("Los pasaportes estan registrados con 8 digitos");
        }
        
        int numPasaporte;
        try {
            numPasaporte = Integer.parseInt(numeroPasaporte);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El numero de pasaporte tiene que ser ingresado en numeros");
        }
        if (numPasaporte < 0) {
            throw new CreacionDeElementoException("El numero de no puede ser un valor negativo");
        }
        
        Pasaporte pasaporte = gestorSistema.getServPasaportes().buscarPasaporte(numeroPasaporte);
        int[] nuevaFecha = esFecha.revisar(fechaNuevoVencimiento);
        int[] fechaVencimiento = esFecha.revisar(pasaporte.getFechaVencimiento());
        
        /*
        El arreglo guarda en 
        0 el dia
        1 el mes
        2 el año
        */
        
        int indiceDia = 0;
        int indiceMes = 1;
        int indiceAño = 2;
        
        if (nuevaFecha[indiceAño] == fechaVencimiento[indiceAño]) {
            if (nuevaFecha[indiceMes] == fechaVencimiento[indiceMes]) {
                if (nuevaFecha[indiceDia] == fechaVencimiento[indiceDia]) {
                    throw new CreacionDeElementoException("Para actualizar el pasaporte tiene que vencer despues de la actual fecha '"+pasaporte.getFechaVencimiento()+"'");
                }
                if (nuevaFecha[indiceDia] < fechaVencimiento[indiceDia]) {
                    throw new CreacionDeElementoException("El pasaporte actual vence el dia "+pasaporte.getFechaVencimiento()+" asi que no se permite que venza antes");
                }
            } else if (nuevaFecha[indiceMes] < fechaVencimiento[indiceMes]) {
                throw new CreacionDeElementoException("El pasaporte Actual vence el dia "+pasaporte.getFechaVencimiento()+" asi que no se permite que venza antes");
            }
        } else if (nuevaFecha[indiceAño] < fechaVencimiento[indiceAño]) {
            throw new CreacionDeElementoException("El pasaporte Actual vence el dia "+pasaporte.getFechaVencimiento()+" asi que no se permite que venza antes");
        }
        
        pasaporte.setFechaVencimiento(fechaNuevoVencimiento);
        
    }
    
}
