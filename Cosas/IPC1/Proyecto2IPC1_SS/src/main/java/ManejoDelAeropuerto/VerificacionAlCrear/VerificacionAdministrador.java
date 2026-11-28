/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.VerificacionAlCrear;

import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.EspacioEnBlanco;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.GestorAeropuerto;
import ManejoDelAeropuerto.Usuarios.Administrador;

/**
 *
 * @author millin-115
 */
public class VerificacionAdministrador {
    
    private final ListaGenerica<Administrador> administradores;
    private final EspacioEnBlanco espacioBlanco;

    public VerificacionAdministrador(GestorAeropuerto gestorAeropuerto, EspacioEnBlanco espacioBlanco) {
        this.administradores = gestorAeropuerto.getAdministradores();
        this.espacioBlanco = espacioBlanco;
    }
    
    public void verificarAdministrador(String nombreUsuario, String contraseña) throws CreacionDeElementoException, ListaException {
        espacioBlanco.verificar(nombreUsuario);
        espacioBlanco.verificar(contraseña);
        
        for (int i = 0; i < administradores.getTamaño(); i++) {
            if (nombreUsuario.equals(administradores.getContenido(i).getUsuario())) {
                throw new CreacionDeElementoException("Ya existe un administrador con el nombre "+nombreUsuario);
            }
        }
        
        Administrador nuevo = new Administrador(nombreUsuario, contraseña);
        administradores.agregarElemento(nuevo);
    }
    
}
