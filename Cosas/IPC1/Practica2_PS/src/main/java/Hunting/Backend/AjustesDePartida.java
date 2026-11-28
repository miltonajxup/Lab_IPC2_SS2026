
package Hunting.Backend;

import Hunting.Backend.AjustesDelBotonPato;
import Hunting.Hunting;
import Hunting.MarcadorDePuntos;
import Reportes.GuardarReportes;
import java.awt.Font;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class AjustesDePartida {
    
    private Hunting hunting;
    private JLabel fondoHunting;
    private Timer timer;
    private TimerTask tiempo;
    private String nombre;
    private int tiempoInicialDeVisualizacion;
    private int tiempoVisualizacionPatos;
    private int aciertosParaAcelerar;
    private int tiempoDeReduccion;
    private boolean casillaAcertada;
    private int contadorDeAciertos;
    private int contadorDeErrores;
    private int contadorDeErroresTotales;

    public AjustesDePartida(Hunting hunting, String nombre, int tiempoVisualizacionPatos, int aciertosParaAcelerar, int tiempoDeReduccion) {
        this.hunting = hunting;
        fondoHunting = hunting.getFondoHunting();
        this.nombre = nombre;
        tiempoInicialDeVisualizacion = tiempoVisualizacionPatos;
        this.tiempoVisualizacionPatos = tiempoVisualizacionPatos;
        this.aciertosParaAcelerar = aciertosParaAcelerar;
        this.tiempoDeReduccion = tiempoDeReduccion;
        contadorDeErrores = 0; 
        contadorDeErroresTotales = 0;
    }
    
    public String getNombre(){
        return nombre;
    }
    public int getTiempoVisualizacionPatos() {
        return tiempoInicialDeVisualizacion;
    }
    public int getAciertosParaAcelerar() {
        return aciertosParaAcelerar;
    }
    public int getTiempoDeReduccion() {
        return tiempoDeReduccion;
    }
    public void setContadorDeErrotes(){
        contadorDeErrores++;
    }
    public void setContadorDeErrotesTotales(){
        contadorDeErroresTotales++;
    }
    public int getContadorDeErroresTotales() {
        return contadorDeErroresTotales;
    }
    
    public void setCasillaAcertada(boolean acertada){
        casillaAcertada = acertada;
    }
    public boolean getCasillaAcertada(){
        return casillaAcertada;
    }
    
    //Timer que repite la creacion y ubiacion del boton 
    public void ajustarTiemposDePartida(JButton botonPato, GuardarReportes reportesArchivo, VerificacionDisparoFallado disparo){
        //El timer se repite una vez
        timer = new Timer();
        tiempo = new TimerTask() {
            @Override
            public void run() {
                hunting.getAjustesBoton().posicionarBotonPato(fondoHunting);
                disparo.verificarDisparo(AjustesDePartida.this);
                
                if(casillaAcertada){
                    contadorDeAciertos++;
                    contadorDeErrores = 0;
                }
                casillaAcertada = false;
                disparo.setFallo();
                if(contadorDeErrores == 5){
                    timer.cancel();
                    fondoHunting.remove(botonPato);
                    fondoHunting.revalidate();
                    fondoHunting.repaint();
                }
                if(contadorDeAciertos == aciertosParaAcelerar){
                    tiempoVisualizacionPatos -= tiempoDeReduccion;
                    if(tiempoVisualizacionPatos - tiempoDeReduccion <= 0){
                        tiempoVisualizacionPatos = 10;
                    }
                    contadorDeAciertos = 0;
                }
                try {
                    //Si aun no se ha perdido, se reajusta el tiempo
                    tiempo.cancel();
                    timer.schedule(new TimerTask(){
                        @Override
                        public void run() {
                            tiempo.run();
                        }

                    }, tiempoVisualizacionPatos);
                } catch (IllegalStateException e) {
                    //Al perder se muestra la puntuacion
                    MarcadorDePuntos puntuacion = new MarcadorDePuntos();
                    puntuacion.mostrarPuntuacion(hunting);
                    mandarReportes(reportesArchivo, hunting.getAjustesBoton());
                }
            }
        };
        timer.schedule(tiempo,0);
    }
    
    private void mandarReportes(GuardarReportes reportesArchivo, AjustesDelBotonPato ajustesDelBoton){
        ReportesHunting reportes = new ReportesHunting();
        reportes.mandarReportes(reportesArchivo, this, ajustesDelBoton.getPuntuacion());
    }
    
}
