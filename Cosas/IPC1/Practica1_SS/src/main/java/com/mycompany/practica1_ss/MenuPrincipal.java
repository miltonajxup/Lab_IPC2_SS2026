
package com.mycompany.practica1_ss;

import Jugadores.ListaDeJugadores;
import Juegos.TresEnRaya;
import Juegos.Carreras;
import Juegos.AdivinaElNumero;
import java.util.Scanner;

public class MenuPrincipal {
    
    private ListaDeJugadores listaJugadores;
    private TresEnRaya tresEnRaya;
    private Carreras carreras;
    private AdivinaElNumero adivinaNumero;
    
    public MenuPrincipal (ListaDeJugadores listaJugadores, TresEnRaya tresEnRaya, Carreras carreras, AdivinaElNumero adivinaNumero){
        this.listaJugadores = listaJugadores;
        this.tresEnRaya = tresEnRaya;
        this.carreras = carreras;
        this.adivinaNumero = adivinaNumero;
    }
    
    public void Menu () {
        Scanner scanner = new Scanner(System.in);
        boolean mantenerMenu = true;
        
        Reportes reportes = new Reportes(listaJugadores, tresEnRaya, carreras, adivinaNumero);
        
        do {            
            int opcion = 0;
            System.out.println("""
                               Escoge una opcion de juego ingresando el numero
                               ____________________________
                               |        Menu              |
                               |--------------------------|
                               | 1. Tres en Raya          |
                               | 2. Carreras              |
                               | 3. Adivida el Numero     |
                               | 4. Reportes              |
                               | 5. Salir                 |
                               |__________________________|""");
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("No puedes ingresar letras, ingresa un numero");
            }
            if (opcion<1 || opcion>5){
                System.out.println("Escoge una opcion valida");
            } else if (opcion == 1) {
                tresEnRaya.jugarTresEnRaya();
            } else if (opcion == 2) {
                carreras.jugarCarreras();
            } else if (opcion == 3) {
                adivinaNumero.jugarAdivinaNumero();
            } else if (opcion == 4) {
                reportes.mostrarReportes();
            } else if (opcion == 5){
                char terminarPrograma = ' ';
                System.out.println("""
                                         Seguro que quieres salir? Ingresa:
                                   s : para confirmar   cualquier tecla : cancelar""");
                try {
                    terminarPrograma = scanner.nextLine().toLowerCase().charAt(0);
                } catch (StringIndexOutOfBoundsException e) {
                }
                if(terminarPrograma == 's'){
                    mantenerMenu = false;
                }
            }
            
        } while (mantenerMenu);
    }
    
}
