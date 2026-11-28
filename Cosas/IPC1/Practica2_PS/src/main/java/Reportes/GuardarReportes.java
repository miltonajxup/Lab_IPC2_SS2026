
package Reportes;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class GuardarReportes {
    
    private String pathArchivo;
    private String partidasBuscaminasGanadas;
    private String partidasBuscaminasPerdidas;
    private String reportesDeHunting;
    private String pBscmnGanadas;
    private String pBscmnPerdidas;
    private String rptHunting;
    
    public GuardarReportes(){
        pathArchivo = System.getProperty("user.home") + "/Descargas";
        partidasBuscaminasGanadas = "partidasBuscaminasGanadas.txt";
        partidasBuscaminasPerdidas = "partidasBuscaminasPerdidas.txt";
        reportesDeHunting = "reportesHunting.txt";
        pBscmnGanadas = pathArchivo + partidasBuscaminasGanadas;
        pBscmnPerdidas = pathArchivo + partidasBuscaminasPerdidas;
        rptHunting = pathArchivo + reportesDeHunting;
    }
    
    public void archivoReportes(){
        // crea los directorios si no existen
        File dir = new File(pathArchivo);
        if (!dir.exists()) {
            dir.mkdirs(); 
        }
        
        //Revision de la existencia de los archivos
        File buscaminasGanadas = new File(pBscmnGanadas);
        if(!buscaminasGanadas.exists()){
            try {
                boolean crearArchivo = buscaminasGanadas.createNewFile();
                if(crearArchivo){
                    System.out.println("El archivo fue creado");
                }
            } catch (IOException e) {
                System.out.println("Ocurrio un error");
            }
        }else{
            System.out.println("el archivo ya existe");
        }
        
        String texto;
        if(buscaminasGanadas.length() == 0){
            texto = "\n  Partidas de Buscaminas Ganadas\n";
            escribirVictoriasBuscaminas(texto);
            texto = "  Nombre          Casillas Descubiertas          Minas Descubiertas          Tiempo";
            escribirVictoriasBuscaminas(texto);
            
        }
        
        
        File buscaminasPerdidas = new File(pBscmnPerdidas);
        if(!buscaminasPerdidas.exists()){
            try {
                buscaminasPerdidas.createNewFile();
            } catch (IOException e) {
            }
        }
        
        if(buscaminasPerdidas.length() == 0){
            texto = "\n\n  Partidas de Buscaminas Perdidas\n";
            escribirDerrotasBuscaminas(texto);
            texto = "  Nombre          Casillas Descubiertas          Minas Descubiertas          Tiempo";
            escribirDerrotasBuscaminas(texto);
        }
        
        File reportesHunting = new File(rptHunting);
        if(!reportesHunting.exists()){
            try {
                reportesHunting.createNewFile();
            } catch (IOException e) {
            }
        }
        
        if(reportesHunting.length() == 0){
            texto = "\n\n  Reportes de Hunting\n";
            escribirReportesDeHunting(texto);
            texto = "  Nombre          Tiempo Inicial          Numero De Aciertos Para          Reduccion De Tiempo           Cantidad De         Cantidad De          ";
            escribirReportesDeHunting(texto);
            texto = "                                                                           Acelerar                                                                                  Fallos                  Aciertos";
            escribirReportesDeHunting(texto);
        }
        
    }
    
    public void escribirVictoriasBuscaminas(String texto){
        File victorias = new File(pBscmnGanadas);
        try (FileWriter fileWriter = new FileWriter(victorias, true);
                PrintWriter writer = new PrintWriter(fileWriter)){
            writer.println(texto);
        } catch (Exception e) {
        }
    }
    
    public void escribirDerrotasBuscaminas(String texto){
        File derrotas = new File(pBscmnPerdidas);
        try (FileWriter fileWriter = new FileWriter(derrotas, true);
                PrintWriter writer = new PrintWriter(fileWriter)) {
            writer.println(texto);
        } catch (Exception e) {
        }
    }
    
    public void escribirReportesDeHunting(String texto){
        File hunting = new File(rptHunting);
        try (FileWriter fileWriter = new FileWriter(hunting, true);
                PrintWriter writer = new PrintWriter(fileWriter)) {
            writer.println(texto);
        } catch (Exception e) {
        }
    }
    
    public void leerArchivo(ReportesSwing reportesSwing){
        try (InputStream inputStream = Files.newInputStream(Path.of(pBscmnGanadas))) {
            Scanner scanner = new Scanner(inputStream);
            String linea = scanner.nextLine();
            while(true){
                reportesSwing.setAreaReportes(linea);
                linea = scanner.nextLine();
            }
        }catch(NoSuchElementException e){
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        try (InputStream inputStream = Files.newInputStream(Path.of(pBscmnPerdidas))) {
            Scanner scanner = new Scanner(inputStream);
            String linea = scanner.nextLine();
            while(true){
                reportesSwing.setAreaReportes(linea);
                linea = scanner.nextLine();
            }
        }catch (NoSuchElementException e){
        } catch (Exception e) {
        }
        
        try (InputStream inputStream = Files.newInputStream(Path.of(rptHunting))) {
            Scanner scanner = new Scanner(inputStream);
            String linea = scanner.nextLine();
            while(true){
                reportesSwing.setAreaReportes(linea);
                linea = scanner.nextLine();
            }
        }catch(NoSuchElementException e){
        } catch (Exception e) {
        }
    }
    
    
    
}
