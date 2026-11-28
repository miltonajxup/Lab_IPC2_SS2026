
package Buscaminas.Backend;

import java.util.Random;

public class EstablecerTablero {
    
    private String nombre;
    private int cantBombas;
    private int columnas;
    private int filas;
    private int casillaEnX;
    private int casillaEnY;
    private int[][] tablero;
    private int[][] ubicacionesBombas;
    
    public EstablecerTablero(String nombre, int cantBombas, int columna, int fila){
        this.nombre = nombre;
            this.cantBombas = cantBombas;
            this.columnas = columna;
            this.filas = fila;
    }
    
    public String getNombre(){
        return nombre;
    }
    public int getCantBombas(){
        return cantBombas;
    }
    public int getColumnas(){
        return columnas;
    }
    public int getFilas(){
        return filas;
    }
    public int[][] getValoresTablero(){
        return tablero;
    }
    public int[][] getBombas(){
        return ubicacionesBombas;
    }
    
    public void asignarValoresATablero(){
        tablero = new int[filas][columnas];
        
        ubicacionesBombas = new int[cantBombas][2];
        int coordYOX;
        
        //Ubica aleatoriamente las bombas
        for(int i=0; i<cantBombas; i++){
            asignarNumeroAleatoio();
            while(tablero[casillaEnY][casillaEnX] == 9){
                asignarNumeroAleatoio();
            }
            tablero[casillaEnY][casillaEnX] = 9;
            coordYOX = 0;
            ubicacionesBombas[i][coordYOX] = casillaEnX;
            coordYOX = 1;
            ubicacionesBombas[i][coordYOX] = casillaEnY;
        }
        
        /*   Generador de bombas que se ajusta al tamaño del talbero
        int cantidadDeBombas = columnas + filas + (columnas+filas-10);
        ubicacionesBombas = new int[cantidadDeBombas][2];
        //Genera coordenadas aleatorias y coloca las bombas ahi
        for(int i=0; i<cantidadDeBombas; i++){
            asignarNumeroAleatoio();
            while (tablero[casillaEnY][casillaEnX] == 9) {
                asignarNumeroAleatoio();
            }
            tablero[casillaEnY][casillaEnX] = 9;
            coordYOX = 0;
            ubicacionesBombas[i][coordYOX] = casillaEnX;
            coordYOX = 1; 
            ubicacionesBombas[i][coordYOX] = casillaEnY;
        }
        */
        
        //Asigna numeros a las casillas segun las bombas que tenga cerca
        for(int i=0; i<filas; i++){
            for(int j=0; j<columnas; j++){
                if(tablero[i][j] != 9){
                    revisionDeCasillas(i, j);//Metodo que revisa 
                }
            }
        }
        
        //Imprime una referencia en consola para saber donde estan las bombas
        System.out.println("nombre "+nombre);
        for(int i=0; i<filas; i++){
            for(int j=0; j<columnas; j++){
                System.out.print("["+tablero[i][j]+"]");
            }
            System.out.println();
        }
        System.out.println();
        
    }
    
    private void asignarNumeroAleatoio(){
        Random random = new Random();
        casillaEnY = random.nextInt(filas);
        casillaEnX = random.nextInt(columnas);
    }
    
    private void revisionDeCasillas(int posicionY, int posicionX){
        int contador = 0;
        
        //Revisa en la casilla actual cuantas bombas tiene en las 8 posiciones al rededor
        for(int i=-1; i<2; i++){
            for(int j=-1; j<2; j++){
                if (i != 0 || j != 0){
                    try{
                        if(tablero[posicionY+i][posicionX+j] == 9){
                            contador++;
                        }
                    }catch(ArrayIndexOutOfBoundsException e){
                    }
                }
            }
        }
        //Le da un valor a la casilla segun el numero de bombas al rededor
        try{
            tablero[posicionY][posicionX] = contador;
        }catch(ArrayIndexOutOfBoundsException e){
            
        }
    }
}
