
package Juegos;

import Jugadores.ListaDeJugadores;
import Jugadores.SubMenuJugadores;
import java.util.Random;
import java.util.Scanner;

public class AdivinaElNumero {
    
    private int vecesIniciadas;
    private ListaDeJugadores lista;
    private String jugadoresOrdenados[][];
    private int jugadoresPartida;
    private int intentosPorJugador;
    private int rangoNumSecreto;
    private int numeroSecreto;
    private int partidasComenzadas;
    private int jugadoresTotalesDeCarreras;
    
    
    public AdivinaElNumero (ListaDeJugadores listaJugadores){
        vecesIniciadas = 0;
        partidasComenzadas = 0;
        jugadoresTotalesDeCarreras = 0;
        this.lista = listaJugadores;
    }
    
    public int getVecesIniciadasAdivinar(){
        return vecesIniciadas;
    }
    public int getPartidasComenzadas(){
        return partidasComenzadas;
    }
    public int getJugadoresEnPartida() {
        return jugadoresTotalesDeCarreras;
    }
    
    public void setJugadoresPartida(int jugador, String eleccionJugador, int posicionJugador){
        jugadoresOrdenados[0][jugador] = eleccionJugador;
        jugadoresOrdenados[2][jugador] = String.valueOf(posicionJugador);
    }
    
    public void jugarAdivinaNumero(){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        char continuar;
        int jugadoresMaximos = 0;
        vecesIniciadas++;
        
        jugadoresPartida = 0;
        do {
            continuar = ' ';
            // Revisa si hay por 5 jugadores, sino tiene ese numero como maximo
            for (int i = 0; i < lista.getJugadores().length; i++) {
                if(lista.getJugadores()[i] == null){
                    if (i < 5) {
                        jugadoresMaximos = i;
                    } else if (i >= 5) {
                        jugadoresMaximos = 5;
                    }
                    break;
                }
            }
            if (lista.getJugadores()[0] == null) {
                jugadoresMaximos = 1;
            }
            
            do {            
                try {
                    System.out.println("Ingresa cuantos jugadores habran en la partida (hasta "+jugadoresMaximos+" max)");
                    System.out.println("Ingresa '0' para volver al menu principal");
                    jugadoresPartida = Integer.parseInt(scanner.nextLine());
                    if (jugadoresPartida < 0){
                        System.out.println("Tiene que ser al menos un jugador");
                    } else if (jugadoresPartida == 0) {
                        return;
                    } else if (jugadoresPartida > jugadoresMaximos){
                        System.out.println("No puedes escoger mas jugadores que los usuarios existentes");
                    }
                } catch (NumberFormatException e) {
                }
            } while (jugadoresPartida < 1 || jugadoresPartida > jugadoresMaximos);
            
            /**
             * En '0' se ubican las posiciones 
             * En '1' se ubican los colores (tipo)
             * En '2' se ubican los iteradores originales
             * En '3' se ubica la cantidad de numero de intentos
             */
            jugadoresOrdenados = new String[4][jugadoresPartida];
            
            SubMenuJugadores subMenu = new SubMenuJugadores(lista, this, jugadoresPartida);
            if (subMenu.subMenu()) {
                return;
            }
            
            partidasComenzadas++;
            jugadoresTotalesDeCarreras += jugadoresPartida;
            
            inicializarMarcador();
            
            reordenadoAleatorio();
            
            eleccionDeDificultad();
            numeroSecreto = random.nextInt(1, (rangoNumSecreto+1));
            
            System.out.println("""
                               Tienes la opcion de regresar al menu, al ingresar '-5' 
                               Presiona 'ENTER' para comenzar la partida""");
            scanner.nextLine();
            
            partida();
            
            System.out.println("""
                                                Si quieres volver a jugar, ingresa:
                               
                                    s = volver a jugar      Cualquier Tecla = volver al menu Principal""");
            try {
                continuar = scanner.nextLine().toLowerCase().charAt(0);
            } catch (StringIndexOutOfBoundsException e) {
            }
        } while (continuar == 's');
    }
    
    private void partida(){
        Scanner scanner = new Scanner(System.in);
        
        int intentoDeNumero = 0;
        int cantidadDeIntentos;
        for (int i = 0; i < intentosPorJugador; i++) {
            for (int j = 0; j < jugadoresPartida; j++) {
                cantidadDeIntentos = Integer.parseInt(jugadoresOrdenados[3][j]);
                cantidadDeIntentos++;
                jugadoresOrdenados[3][j] = String.valueOf(cantidadDeIntentos);
                System.out.println(jugadoresOrdenados[0][j]+" es tu turno para adivinar el numero, ingresa tu opcion       Numero De Intento: "+jugadoresOrdenados[3][j]);
                System.out.println();
                do {
                    try {
                        intentoDeNumero = Integer.parseInt(scanner.nextLine());
                        if (intentoDeNumero == -111) {
                            System.out.println(numeroSecreto);
                        }
                        if (intentoDeNumero == -5) {
                            return;
                        }
                        if (intentoDeNumero < 1 || intentoDeNumero > rangoNumSecreto) {
                            System.out.println("Solo puedes ingresar un numero entre 1 y "+rangoNumSecreto);
                        } 
                    } catch (NumberFormatException e) {
                        System.out.println("Solo puedes ingresar numeros");
                        
                    }
                } while (intentoDeNumero < 1 || intentoDeNumero > rangoNumSecreto);
                if (intentoDeNumero == numeroSecreto) {
                    int iteradorOriginar = Integer.parseInt(jugadoresOrdenados[2][j]);
                    System.out.println("El numero secreto es : "+numeroSecreto);
                    System.out.println("Y el jugador "+jugadoresOrdenados[0][j]+" lo ha encontrado y es el Ganador");
                    System.out.println("Edad : "+lista.getJugadores()[iteradorOriginar].getEdad());
                    System.out.println("Username : "+lista.getJugadores()[iteradorOriginar].getUsername());
                    lista.getJugadores()[iteradorOriginar].registrarPuntosAdivinarNumero(Integer.parseInt(jugadoresOrdenados[3][j]));
                    break;
                }
            }
            if (intentoDeNumero == numeroSecreto) {
                break;
            }
        }
        if(intentoDeNumero != numeroSecreto) {
            System.out.println("No se pudo descubrir el numero secreto, este es : "+numeroSecreto);
        }
        System.out.println("\nPresiona 'ENTER' para continuar");
        scanner.nextLine();
    }
    
    private void eleccionDeDificultad(){
        Scanner scanner = new Scanner(System.in);
        int dificultad = 0;
            
        do {
            try {
                System.out.println("""
                                   Elige una dificultad para la partida
                                   1. Facil (10 intentos, numero maximo: 50)
                                   2. Medio (8 intentos, numero maximo: 75)
                                   3. Dificil (5 intentos, numero Maximo: 100)
                                   """);
                dificultad = Integer.parseInt(scanner.nextLine());
                if(dificultad < 1 || dificultad > 3){
                    System.out.println("Elige una opcion entre 1 y 3");
                }
            } catch (NumberFormatException e) {
            }
        } while (dificultad < 1 || dificultad > 3);

        if (dificultad == 1) {
            rangoNumSecreto = 50;
            intentosPorJugador = 10;
        } else if (dificultad == 2) {
            rangoNumSecreto = 75;
            intentosPorJugador = 8;
        } else if (dificultad == 3) {
            rangoNumSecreto = 100;
            intentosPorJugador = 5;
        }
    }
    
    private void reordenadoAleatorio(){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int probabilidad;
        String posicionAuxiliar;
        String iteradorOriginal;
        for (int i = 0; i < jugadoresPartida-1; i++) {
            probabilidad = random.nextInt(i, jugadoresPartida);
            posicionAuxiliar = jugadoresOrdenados[0][i];
            jugadoresOrdenados[0][i] = jugadoresOrdenados[0][probabilidad];
            jugadoresOrdenados[0][probabilidad] = posicionAuxiliar;
            iteradorOriginal = jugadoresOrdenados[2][i];
            jugadoresOrdenados[2][i] = jugadoresOrdenados[2][probabilidad];
            jugadoresOrdenados[2][probabilidad] = iteradorOriginal;
        }
        
        System.out.println("El orden de los jugadores sera el siguiente");
        for (int i = 0; i < jugadoresPartida; i++) {
            System.out.println((i+1)+". "+jugadoresOrdenados[0][i]);
        }
        System.out.println("\nPresiona 'ENTER' para continuar");
        scanner.nextLine();
    }
    
    private void inicializarMarcador(){
        for (int i = 0; i < jugadoresPartida; i++) {
            jugadoresOrdenados[3][i] = "0";
        }
    }
    
}
