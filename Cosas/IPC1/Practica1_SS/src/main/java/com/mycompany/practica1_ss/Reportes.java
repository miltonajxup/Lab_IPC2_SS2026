
package com.mycompany.practica1_ss;

import Jugadores.ListaDeJugadores;
import Juegos.TresEnRaya;
import Juegos.Carreras;
import Juegos.AdivinaElNumero;
import java.util.Scanner;

public class Reportes {
    
    private ListaDeJugadores lista;
    private TresEnRaya tresEnRaya;
    private Carreras carreras;
    private AdivinaElNumero adivinarNumero;
    private int cantidadUsuarios;
    
    public Reportes(ListaDeJugadores listaJugadores, TresEnRaya tresEnRaya, Carreras carreras, AdivinaElNumero adivinarNumero){
        this.lista = listaJugadores;
        this.tresEnRaya = tresEnRaya;
        this.carreras = carreras;
        this.adivinarNumero = adivinarNumero;
    }
    
    public void mostrarReportes(){
        Scanner scanner = new Scanner(System.in);
        calcularCantidadJugadores();
        String salir;
        System.out.println("""
                               -----  REPORTES  -----
                           
                           Jugadores registrados
                           """);
        for (int i = 0; i < cantidadUsuarios; i++) {
            System.out.println((i+1)+". Nombre : "+lista.getJugadores()[i].getJugador());
            System.out.println("   Edad : "+lista.getJugadores()[i].getEdad());
            System.out.println("   Username : "+lista.getJugadores()[i].getUsername()+"\n");
        }
        System.out.println("""
                           
                               -----  Reportes Generales    -----  
                           
                           Veces que se ha iniciado un juego 
                           """);
        System.out.println("Tres En Raya : "+tresEnRaya.getVecesIniciadasTotito());
        System.out.println("Carreras : "+carreras.getVecesIniciadasCarreras());
        System.out.println("Adivina el Numero Secreto : "+adivinarNumero.getVecesIniciadasAdivinar()+"\n");
        System.out.println("Promedio de Jugadores por Partida ");
        System.out.println("Tres En Raya : "+promedioTotito());
        System.out.println("Carreras : "+calcularPromedio(1));
        System.out.println("Adivinar el Numero Secreto : "+calcularPromedio(2));
        
        System.out.println("\n\nPresiona 'ENTER' para ver mas o ingresa 'salir' para volver al menu pricipal");
        salir = scanner.nextLine().toLowerCase();
        if ("salir".equals(salir)) {
            return;
        }
        
        System.out.println("    -----  Reportes de Tres En Raya    -----   \n");
        System.out.println("Partidas Ganadas");
        for (int i = 0; i < cantidadUsuarios; i++) {
            System.out.println((i+1)+". "+lista.getJugadores()[i].getJugador()+" : "+lista.getJugadores()[i].getVictoriasTotito());
        }
        System.out.println("\nPartidas Perdidas");
        for (int i = 0; i < cantidadUsuarios; i++) {
            System.out.println((i+1)+". "+lista.getJugadores()[i].getJugador()+" : "+lista.getJugadores()[i].getDerrotasTotito());
        }
        System.out.println("\n\nPresiona 'ENTER' para ver mas o ingresa 'salir' para volver al menu pricipal");
        salir = scanner.nextLine().toLowerCase();
        if ("salir".equals(salir)) {
            return;
        }
        
        System.out.println("    -----  Reportes de Carreas    -----  \n");
        for (int i = 0; i < cantidadUsuarios; i++) {
            System.out.println("Podios "+lista.getJugadores()[i].getJugador());
            for (int j = 0; j < lista.getJugadores()[i].getMarcadorCarreras().length; j++) {
                System.out.println((j+1)+".   : "+lista.getJugadores()[i].getMarcadorCarreras()[j]);
            }
            System.out.println();
        }
        System.out.println("Presiona 'ENTER' para ver mas o ingresa 'salir' para volver al menu pricipal");
        salir = scanner.nextLine().toLowerCase();
        if ("salir".equals(salir)) {
            return;
        }
        
        System.out.println("    -----  Reportes de Adivinar el Numero Secreto    -----  \n");
        for (int i = 0; i < cantidadUsuarios; i++) {
            System.out.println("Cantidad De Victorias de "+lista.getJugadores()[i].getJugador()+" : "+lista.getJugadores()[i].getPuntosAdivinarNum());
            if (lista.getJugadores()[i].getPuntosAdivinarNum() > 0) {
                System.out.println("     Intentos totales al ganar "+lista.getJugadores()[i].getIntentosTotales());
                for (int j = 0; j < lista.getJugadores()[i].getPuntosAdivinarNum(); j++) {
                    System.out.println("     Victoria "+(j+1)+" : con "+lista.getJugadores()[i].getMarcadorAdivinar()[j]+" intentos");
                }
            }
            System.out.println();
        }
        
        
        System.out.println("Presiona 'ENTER' para volver al menu");
        scanner.nextLine();
    }
    
    private void calcularCantidadJugadores(){
        for (int i = 0; i < lista.getJugadores().length; i++) {
            if(lista.getJugadores()[i] == null){
                cantidadUsuarios = i;
                break;
            }
        }
    }
    
    private int promedioTotito(){
        int promedioTotito = 0;
        if (tresEnRaya.getVecesIniciadasTotito() > 0) {
            promedioTotito = 2;
        }
        return promedioTotito;
    }
    
    private int calcularPromedio(int promedioACalcular) {
        if (promedioACalcular == 1) {
            try {
                promedioACalcular = carreras.getJugadoresEnPartida()/carreras.getPartidasComenzadas();
            } catch (ArithmeticException e) {
                promedioACalcular = 0;
            }
        } else if (promedioACalcular == 2) {
            try {
                promedioACalcular = adivinarNumero.getJugadoresEnPartida()/adivinarNumero.getPartidasComenzadas();
            } catch (ArithmeticException e) {
                promedioACalcular = 0;
            }
        }
        return promedioACalcular;
    }
    
}
