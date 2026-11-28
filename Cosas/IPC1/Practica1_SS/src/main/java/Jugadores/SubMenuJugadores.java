
package Jugadores;

import Juegos.TresEnRaya;
import Juegos.Carreras;
import Juegos.AdivinaElNumero;
import java.util.Scanner;

public class SubMenuJugadores {
    
    private boolean volverAMenuPrincipal;
    private ListaDeJugadores lista;
    private TresEnRaya tresEnRaya;
    private Carreras carreras;
    private AdivinaElNumero adivinarNumero;
    private int[] jugadoresDePartida;
    private int opcionesDisponibles;
    
    
    public SubMenuJugadores(ListaDeJugadores listaJugadores, TresEnRaya tresEnRaya, int jugadoresDePartida){
        this.lista = listaJugadores;
        this.tresEnRaya = tresEnRaya;
        this.jugadoresDePartida = new int[jugadoresDePartida];
    }
    
    public SubMenuJugadores(ListaDeJugadores listaJugadores, Carreras carreras, int jugadoresDePartida){
        this.lista = listaJugadores;
        this.carreras = carreras;
        this.jugadoresDePartida = new int[jugadoresDePartida];
    }
    
    public SubMenuJugadores(ListaDeJugadores listaJugadores, AdivinaElNumero adivinarNumero, int jugadoresDePartida){
        this.lista = listaJugadores;
        this.adivinarNumero = adivinarNumero;
        this.jugadoresDePartida = new int[jugadoresDePartida];
    }
    
    public boolean subMenu(){
        
        boolean opciones;
        if (tresEnRaya != null && lista.getJugadores()[1] == null){
            if (lista.getJugadores()[0] == null){
                crearUsuario();
                crearUsuario();
            } else {
                crearUsuario();
            }
        }
        if ((carreras != null || adivinarNumero != null) && lista.getJugadores()[0] == null){
            crearUsuario();
        }
        
        do {            
            System.out.println("""
                               Puedes jugar con perfiles de Jugadores o crear Nuevos
                               1. Crear Ususario nuevo""");
            for (int i = 0; i < lista.getJugadores().length; i++) {
                if(lista.getJugadores()[i] != null){
                    System.out.println((i+2)+". "+lista.getJugadores()[i].getJugador());
                    opcionesDisponibles = i+3;
                } else {
                    break;
                }
            }
            System.out.println("\n"+(opcionesDisponibles)+". Regresar al menu Principal");
            opciones = opcionesDisponibles();
        } while (opciones);
        
        return volverAMenuPrincipal;
    }
    
    private boolean opcionesDisponibles(){
        Scanner scanner = new Scanner(System.in);
        int eleccionDeJugador = 0;
        for (int i = 0; i < jugadoresDePartida.length; i++) {
            System.out.println("\nElige al jugador "+(i+1));
            try {
                eleccionDeJugador = Integer.parseInt(scanner.nextLine());
                if(eleccionDeJugador < 1 || eleccionDeJugador > opcionesDisponibles){
                    System.out.println("Solo puedes elegir numeros entre 1 y "+opcionesDisponibles);
                    i--;
                } else if (eleccionDeJugador == 1){
                    crearUsuario();
                    return true;
                } else if (eleccionDeJugador == opcionesDisponibles) {
                    volverAMenuPrincipal = true;
                    return false;
                } else {
                    if(revisionDeUsuarioRepetido(eleccionDeJugador)){
                        System.out.println("No puedes escoger a este Usuario, porque ya ha sido elegido");
                        i--;
                    } else {
                        jugadoresDePartida[i] = eleccionDeJugador;
                        if (tresEnRaya != null) {
                            tresEnRaya.setJugadoresPartida(i, lista.getJugadores()[eleccionDeJugador-2].getJugador(), eleccionDeJugador-2);
                        } else if (carreras != null) {
                            carreras.setJugadoresPartida(i, lista.getJugadores()[eleccionDeJugador-2].getJugador(), eleccionDeJugador-2);
                        } else if (adivinarNumero != null){
                            adivinarNumero.setJugadoresPartida(i, lista.getJugadores()[eleccionDeJugador-2].getJugador(), eleccionDeJugador-2);
                        }
                    }
                }
            } catch (NumberFormatException e) {
                i--;
                System.out.println("Solo puedes ingresar numeros, presiona 'ENTER' para continuar");
                scanner.nextLine();
            }
        }
        return false;
    }
    
    private boolean revisionDeUsuarioRepetido(int busqueda){
        for (int i = 0; i < jugadoresDePartida.length; i++) {
            if(jugadoresDePartida[i] != 0 && jugadoresDePartida[i] == busqueda){
                return true;
            }
        }
        return false;
    }
    
    
    private void crearUsuario(){
        int usuarioVacio = 0;
        //Busca el primer indice vacio para agregar un Jugador
        for (int i = 0; i < lista.getJugadores().length; i++) {
            if(lista.getJugadores()[i] == null){
                usuarioVacio = i;
                if(usuarioVacio == (lista.getJugadores().length-1)){
                    lista.agregarEspacios();
                }
                break;
            }
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                           Ingresa los siguientes datos poder ser un jugador
                           Escribe un nombre para identificarte""");
        lista.getJugadores()[usuarioVacio] = new Jugador();
        lista.getJugadores()[usuarioVacio].setJugador(scanner.nextLine());
        System.out.println("Ingresa una edad");
        boolean edadInvalida;
        do{
            try {
                lista.getJugadores()[usuarioVacio].setEdad(Integer.parseInt(scanner.nextLine()));
                edadInvalida = false;
            } catch (NumberFormatException e) {
                edadInvalida = true;
                System.out.println("La edad es invalida, ingresa un numero");
            }
        }while(edadInvalida);
        System.out.println("Ingresa un Username para identificarte");
        lista.getJugadores()[usuarioVacio].setUsername(scanner.nextLine());
        
    }
    
    
}
