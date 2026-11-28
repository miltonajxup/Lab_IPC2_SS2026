/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto;

import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import ManejoDelAeropuerto.Usuarios.Administrador;
import ManejoDelAeropuerto.Usuarios.Gerente;
import ManejoDelAeropuerto.Usuarios.Operador;
import ManejoDelAeropuerto.Usuarios.PersonalAeropuerto;

/**
 *
 * @author millin-115
 */
public class GestorAeropuerto {
    
    private final ListaGenerica<Administrador> administradores;
    private final ListaGenerica<Gerente> gerentes;
    private final ListaGenerica<Operador> operadores;

    public GestorAeropuerto() {
        this.administradores = new ListaGenerica<>();
        this.gerentes = new ListaGenerica<>();
        this.operadores = new ListaGenerica<>();
    }

    public ListaGenerica<Administrador> getAdministradores() {
        return administradores;
    }

    public ListaGenerica<Gerente> getGerentes() {
        return gerentes;
    }

    public ListaGenerica<Operador> getOperadores() {
        return operadores;
    }
    
    public void inicializarUsuarios() {
        Administrador administrador1 = new Administrador("Administrador1", "CoAdministrador1");
        Administrador administrador2 = new Administrador("a", "c");
        Gerente gerente1 = new Gerente("Gerente1", "CoGerente1", "Boing111");
        Gerente gerente2 = new Gerente("g", "c", "Boing111");
        Operador operador1 = new Operador("Operador1", "CoOperador1", "Boing111", "Heathrow");
        Operador operador2 = new Operador("o", "c", "Boing111", "Haneda");
        
        administradores.agregarElemento(administrador1);
        administradores.agregarElemento(administrador2);
        gerentes.agregarElemento(gerente1);
        //gerentes.agregarElemento(gerente2);
        operadores.agregarElemento(operador1);
        operadores.agregarElemento(operador2);
    }
    
    public void agregarUsuario(ListaGenerica<PersonalAeropuerto> lista, PersonalAeropuerto nuevo) throws CreacionDeElementoException, ListaException {
        for (int i = 0; i < lista.getTamaño(); i++) {
            if (nuevo.getUsuario().equals(lista.getContenido(i).getUsuario())) {
                throw new CreacionDeElementoException("Ya existe un usuario con este nombre");
            }
        }
        lista.agregarElemento(nuevo);
    }
    
}
