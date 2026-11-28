
package com.mycompany.practica1_ss;

import Jugadores.ListaDeJugadores;
import Juegos.TresEnRaya;
import Juegos.Carreras;
import Juegos.AdivinaElNumero;

public class Practica1_SS {
    
    public static void main(String[] args) {
        
        ListaDeJugadores listaJugadores = new ListaDeJugadores(5);
        TresEnRaya tresEnRaya = new TresEnRaya(listaJugadores);
        Carreras carreras = new Carreras(listaJugadores);
        AdivinaElNumero adivinaNumero = new AdivinaElNumero(listaJugadores);
        MenuPrincipal menuPrincipal = new MenuPrincipal(listaJugadores, tresEnRaya, carreras, adivinaNumero);
        
        if(args.length > 0){
            inicializador(args[0], menuPrincipal, listaJugadores, tresEnRaya, carreras, adivinaNumero);
        } else {
            menuPrincipal.Menu();
        }
    }
    
    public static void inicializador(String juego, MenuPrincipal menuPrincipal, ListaDeJugadores listaJugadores, TresEnRaya tresEnRaya, Carreras carreras, AdivinaElNumero adivinarNumero) {
        juego = juego.toLowerCase();
        
        switch (juego) {
            case "totito":
                tresEnRaya.jugarTresEnRaya();
                break;
            case "carreras":
                carreras.jugarCarreras();
                break;
            case "adivina":
                adivinarNumero.jugarAdivinaNumero();
                break;
            default :
                System.out.println("No se reconocio el juego. Iniciando el Menu Principal");
        }
        
        menuPrincipal.Menu();
        
    }
    
}
