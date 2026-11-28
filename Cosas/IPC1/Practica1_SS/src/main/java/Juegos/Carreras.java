
package Juegos;

import Jugadores.ListaDeJugadores;
import Jugadores.SubMenuJugadores;
import java.util.Random;
import java.util.Scanner;

public class Carreras {
    
    private int vecesIniciadas;
    private ListaDeJugadores lista;
    private String[][] pistas;
    private String[][] jugadoresOrdenados;
    private boolean jugadorComputadora;
    private int meta;
    private boolean ganador;
    private int jugadoresPartida;
    private int partidasComenzadas;
    private int jugadoresTotalesDeCarreras;
    private String[][] espacios;
    
    public Carreras(ListaDeJugadores listaJugadores) {
        vecesIniciadas = 0;
        partidasComenzadas = 0;
        jugadoresTotalesDeCarreras = 0;
        this.lista = listaJugadores;
    }
    
    public int getVecesIniciadasCarreras(){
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
    
    public void jugarCarreras(){
        Scanner scanner = new Scanner(System.in);
        char continuar;
        int jugadoresMaximos = 0;
        vecesIniciadas++;
        
        jugadoresPartida = 0;
        do {
            continuar = ' ';
            // Revisa si hay por 4 jugadores, sino tiene ese numero como maximo
            for (int i = 0; i < lista.getJugadores().length; i++) {
                if(lista.getJugadores()[i] == null){
                    if (i < 4) {
                        jugadoresMaximos = i;
                    } else if (i >= 4) {
                        jugadoresMaximos = 4;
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
            
            if(jugadoresPartida == 1){
                jugadorComputadora = true;
                jugadoresPartida = 2;
            }
            
            // En '0' se ubican las posiciones 
            // En '1' se ubican los colores (tipo)
            // En '2' se ubican los iteradores originales
            // En '3' se ubican las posiciones en el mapa
            // En '4' se ubican los podios de los jugadores
            jugadoresOrdenados = new String[5][jugadoresPartida];
            
            SubMenuJugadores subMenu;
            if (!jugadorComputadora) {
                subMenu = new SubMenuJugadores(lista, this, jugadoresPartida);
            } else {
                subMenu = new SubMenuJugadores(lista, this, 1);
                jugadoresOrdenados[0][1] = "Computadora";
                jugadoresOrdenados[2][1] = String.valueOf(1);
            }
            
            if (subMenu.subMenu()) {
                return;
            }
            
            partidasComenzadas++;
            jugadoresTotalesDeCarreras += jugadoresPartida;
            
            if (jugadorComputadora) {
                jugadoresTotalesDeCarreras -= 1;
            }
            
            reordenadoAleatorio();
            
            eleccionDeColor();
            
            eleccionDePista();
            
            System.out.println("""
                               La carrera esta por comenzar presiona 'ENTER' para comenzar
                               Recuerda que puedes escribir 'regresar' para volver al menu""");
            scanner.nextLine();

            partida();
            
            if (jugadorComputadora) {
                jugadorComputadora = false;
            }
            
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
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int modificadorTrampaBust;
        int posicion;
        int posicionAnterior;
        int dado1;
        int dado2;
        int avance;
        int carreraCompletada = 0;
        int podio = -1;
        int ganadoresRonda;
        String color;
        String finColor = "\u001B[0m";
        String regresar;
        
        while (!ganador) {
            ganadoresRonda = 0;
            for (int i = 0; i < jugadoresPartida; i++) {
                color = jugadoresOrdenados[1][i];
                if(Integer.parseInt(jugadoresOrdenados[3][i]) < meta){
                    System.out.println("\nEs el turno de "+color+jugadoresOrdenados[0][i]+finColor);
                    System.out.println("Presiona 'ENTER' para tirar los dados");
                    regresar = scanner.nextLine().toLowerCase();
                    if ("regresar".equals(regresar)){
                        return;
                    }
                    dado1 = random.nextInt(1, 7);
                    dado2 = random.nextInt(1, 7);
                    avance = dado1 + dado2;
                    System.out.println("Dado 1: "+dado1);
                    System.out.println("Dado 2: "+dado2);
                    modificadorTrampaBust = random.nextInt(100);
                    if(modificadorTrampaBust < 20) {
                        // Se efectuará una trampa
                        System.out.println("Te acabas de encontrar con una Trampa, avanzaras la mitad de las casillas");
                        avance /= 2;
                    } else if (modificadorTrampaBust > 80) {
                        // Se efectuará un Burst
                        System.out.println("Te acabas de encontrar con un Burst, avanzaras la mitad de casillas de forma adicional");
                        avance = (avance/2) + avance;
                    }
                    System.out.println("Se avanzara un total de :"+avance+" de casillas\n");
                    posicionAnterior = Integer.parseInt(jugadoresOrdenados[3][i]);
                    posicion = posicionAnterior + avance;
                    if (posicion > meta) {
                        posicion = meta;
                    }
                    jugadoresOrdenados[3][i] = String.valueOf(posicion);
                    pistas[i][pistas[0].length-1] = "Posicion : "+jugadoresOrdenados[3][i];
                    pistas[i][posicion+2] = color+jugadoresOrdenados[0][i].charAt(0)+finColor+" ";
                    pistas[i][posicionAnterior+2] = "- ";
                    imprimirMapa();
                } else if (Integer.parseInt(jugadoresOrdenados[3][i]) >= meta && jugadoresOrdenados[4][i] == null){
                    carreraCompletada++;
                    if (ganadoresRonda < 1) {
                        podio++;
                    }
                    jugadoresOrdenados[4][i] = String.valueOf(podio);
                    ganadoresRonda++;
                }
            }
            if (carreraCompletada == jugadoresPartida){
                ganador = true;
            }
        }
        ganador = false;
        
        int podioDelJugador;
        int mismoPodio;
        System.out.println("\nLas posiciones son: ");
        for (int i = 0; i < jugadoresPartida; i++) {
            mismoPodio = 0;
            for (int j = 0; j < jugadoresPartida; j++) {
                podioDelJugador = Integer.parseInt(jugadoresOrdenados[4][j]);
                if (podioDelJugador == i && mismoPodio < 1){
                    System.out.println((i+1)+". "+jugadoresOrdenados[0][j]);
                    mismoPodio++;
                } else if (podioDelJugador == i && mismoPodio > 0) {
                    System.out.println("   "+jugadoresOrdenados[0][j]);
                }
            }
        }
        
        int iteradorOriginal;
        for (int i = 0; i < jugadoresPartida; i++) {
            iteradorOriginal = Integer.parseInt(jugadoresOrdenados[2][i]);
            podioDelJugador = Integer.parseInt(jugadoresOrdenados[4][i]);
            if (!jugadorComputadora){
                lista.getJugadores()[iteradorOriginal].setPodioCarreras(podioDelJugador);
            } else if (!"Computadora".equals(jugadoresOrdenados[0][i])) {
                lista.getJugadores()[iteradorOriginal].setPodioCarreras(podioDelJugador);
            }
        }
        
        System.out.println("\nPresiona 'ENTER' para continuar");
        scanner.nextLine();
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
    
    private void eleccionDePista(){
        Scanner scanner = new Scanner(System.in);
        int eleccionPista = 0;
        String finColor = "\u001B[0m";
        do {            
            try {
                System.out.println("""
                                   Elige una de las pistas para utilizar en la partida
                                   1. Corta
                                   2. Mediana
                                   3. Larga""");
                eleccionPista = Integer.parseInt(scanner.nextLine());
                if(eleccionPista < 1 || eleccionPista > 3){
                    System.out.println("Escoge una opcion entre 1 y 3");
                }
            } catch (NumberFormatException e) {
            }
        } while (eleccionPista < 1 || eleccionPista > 3);
        
        int columnasAdicionales = 5;
        if(eleccionPista == 1){
            meta = 15;
            eleccionPista = meta + columnasAdicionales;
        } else if (eleccionPista == 2){
            meta = 35;
            eleccionPista = meta + columnasAdicionales;
        } else if (eleccionPista == 3){
            meta = 50;
            eleccionPista = meta + columnasAdicionales;
        }
        
        pistas = new String[jugadoresPartida][eleccionPista];
        
        String color;
        espacios = new String[jugadoresPartida][];
        for (int i = 0; i < jugadoresPartida; i++) {
            color = jugadoresOrdenados[1][i];
            for (int j = 0; j < pistas[0].length; j++) {
                if (j == 0){
                    pistas[i][j] = color+jugadoresOrdenados[0][i]+finColor+":";
                } else if (j == 1){
                    int espaciosAgregar = 11-jugadoresOrdenados[0][i].length();
                    if (espaciosAgregar <= 0) {
                        espaciosAgregar = 0;
                    }
                    espacios[i] = new String[espaciosAgregar];
                    for (int k = 0; k < espaciosAgregar; k++) {
                        espacios[i][k] = " ";
                    }
                } else if (j == 2) {
                    pistas[i][j] = color+jugadoresOrdenados[0][i].charAt(0)+finColor+" ";
                } else if (j == pistas[0].length-2){
                    pistas[i][j] = "    ";
                } else if (j == pistas[0].length-1){
                    jugadoresOrdenados[3][i] = "0";
                    pistas[i][j] = "Posicion : "+jugadoresOrdenados[3][i];
                } else {
                    pistas[i][j] = "- ";
                }
            }
        }
        imprimirMapa();
        System.out.println("Presiona 'ENTER' para continuar");
        scanner.nextLine();
    }
    
    private void imprimirMapa(){
        for (int i = 0; i < pistas.length; i++) {
            for (int j = 0; j < pistas[0].length; j++) {
                if (j == 1) {
                    for (int k = 0; k < espacios[i].length; k++) {
                        System.out.print(espacios[i][k]);
                    }
                } else {
                    System.out.print(pistas[i][j]);
                }
            }
            System.out.println();
        }
    }
    
    private void eleccionDeColor(){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        for (int i = 0; i < jugadoresPartida; i++) {
            int eleccionAuto = 0;
            if (!jugadorComputadora && !"Computadora".equals(jugadoresOrdenados[0][i])){
                System.out.println("Escoge entre los distintos autos que hay para "+jugadoresOrdenados[0][i]);
                System.out.println("""
                                   1. Rojo
                                   2. Amarillo 
                                   3. Celeste
                                   """);
                try {
                    eleccionAuto = Integer.parseInt(scanner.nextLine());
                    if(eleccionAuto < 1 || eleccionAuto > 3){
                        i--;
                        System.out.println("Tienes que elegir una opcion de 1 a 3");
                    }
                } catch (NumberFormatException e) {
                    i--;
                    System.out.println("Tienes que ingresar un numero");
                }
            } else {
                eleccionAuto = random.nextInt(1,4);
            }
            if(eleccionAuto == 1){
                jugadoresOrdenados[1][i] = "\033[31m";
            } else if (eleccionAuto == 2){
                jugadoresOrdenados[1][i] = "\033[33m";
            } else if (eleccionAuto == 3){
                jugadoresOrdenados[1][i] = "\033[36m";
            }
        }
    }
    
    
}
