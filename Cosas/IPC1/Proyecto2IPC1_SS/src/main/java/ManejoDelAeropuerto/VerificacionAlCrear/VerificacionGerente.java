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
import ManejoDelAeropuerto.Usuarios.Gerente;

/**
 *
 * @author millin-115
 */
public class VerificacionGerente {
    
    private final ListaGenerica<Gerente> gerentes;
    private final GestorDelSistema gestorSistema;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionGerente(GestorAeropuerto gestorAeropuerto, GestorDelSistema gestorSistema, EspacioEnBlanco espacioBlanco) {
        this.gerentes = gestorAeropuerto.getGerentes();
        this.gestorSistema = gestorSistema;
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarGerente(String nombreUsuario, String contraseña, String aerolinea) throws CreacionDeElementoException, BusquedaIncorrectaException, ListaException {
        espacioBlanco.verificar(nombreUsuario);
        espacioBlanco.verificar(contraseña);
        espacioBlanco.verificar(aerolinea);
        
        gestorSistema.getServAerolineas().buscarPorNombre(aerolinea);
        
        for (int i = 0; i < gerentes.getTamaño(); i++) {
            if (nombreUsuario.equals(gerentes.getContenido(i).getUsuario())) {
                throw new CreacionDeElementoException("El nombre "+nombreUsuario+" ya esta en uso en Gerentes");
            }
            if (aerolinea.equals(gerentes.getContenido(i).getAerolinea())) {
                throw new CreacionDeElementoException("La aerolinea "+aerolinea+" ya tiene asignado un gerente");
            }
        }
        
        Gerente nuevo = new Gerente(nombreUsuario, contraseña, aerolinea);
        gerentes.agregarElemento(nuevo);
    }

}
