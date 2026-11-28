
package Jugadores;

public class Jugador {
    
    private String jugador;
    private int edad;
    private String username;
    private int victoriasTotito;
    private int derrotasTotito;
    private int posicionesCarreras[];
    private int puntosAdivinarNumero;
    private int intentosTotales;
    private int marcadorAdivinarNum[];
    
    public Jugador (){
        victoriasTotito = 0;
        posicionesCarreras = new int[4];
        puntosAdivinarNumero = 0;
        intentosTotales = 0;
        marcadorAdivinarNum = new int[2];
    }
    
    public void setJugador(String jugador) {
        this.jugador = jugador;
    }
    public String getJugador(){
        return jugador;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    public int getEdad(){
        return edad;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    public String getUsername(){
        return username;
    }
    
    public void setVictoriasTotito(){
        victoriasTotito ++;
    }
    public int getVictoriasTotito(){
        return victoriasTotito;
    }

    public int getDerrotasTotito() {
        return derrotasTotito;
    }
    public void setDerrotasTotito() {
        this.derrotasTotito++;
    }
    
    public void setPodioCarreras(int posicion){
        posicionesCarreras[posicion]++;
    }
    public int[] getMarcadorCarreras(){
        return posicionesCarreras;
    }
    
    public int getPuntosAdivinarNum(){
        return puntosAdivinarNumero;
    }
    
    public int getIntentosTotales() {
        return intentosTotales;
    }
    
    public int[] getMarcadorAdivinar() {
        return marcadorAdivinarNum;
    }
    
    public void registrarPuntosAdivinarNumero(int intentos){
        numeroDeVictoria();
        intentosTotales += intentos;
        marcadorAdivinarNum[puntosAdivinarNumero] = intentos;
        puntosAdivinarNumero++;
        ampliarEspacios();
    }
    
    private void numeroDeVictoria() {
        // Busca el siguiente espacio disponible
        for (int i = 0; i < marcadorAdivinarNum.length; i++) {
            if (marcadorAdivinarNum[i] == 0) {
                puntosAdivinarNumero = i;
                break;
            }
        }
    }
    
    private void ampliarEspacios() {
        int arregloTemporal[];
        if ((puntosAdivinarNumero+1) == marcadorAdivinarNum.length) {
            arregloTemporal = marcadorAdivinarNum;
            marcadorAdivinarNum = null;
            marcadorAdivinarNum = new int[arregloTemporal.length+2];
            for (int i = 0; i < arregloTemporal.length; i++) {
                marcadorAdivinarNum[i] = arregloTemporal[i];
            }
        }
    }
    
    
}
