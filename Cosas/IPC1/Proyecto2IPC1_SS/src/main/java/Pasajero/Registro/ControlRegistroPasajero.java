/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pasajero.Registro;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.ErrorDeUsuarioException;
import Exceptions.ListaException;
import ServiciosSistema.ServiciosPasaporte;

/**
 *
 * @author millin-115
 */
public class ControlRegistroPasajero {
    
    private final ServiciosPasaporte servPasaporte;
    private final RegistrarPasajero registrarPasajero;
    private final RegistrosVentana registrosVentana;
    private Pasaporte pasaporte;

    public ControlRegistroPasajero(GestorDelSistema gestorSistema, RegistrarPasajero registrarPasajero, RegistrosVentana registrosVentana) {
        this.servPasaporte = gestorSistema.getServPasaportes();
        this.registrarPasajero = registrarPasajero;
        this.registrosVentana = registrosVentana;
    }
    
    public void ingresar() throws ErrorDeUsuarioException, BusquedaIncorrectaException, ListaException {
        pasaporte = servPasaporte.buscarPasaporte(registrarPasajero.getPasaporte());
        String contraseñaPropuesta = registrarPasajero.getContraseña();
        if (!pasaporte.getContraseña().equals(contraseñaPropuesta)) {
            throw new ErrorDeUsuarioException("La contraseña es incorrecta");
        }
        escribirDatos();
    }
    
    private void escribirDatos() {
        registrosVentana.escribirNombre(pasaporte.getNombre());
        registrosVentana.escribirApellidos(pasaporte.getApellidos());
        registrosVentana.escribirFechaNacimiento(pasaporte.getFechaNacimiento());
        registrosVentana.escribirNacionalida(pasaporte.getNacionalidad());
        registrosVentana.escribirEstadoCivil(pasaporte.getEstadoCivil());
        registrosVentana.escribirSexo(pasaporte.getSexo());
        registrosVentana.escribirFechaVencimiento(pasaporte.getFechaVencimiento());
        registrosVentana.escribirPaisActual(pasaporte.getPaisActual());
        registrosVentana.escribirMillas(pasaporte.getMillasRecorridas());
        registrosVentana.escribirBoletosComprados(pasaporte.getBoletosComprados());
        registrosVentana.escribirGastosTarjeta(pasaporte.getGastosTarjeta());
    }
    
}
