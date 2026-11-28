
package Jugadores;;

public class ListaDeJugadores {
    
    private Jugador[] jugadores;
    
    public ListaDeJugadores (int espacioInicial) {
        jugadores = new Jugador[espacioInicial];
    }
    
    public Jugador[] getJugadores() {
        return jugadores;
    }
    
    public void agregarEspacios(){
        Jugador[] jugadoresAuxiliar = new Jugador[jugadores.length];
        for(int i=0; i<jugadores.length; i++){
            jugadoresAuxiliar[i] = jugadores[i];
        }
        jugadores = null;
        jugadores = new Jugador[jugadoresAuxiliar.length+2];
        for(int i=0; i<jugadoresAuxiliar.length; i++){
            jugadores[i] = jugadoresAuxiliar[i];
        }
    }
    
}
