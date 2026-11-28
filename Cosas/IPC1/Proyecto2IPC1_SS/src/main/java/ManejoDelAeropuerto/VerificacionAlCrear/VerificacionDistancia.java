/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Distancia;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class VerificacionDistancia {
    
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionDistancia(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarDistancia(String aeropuertoOrigen, String aeropuertoDestino, String cantidadMillas) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(aeropuertoOrigen);
        espacioBlanco.verificar(aeropuertoDestino);
        espacioBlanco.verificar(cantidadMillas);
        
        gestorSistema.getServAeropuerto().busquedaAeropuertoNombre(aeropuertoOrigen);
        gestorSistema.getServAeropuerto().busquedaAeropuertoNombre(aeropuertoDestino);
        if (aeropuertoOrigen.toLowerCase().equals(aeropuertoDestino.toLowerCase())) {
            throw new CreacionDeElementoException("No se puede crear una distancia hacia el mismo destino");
        }
        
        int numCantMillas;
        try {
            numCantMillas = Integer.parseInt(cantidadMillas);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("Las millas deben ser ingresadas en numeros");
        }
        
        if (numCantMillas < 1) {
            throw new CreacionDeElementoException("La cantidad de Millas tienen que ser mayor a 0");
        }
        
        Distancia nuevo = new Distancia(aeropuertoOrigen, aeropuertoDestino, numCantMillas);
        gestorSistema.getServDistancias().agregarDistancia(nuevo);
    }

}
