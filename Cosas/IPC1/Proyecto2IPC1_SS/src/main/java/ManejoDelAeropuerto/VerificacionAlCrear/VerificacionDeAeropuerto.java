/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aeropuerto;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;

/**
 *
 * @author millin-115
 */
public class VerificacionDeAeropuerto {
    
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionDeAeropuerto(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarAeropuerto(String nombreAeropuerto, String ciudad, String pais) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(nombreAeropuerto);
        espacioBlanco.verificar(ciudad);
        espacioBlanco.verificar(pais);
        Aeropuerto nuevo = new Aeropuerto(nombreAeropuerto, ciudad, pais);
        gestorSistema.getServAeropuerto().agregarAeropuerto(nuevo);
    }
    
}
