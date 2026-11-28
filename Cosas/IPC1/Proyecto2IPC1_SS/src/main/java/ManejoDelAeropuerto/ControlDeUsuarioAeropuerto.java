/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto;

import Exceptions.ErrorDeUsuarioException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.Usuarios.Administrador;
import ManejoDelAeropuerto.Usuarios.Gerente;
import ManejoDelAeropuerto.Usuarios.Operador;

/**
 *
 * @author millin-115
 */
public class ControlDeUsuarioAeropuerto {
    
    private final ListaGenerica<Administrador> administradores;
    private final ListaGenerica<Gerente> gerentes;
    private final ListaGenerica<Operador> operadores;
    private final OpcionesUsuarioAeropuerto opcionesUsuario;
    private boolean esAdministrador;
    private boolean esGerente;
    private boolean esOperador;

    public ControlDeUsuarioAeropuerto(GestorAeropuerto gestorAeropuerto, OpcionesUsuarioAeropuerto opcionesUsuario) {
        this.administradores = gestorAeropuerto.getAdministradores();
        this.gerentes = gestorAeropuerto.getGerentes();
        this.operadores = gestorAeropuerto.getOperadores();
        this.opcionesUsuario = opcionesUsuario;
    }

    public boolean esAdministrador() {
        return esAdministrador;
    }

    public void setEsAdministrador(boolean esAdministrador) {
        this.esAdministrador = esAdministrador;
        this.esGerente = false;
        this.esOperador = false;
    }

    public boolean esGerente() {
        return esGerente;
    }

    public void setEsGerente(boolean esGerente) {
        this.esGerente = esGerente;
        this.esAdministrador = false;
        this.esOperador = false;
    }

    public boolean esOperador() {
        return esOperador;
    }

    public void setEsOperador(boolean esOperador) {
        this.esOperador = esOperador;
        this.esAdministrador = false;
        this.esGerente = false;
    }
    
    public void verificarIngreso(String usuario, String contraseña) throws ErrorDeUsuarioException, ListaException {
        if (esAdministrador) {
            buscarEnAdministradores(usuario, contraseña);
            opcionesUsuario.botonesAdmin();
        } else if (esGerente) {
            buscarEnGerentes(usuario, contraseña);
            opcionesUsuario.botonesGerente();
        } else if (esOperador) {
            buscarOperador(usuario, contraseña);
            opcionesUsuario.botonesOperador();
        }
    }
    
    private void buscarEnAdministradores(String usuario, String contraseña) throws ErrorDeUsuarioException, ListaException {
        Administrador admin = null;
        for (int i = 0; i < administradores.getTamaño(); i++) {
            if (comparar(usuario, administradores.getContenido(i).getUsuario())) {
                admin = administradores.getContenido(i);
                break;
            }
        }
        if (admin == null) {
            throw new ErrorDeUsuarioException("El administrador no existe");
        }
        if (!comparar(contraseña, admin.getContraseña())) {
            throw new ErrorDeUsuarioException("La contraseña es incorrecta");
        }
        opcionesUsuario.setPersonal(admin);
    }
    
    private void buscarEnGerentes(String usuario, String contraseña) throws ErrorDeUsuarioException, ListaException {
        Gerente gerente = null;
        for (int i = 0; i < gerentes.getTamaño(); i++) {
            if (comparar(usuario, gerentes.getContenido(i).getUsuario())) {
                gerente = gerentes.getContenido(i);
                break;
            }
        }
        if (gerente == null) {
            throw new ErrorDeUsuarioException("El gerente no existe");
        }
        if (!comparar(contraseña, gerente.getContraseña())) {
            throw new ErrorDeUsuarioException("La contraseña es incorrecta");
        }
        opcionesUsuario.setPersonal(gerente);
    }
    
    private void buscarOperador(String usuario, String contraseña) throws ErrorDeUsuarioException, ListaException {
        Operador operador = null;
        for (int i = 0; i < operadores.getTamaño(); i++) {
            if (comparar(usuario, operadores.getContenido(i).getUsuario())) {
                operador = operadores.getContenido(i);
                break;
            }
        }
        if (operador == null) {
            throw new ErrorDeUsuarioException("El operador no existe");
        }
        if (!comparar(contraseña, operador.getContraseña())) {
            throw new ErrorDeUsuarioException("La contraseña es incorrecta");
        }
        opcionesUsuario.setPersonal(operador);
    }
    
    private boolean comparar(String texto1, String texto2) {
        return texto1.equals(texto2);
    }
    
    public void limpiarEleccion() {
        esAdministrador = false;
        esGerente = false;
        esOperador = false;
    }
}
