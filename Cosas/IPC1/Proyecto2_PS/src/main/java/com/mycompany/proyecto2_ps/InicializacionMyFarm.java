
package com.mycompany.proyecto2_ps;

import MyFarm.MyFarm;

public class InicializacionMyFarm {
    
    public void iniciarMyFarm(){
        
        Archivos archivos = new Archivos();
        MyFarm myFarm = new MyFarm();
        
        TiempoDeJuego tiempo = new TiempoDeJuego(myFarm, archivos);
        archivos.existenciaDeArchivos(tiempo);
        myFarm.añadirComponentes();
        myFarm.inicializadorDelJuego();
        
        myFarm.setVisible(true);
        
        tiempo.start();
        
    }
    
}
