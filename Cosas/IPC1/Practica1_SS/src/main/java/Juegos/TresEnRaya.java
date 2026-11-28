
package Juegos;

import Jugadores.ListaDeJugadores;
import Jugadores.SubMenuJugadores;
import java.util.Random;
import java.util.Scanner;

public class TresEnRaya {
    
    private int vecesIniciadas;
    private ListaDeJugadores lista;
    private String[][] tablero;
    private String[][] jugadoresOrdenados;
    private int[][] filaGanadora;
    private String ganador;
    private int dimensiones;
    private boolean empate;
    private int tirosX;
    private int tirosO;
    private String color;
    
    public TresEnRaya(ListaDeJugadores listaJugadores){
        vecesIniciadas = 0;
        this.lista = listaJugadores;
        
        // En '0' se situan las posiciones
        // En '1' se situan los simbolos
        // En '2' se situan los iteradores originales de los jugdores
        jugadoresOrdenados = new String[3][2];
    }
    
    public int getVecesIniciadasTotito(){
        return vecesIniciadas;
    }
    
    public void setJugadoresPartida(int jugador, String eleccionJugador, int posicionJugador){
        jugadoresOrdenados[0][jugador] = eleccionJugador;
        jugadoresOrdenados[2][jugador] = String.valueOf(posicionJugador);
    }
    
    public void jugarTresEnRaya(){
        
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        char continuar;
        vecesIniciadas ++;
        
        do {
            continuar = ' ';
            tirosX = 0;
            tirosO = 0;
            System.out.println("\nPara este juego se necesita de dos jugadores\nPresiona 'ENTER' para continuar");
            scanner.nextLine();
            
            SubMenuJugadores subMenu = new SubMenuJugadores(lista, this, 2);
            if (subMenu.subMenu()) {
                return;
            }
            
            boolean dimensionValida;
            System.out.println("De que dimensiones se jugara la partida? (Son dimensiones cuadradas)");
            do {                
                try {
                    dimensiones = Integer.parseInt(scanner.nextLine());
                    dimensionValida = true;
                    if(dimensiones < 3){
                        System.out.println("Las dimensiones tienen que ser como minimo de 3x3");
                        dimensionValida = false;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Solo puedes ingresar numeros");
                    dimensionValida = false;
                }
            } while (!dimensionValida);
            generacionDelTablero(dimensiones);
            filaGanadora = new int[dimensiones][2];
            
            int eleccionSimbolo = 0;
            System.out.println("Escoge los simbolos que usaran los jugadores");
            do {                
                System.out.println("1. "+jugadoresOrdenados[0][0]+" 'X'");
                System.out.println("   "+jugadoresOrdenados[0][1]+" 'O'\n");
                System.out.println("2. "+jugadoresOrdenados[0][1]+" 'X'");
                System.out.println("   "+jugadoresOrdenados[0][0]+" 'O'\n");
                try {
                    eleccionSimbolo = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    eleccionSimbolo = 0;
                }
                if(eleccionSimbolo == 1){
                    jugadoresOrdenados[1][0] = "X";
                    jugadoresOrdenados[1][1] = "O";
                } else if (eleccionSimbolo == 2){
                    jugadoresOrdenados[1][1] = "X";
                    jugadoresOrdenados[1][0] = "O";
                }
            } while (eleccionSimbolo < 1 || eleccionSimbolo > 2);
            
            String nombreAuxiliar;
            String iteradorAuxiliar;
            String simboloAuxiliar;
            int primerJugador = random.nextInt(1,101);
            if (primerJugador < 51){
                nombreAuxiliar = jugadoresOrdenados[0][0];
                simboloAuxiliar = jugadoresOrdenados[1][0];
                iteradorAuxiliar = jugadoresOrdenados[2][0];
                jugadoresOrdenados[0][0] = jugadoresOrdenados[0][1];
                jugadoresOrdenados[0][1] = nombreAuxiliar;
                jugadoresOrdenados[1][0] = jugadoresOrdenados[1][1];
                jugadoresOrdenados[1][1] = simboloAuxiliar;
                jugadoresOrdenados[2][0] = jugadoresOrdenados[2][1];
                jugadoresOrdenados[2][1] = iteradorAuxiliar;
            } 
            
            System.out.println("El primer jugador sera "+jugadoresOrdenados[0][0]);
            System.out.println("Y el segundo sera "+jugadoresOrdenados[0][1]);
            System.out.println("""
                               
                               Puedes regresar al menu si en el espacio de la coordenada 
                               'Letra' ingresas 'regresar'
                               Presiona 'ENTER' para comenzar""");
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
        int turno = 1;
        String jugadorEnTruno;
        char simbolo;
        String finColor = "\u001B[0m";
        String regresar;
        
        do{
            int coordNumero = 0;
            char coordLetra = (char)64;
            boolean error;
            
            imprimirMapa();
            turno = cambioDeTurno(turno);
            
            jugadorEnTruno = jugadoresOrdenados[0][turno];
            simbolo = jugadoresOrdenados[1][turno].charAt(0);
            System.out.println("\nIngresa las coordenadas donde colocaras tu simbolo, '"+color+simbolo+finColor+"' ingresando primero Letra y despues Numero");
            System.out.println("Turno de "+color+jugadorEnTruno+finColor+"\n");
            do {                
                System.out.println("Ingresa la coordenada en letra");
                try {
                    regresar = scanner.nextLine().toUpperCase();
                    if ("REGRESAR".equals(regresar)){
                        return;
                    }
                    coordLetra = regresar.charAt(0);
                    error = false;
                } catch (StringIndexOutOfBoundsException e) {
                    error = true;
                }
            } while ((int)coordLetra < 65 || (int)coordLetra > 64+dimensiones || error);
            boolean coordInvalida;
            do {                
                System.out.println("Ingresa la coordenada numero");
                try {
                    coordNumero = Integer.parseInt(scanner.nextLine());
                    coordInvalida = false;
                    if(coordNumero < 1 || coordNumero > dimensiones){
                        coordInvalida = true;
                    }
                } catch (NumberFormatException e) {
                    coordInvalida = true;
                }
            } while (coordInvalida);
            if(" - ".equals(tablero[coordNumero+2][(int)(coordLetra-62)])){
                tablero[coordNumero+2][(int)(coordLetra-62)] = " "+simbolo+" ";
            } else {
                System.out.println("""
                                   
                                   No puedes usar esta coordenada, porque ya esta siendo utilizada
                                   Presiona 'Enter' para continuar""");
                turno = cambioDeTurno(turno);
                
                if(simbolo == 'X'){
                    tirosX --;
                } else if (simbolo == 'O'){
                    tirosO --;
                }
                scanner.nextLine();
            }
            if(simbolo == 'X'){
                tirosX ++;
            } else if (simbolo == 'O'){
                tirosO ++;
            }
        } while (!verificacionDeVictoria('X') && !verificacionDeVictoria('O') && !verificacionEmpate());
        
        if (!verificacionEmpate()){
            pintarCoordenadas();
        }
        imprimirMapa();
        
        int iteradorOriginal = Integer.parseInt(jugadoresOrdenados[2][turno]);
        if(!empate){
            ganador = jugadoresOrdenados[0][turno];
            System.out.println("Felicidades ha ganado "+ganador);
            System.out.println("Edad : "+lista.getJugadores()[iteradorOriginal].getEdad());
            System.out.println("Username : "+lista.getJugadores()[iteradorOriginal].getUsername());
            lista.getJugadores()[iteradorOriginal].setVictoriasTotito();
            
            turno = cambioDeTurno(turno);
            iteradorOriginal = Integer.parseInt(jugadoresOrdenados[2][turno]);
            lista.getJugadores()[iteradorOriginal].setDerrotasTotito();
        } else {
            System.out.println("La partida termina en un Empate, ambos jugadores suman un punto");
            for (int i = 0; i < 2; i++) {
                iteradorOriginal = Integer.parseInt(jugadoresOrdenados[2][i]);
                lista.getJugadores()[iteradorOriginal].setVictoriasTotito();
            }
        }
        System.out.println("Presiona 'ENTER' para continuar");
        scanner.nextLine();
        
    }
    
    private int cambioDeTurno(int turno) {
        if(turno == 0){
            turno = 1;
            color = "\033[31m";
        } else {
            turno = 0;
            color = "\033[36m";
        }
        return turno;
    }
    
    private void generacionDelTablero(int magnitud){
        tablero = new String[magnitud+3][magnitud+5];
        for(int i=0; i<tablero.length; i++){
            for(int j=0; j<tablero[0].length; j++){
                if(i==0){
                    tablero[i][j] = "___";  
                }
                if(i==2){
                    tablero[i][j] = "---";
                }
                if(j==0 || j==2){
                    tablero[i][j] = "|";
                }
                if(i==1 && j>2){
                    tablero[i][j] = " "+generadorDeLetra(j)+" ";
                }
                if(j==1 && i>2){
                    tablero[i][j] = " "+(i-2)+" ";
                }
                if (j==(tablero[0].length-2)) {
                    tablero[i][j] = "          ";
                }
                if(j == (tablero[0].length-1)){
                    if (i == 0){
                        tablero[i][j] = "     Tiros";
                    }else if (i == 1){
                        tablero[i][j] = "Tiros X : "+tirosX;
                    } else if (i == 2){
                        tablero[i][j] = "Tiros O : "+tirosO;
                    } else if (i == 3){
                        tablero[i][j] = "Tiros Totales : "+(tirosX+tirosO);
                    } else {
                        tablero[i][j] = " ";
                    }
                } 
                
            }
        }
        
        for(int i=0; i<tablero.length; i++){
            for(int j=0; j<tablero[0].length-2; j++){
                if(tablero[i][j] == null){
                    tablero[i][j] = " - ";
                }
            }
        }
        
    }
    
    private char generadorDeLetra(int numeroLetra){
        char letra = (char)(numeroLetra + 62);
        return letra;
    }
    
    private void imprimirMapa(){
        
        // Se actualiza el marcador
        int ultimaColumna = (tablero[0].length-1);
        for (int i = 0; i < tablero.length; i++) {
            if (i == 0){
                tablero[i][ultimaColumna] = "     Tiros";
            }else if (i == 1){
                tablero[i][ultimaColumna] = "Tiros X : "+tirosX;
            } else if (i == 2){
                tablero[i][ultimaColumna] = "Tiros O : "+tirosO;
            } else if (i == 3){
                tablero[i][ultimaColumna] = "Tiros Totales : "+(tirosX+tirosO);
            } else {
                tablero[i][ultimaColumna] = " ";
            }
        }
        
        for(int i=0; i<tablero.length; i++){
            for(int j=0; j<tablero[0].length; j++){
                System.out.print(tablero[i][j]);
            }
            System.out.println();
        }
    }
    
    private boolean verificacionDeVictoria(char simbolo){
        for (int i = 3; i < tablero.length; i++) {
            for (int j = 3; j < tablero[0].length-2; j++) {
                if((" "+simbolo+" ").equals(tablero[i][j])){
                    if(busquedaHorizontal(i, j, simbolo)){
                        return true;
                    } else if (busquedaVertical(i, j, simbolo)){
                        return true;
                    } else if (busquedaEnDiagonal(i, j, simbolo)){
                        return true;
                    } else if (busquedaEnDiagonalAtras(i, j, simbolo)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    private boolean busquedaHorizontal(int i, int j, char simbolo){
        for(int k=0; k<dimensiones; k++){
            coordenadasAPintar(k, i, j+k);
            try {
                if(!(" "+simbolo+" ").equals(tablero[i][j+k])){
                    return false;
                }
            } catch (IndexOutOfBoundsException e) {
                return false;
            }
        }
        return true;
    }
    
    private boolean busquedaVertical(int i, int j, char simbolo){
        for(int k=0; k<dimensiones; k++){
            coordenadasAPintar(k, i+k, j);
            try {
                if(!(" "+simbolo+" ").equals(tablero[i+k][j])){
                    return false;
                }
            } catch (IndexOutOfBoundsException e) {
                return false;
            }
        }
        return true;
    }
    
    private boolean busquedaEnDiagonal(int i, int j, char simbolo){
        for(int k=0; k<dimensiones; k++){
            coordenadasAPintar(k, i+k, j+k);
            try {
                if(!(" "+simbolo+" ").equals(tablero[i+k][j+k])){
                    return false;
                }
            } catch (IndexOutOfBoundsException e) {
                return false;
            }
        }
        return true;
    }
    
    private boolean busquedaEnDiagonalAtras(int i, int j, char simbolo){
        for(int k=0; k<dimensiones; k++){
            coordenadasAPintar(k, i-k, j+k);
            try {
                if(!(" "+simbolo+" ").equals(tablero[i-k][j+k])){
                    return false;
                }
            } catch (IndexOutOfBoundsException e) {
                return false;
            }
        }
        return true;
    }
    
    private boolean verificacionEmpate(){
        for (int i = 2; i < tablero.length; i++) {
            for (int j = 2; j < tablero[0].length-2; j++) {
                if(" - ".equals(tablero[i][j])){
                    empate = false;
                    return false;
                }
            }
        }
        empate = true;
        return true;
    }
    
    private void coordenadasAPintar(int iterador, int coordI, int coordJ){
        filaGanadora[iterador][0] = coordI;
        filaGanadora[iterador][1] = coordJ;
    }
    
    private void pintarCoordenadas () {
        for (int i = 0; i < dimensiones; i++) {
            tablero[filaGanadora[i][0]][filaGanadora[i][1]] = "\033[42m"+tablero[filaGanadora[i][0]][filaGanadora[i][1]]+"\u001B[0m";
        }
    }
    
}
