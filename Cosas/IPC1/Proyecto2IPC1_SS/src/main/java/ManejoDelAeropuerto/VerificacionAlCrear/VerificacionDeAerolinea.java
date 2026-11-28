/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Aeropuerto;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class VerificacionDeAerolinea {
    
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionDeAerolinea(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarAerolinea(String nombreAeropuerto, String nombreAerolinea) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(nombreAeropuerto);
        espacioBlanco.verificar(nombreAerolinea);
        Aerolinea nuevo = new Aerolinea(nombreAeropuerto, nombreAerolinea);
        gestorSistema.getServAerolineas().agregarAerolinea(nuevo);
    }
    
    public void verificarAgregar(String nombreAeropuerto, String nombreAerolinea) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(nombreAeropuerto);
        espacioBlanco.verificar(nombreAerolinea);
        Aeropuerto aeropuerto = gestorSistema.getServAeropuerto().busquedaAeropuertoNombre(nombreAeropuerto);
        Aerolinea aerolinea = gestorSistema.getServAerolineas().buscarPorNombre(nombreAerolinea);
        
        aerolinea.agregarAeropuerto(aeropuerto.getNombreAeropuerto());
    }

}
