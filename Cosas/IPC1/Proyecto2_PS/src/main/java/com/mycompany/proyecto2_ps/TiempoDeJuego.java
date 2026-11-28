
package com.mycompany.proyecto2_ps;

import MyFarm.MyFarm;

public class TiempoDeJuego extends Thread{
    
    private MyFarm myFarm;
    private Archivos archivos;
    private int segundos;
    private int minutos;
    private int horas;
    
    public TiempoDeJuego(MyFarm myFarm, Archivos archivos){
        this.myFarm = myFarm;
        this.archivos = archivos;
    }

    public void setSegundos(int segundos) {
        this.segundos = segundos;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }
    
    @Override
    public void run(){
        while(true){
            try {
                Thread.sleep(1000);
                iniciarTiempo();
            } catch (InterruptedException e) {
            }
        }
    }
    
    public void iniciarTiempo(){
        segundos++;
        if(segundos == 60){
            segundos = 0;
            minutos ++;
        }
        if(minutos == 60){
            minutos = 0;
            horas++;
        }
        String texto = horas+"h "+minutos+"m "+segundos+"s";
        String textoGuardado = horas+"\n"+minutos+"\n"+segundos+"\n";
        myFarm.getTiempo().setText(texto);
        archivos.escribirTiempo(textoGuardado);
    }
    
}
