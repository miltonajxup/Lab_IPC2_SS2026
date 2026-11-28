/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import AeroBalamDevs.GestorDelSistema;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.GestorAeropuerto;
import ManejoDelAeropuerto.Usuarios.Operador;

/**
 *
 * @author millin-115
 */
public class VerificacionOperador {
    
    private final ListaGenerica<Operador> operadores;
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionOperador(GestorAeropuerto gestorAeropuerto, GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.operadores = gestorAeropuerto.getOperadores();
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarOperador(String nombreUsuario, String contraseña, String aerolinea, String aeropuerto) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(nombreUsuario);
        espacioBlanco.verificar(contraseña);
        espacioBlanco.verificar(aerolinea);
        espacioBlanco.verificar(aeropuerto);
        
        gestorSistema.getServAerolineas().buscarPorNombre(aerolinea);
        gestorSistema.getServAeropuerto().busquedaAeropuertoNombre(aeropuerto);
        
        for (int i = 0; i < operadores.getTamaño(); i++) {
            if (nombreUsuario.equals(operadores.getContenido(i).getUsuario())) {
                throw new CreacionDeElementoException("El usuario "+nombreUsuario+" ya esta en uso en operadores");
            }
            if (aerolinea.equals(operadores.getContenido(i).getAerolinea()) && aeropuerto.equals(operadores.getContenido(i).getAeropuerto())) {
                throw new CreacionDeElementoException("Ya existe un operador para la aerolinera "+aerolinea+" en el aeropuerto "+aeropuerto);
            }
        }
        
        Operador nuevo = new Operador(nombreUsuario, contraseña, aerolinea, aeropuerto);
        operadores.agregarElemento(nuevo);
    }

}
