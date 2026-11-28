
package com.mycompany.proyecto2_ps;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Archivos {
    
    private String path = "/home/millin-115/Descargas/Reportes/";
    private String tiempo = "tiempo.txt";
    private String archivoTiempo = path+tiempo;
    
    public void existenciaDeArchivos(TiempoDeJuego tiempoDeJuego){
        
        File reportes = new File(path);
        if(!reportes.exists()){
            reportes.mkdirs();
        }
        File tiempoJuego = new File(archivoTiempo);
        if(!tiempoJuego.exists()){
            try {
                tiempoJuego.createNewFile();
            } catch (IOException e) {
            }
        }
        if(tiempoJuego.length() > 0){
            cargarTiempo(tiempoDeJuego);
        }
    }
    
    public void escribirTiempo(String texto){
        File tiempo = new File(archivoTiempo);
        try (FileWriter fileWriter = new FileWriter(tiempo);
                PrintWriter writer = new PrintWriter(fileWriter)) {
            writer.println(texto);
        } catch (Exception e) {
        }
    }
    
    public void cargarTiempo(TiempoDeJuego tiempoDeJuego){
        try (InputStream inputStream = Files.newInputStream(Path.of(archivoTiempo))) {
            Scanner scanner = new Scanner(inputStream);
            String linea = scanner.nextLine();
            int tipoDeDato = 1;
            while(tipoDeDato < 4){
                if(tipoDeDato == 1){
                    tiempoDeJuego.setHoras(Integer.parseInt(linea));
                }
                if(tipoDeDato == 2){
                    tiempoDeJuego.setMinutos(Integer.parseInt(linea));
                }
                if(tipoDeDato == 3){
                    tiempoDeJuego.setSegundos(Integer.parseInt(linea));
                }
                tipoDeDato++;
                linea = scanner.nextLine();
            }
        } catch (NoSuchElementException e){
        } catch (Exception e) {
        }
    }
}
