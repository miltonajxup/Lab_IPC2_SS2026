
package Buscaminas.Backend;

import Buscaminas.Buscaminas;

public class Cronometro extends Thread {
    
    private Buscaminas buscaminas;
    private int segundos;
    private int minutos;
    private int horas;
    private boolean detenerCronometro;
    private String tiempo;
    
    public Cronometro(Buscaminas buscaminas) {
        this.buscaminas = buscaminas;
        segundos = 0;
        minutos = 0;
        horas = 0;
        detenerCronometro = false;
    }
    
    public void setDetenerCronometro(int opcion){
        detenerCronometro = true;
        ReportesBuscaminas rptBuscaminas = new ReportesBuscaminas(buscaminas.getCasillas(), buscaminas.getValores());
        rptBuscaminas.mandarReportes(opcion, buscaminas.getGuardarReportes(), buscaminas, tiempo);
        buscaminas.setRepEnviados();
    }
    
    @Override
    public void run(){
        actualizarTiempo();
    }
    
    public void actualizarTiempo(){
        
        try {
            do{
                Thread.sleep(1000);
                segundos++;
                if(segundos == 60){
                    segundos = 0;
                    minutos++;
                }
                if(minutos == 60){
                    minutos = 0;
                    horas++;
                }
                tiempo = horas+"h "+minutos+"m "+segundos+"s";
            }while(!detenerCronometro);
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
}
