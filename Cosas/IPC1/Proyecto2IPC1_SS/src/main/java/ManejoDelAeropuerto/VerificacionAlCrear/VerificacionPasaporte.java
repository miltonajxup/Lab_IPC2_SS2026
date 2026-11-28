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
public class VerificacionPasaporte {
    
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;
    private final EsUnaFecha esFecha;

    public VerificacionPasaporte(GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
        this.esFecha = new EsUnaFecha();
    }
    
    public void verificarPasaporte(String numeroPasaporte, String contraseña, String fechaNacimiento, String nacionalidad, String estadoCivil, String nombre, String apellidos, String sexo, String fechaVencimiento, String fechaEmision, String paisActual, String millasRecorridas) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(numeroPasaporte);
        
        String guardarContraseña = null;
        if (contraseña != null && !contraseña.isBlank()) {
            guardarContraseña = contraseña;
        }
        
        espacioBlanco.verificar(fechaNacimiento);
        espacioBlanco.verificar(nacionalidad);
        espacioBlanco.verificar(estadoCivil);
        espacioBlanco.verificar(nombre);
        espacioBlanco.verificar(apellidos);
        espacioBlanco.verificar(sexo);
        espacioBlanco.verificar(fechaVencimiento);
        espacioBlanco.verificar(fechaEmision);
        espacioBlanco.verificar(paisActual);
        espacioBlanco.verificar(millasRecorridas);
        
        esFecha.revisar(fechaNacimiento);
        esFecha.revisar(fechaVencimiento);
        esFecha.revisar(fechaEmision);
        
        if (numeroPasaporte.length() != 8) {
            throw new CreacionDeElementoException("El numero del pasaporte debe de ser de 8 digitos");
        }
        
        if (!"casado".equals(estadoCivil.toLowerCase()) && !"soltero".equals(estadoCivil.toLowerCase()) && !"divorciado".equals(estadoCivil.toLowerCase())) {
            throw new CreacionDeElementoException("El estado civil solo puede ser 'Casado', 'Soltero' o 'Divorciado'");
        }
        
        if (!"masculino".equals(sexo.toLowerCase()) && !"femenino".equals(sexo.toLowerCase()) && !"sin_definir".equals(sexo.toLowerCase())) {
            throw new CreacionDeElementoException("El sexo del pasajero solo puede ser 'Masculino', 'Femenino' o 'Sin_Definir'");
        }
        
        int numMillas;
        int numPasaporte;
        try {
            numMillas = Integer.parseInt(millasRecorridas);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("Las millas Recorridas deben ingresarse en numeros");
        }
        try {
            numPasaporte = Integer.parseInt(numeroPasaporte);
        } catch (NumberFormatException e) {
            throw new CreacionDeElementoException("El numero del pasaporte tiene que ser un numero");
        }
        if (numMillas < 0) {
            throw new CreacionDeElementoException("Las Millas no pueden ser negativas");
        }
        if (numPasaporte < 0) {
            throw new CreacionDeElementoException("El numero del pasaporte no puede ser negativo");
        }
        
        Pasaporte pasaporte = new Pasaporte(numeroPasaporte, guardarContraseña, fechaNacimiento, nacionalidad, estadoCivil, nombre, apellidos, sexo, fechaVencimiento, fechaEmision, paisActual, numMillas);
        gestorSistema.getServPasaportes().agregarPasaporte(pasaporte);
    }
    
}
