/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MySpaceColony;

import GeneracionDeColonia.Celda;
import HilosDeFertil.HiloAlimentar;
import HilosDeFertil.HiloAlimentarPollo;
import HilosDeFertil.HiloAlimentarVaca;
import HilosDeFertil.HiloDePlantas;

/**
 *
 * @author millin-115
 */
public class PausaDePartida {
    
    private Partida partida;
    private Celda[][] colonia;
    
    public PausaDePartida (Partida partida, Celda[][] colonia) {
        this.partida = partida;
        this.colonia = colonia;
    }
    
    public void pausarPartida(boolean pausar) {
        partida.getTiempoDeVida().interrupt();
        partida.getTiempoPartida().interrupt();
        for (int i = 0; i < colonia.length; i++) {
            for (int j = 0; j < colonia[0].length; j++) {
                if (colonia[i][j].getHiloDelBoton() != null && colonia[i][j].getHiloDelBoton() instanceof HiloDePlantas) {
                    ((HiloDePlantas)colonia[i][j].getHiloDelBoton()).setPausar(pausar);
                    colonia[i][j].getHiloDelBoton().interrupt();
                } 
                if (colonia[i][j].getHiloDelBoton() != null && colonia[i][j].getHiloDelBoton() instanceof HiloAlimentarPollo) {
                    ((HiloAlimentar)colonia[i][j].getHiloDelBoton()).setPausar(pausar);
                    colonia[i][j].getHiloDelBoton().interrupt();
                } 
                if (colonia[i][j].getHiloDelBoton() != null && colonia[i][j].getHiloDelBoton() instanceof HiloAlimentarVaca) {
                    ((HiloAlimentar)colonia[i][j].getHiloDelBoton()).setPausar(pausar);
                    colonia[i][j].getHiloDelBoton().interrupt();
                }
            }
        }
    }
    
}
