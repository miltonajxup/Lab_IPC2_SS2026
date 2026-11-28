/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Animacion;

/**
 *
 * @author millin-115
 */
public class HiloAnimacion extends Thread {
    
    private final VentanaAnimacionVuelo ventanaAnimacion;
    private final int segundosAnimacion;
    private final int division;
    
    public HiloAnimacion(VentanaAnimacionVuelo ventanaAnimacion) {
        this.ventanaAnimacion = ventanaAnimacion;
        this.segundosAnimacion = 3000;
        this.division = 12;
    }
    
    @Override
    public void run() {
        moverAvion();
    }
    
    private void moverAvion() {
        ventanaAnimacion.prepararVentana();
        int x = ventanaAnimacion.getAvionX();
        int y = ventanaAnimacion.getAvionY();
        int distancia = calcularDistancia();
        for (int i = 0; i < division; i++) {
            try {
                Thread.sleep(segundosAnimacion/division);
            } catch (InterruptedException e) {
            }
            x += distancia;
            ventanaAnimacion.moverAvion(x, y);
        }
        ventanaAnimacion.mostrarVentana(false);
        ventanaAnimacion.mostrarMensaje("El vuelo ha sido completado con exito");
    }
    
    private int calcularDistancia() {
        int distancia = (ventanaAnimacion.getFinX() - ventanaAnimacion.getInicioX())/division;
        return distancia;
    }
    
}
