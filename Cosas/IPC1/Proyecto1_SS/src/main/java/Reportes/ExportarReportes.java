/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Reportes;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import CreacionesDelJugador.Vaca.AnimalVaca;
import MySpaceColony.Partida;

/**
 *
 * @author millin-115
 */
public class ExportarReportes {
    
    private GuardadoDeArchivo guardadoDeArchivo;
    private Reportes reportes;
    private PanelReportes panelReportes;
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private PlantaDeGrano[] plantasDeGranos;
    private PlantaArbol[] plantasArbol;
    private Partida[] partidas;
    
    public ExportarReportes (GuardadoDeArchivo guardadoDeArchivo, Reportes reportes, PanelReportes panelReportes, ArreglosDeOpciones arreglos) {
        this.guardadoDeArchivo = guardadoDeArchivo;
        this.reportes = reportes;
        this.panelReportes = panelReportes;
        gallinas = arreglos.getGallinas();
        vacas = arreglos.getVacas();
        plantasDeGranos = arreglos.getPlantasDeGranos();
        plantasArbol = arreglos.getPlantasArbol();
        partidas = arreglos.getPartidas();
    }
    
    public void exportarReportes() {
        guardadoDeArchivo.escribirReportes("<br><br>Nombre : "+panelReportes.getEspacioNombre().getText());
        guardadoDeArchivo.escribirReportes("<br>Duracion de la Partida : "+panelReportes.getEspacioDuracionPartida().getText());
        guardadoDeArchivo.escribirReportes("<br>Creditos Generados : "+reportes.getCreditosGenerados());
        guardadoDeArchivo.escribirReportes("<br>Alimento Generado : "+reportes.getAlimentoGenerado());
        guardadoDeArchivo.escribirReportes("<br>Alimento Consumido : "+reportes.getAlimentoConsumido());
        guardadoDeArchivo.escribirReportes("<br>Celdas Compradas : "+reportes.getCeldasCompradas());
        exportarReportesGlobales();
    }
    
    private void exportarReportesGlobales() {
        String nombre;
        String cantidad;
        
        guardadoDeArchivo.escribirReportes("<br><br>Crias Adquiridas : "+reportes.getCriasTotales());
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i] == null) {
                break;
            }
            nombre = gallinas[i].getPlantillaCrias().getEspacioNombre().getText();
            cantidad = gallinas[i].getPlantillaCrias().getEspacioCantidad().getText();
            guardadoDeArchivo.escribirReportes("<br>"+nombre+" : "+cantidad);
        }
        for (int i = 0; i < vacas.length; i++) {
            if (vacas[i] == null) {
                break;
            }
            nombre = vacas[i].getPlantillaCrias().getEspacioNombre().getText();
            cantidad = vacas[i].getPlantillaCrias().getEspacioCantidad().getText();
            guardadoDeArchivo.escribirReportes("<br>"+nombre+" : "+cantidad);
        }
        
        guardadoDeArchivo.escribirReportes("<br><br>Unidades Destazadas : "+reportes.getUnidadesDestazadasTotales());
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i] == null) {
                break;
            }
            nombre = gallinas[i].getPlantillaDestazados().getEspacioNombre().getText();
            cantidad = gallinas[i].getPlantillaDestazados().getEspacioCantidad().getText();
            guardadoDeArchivo.escribirReportes("<br>"+nombre+" : "+cantidad);
        }
        for (int i = 0; i < vacas.length; i++) {
            if (vacas[i] == null) {
                break;
            }
            nombre = vacas[i].getPlantillaDestazados().getEspacioNombre().getText();
            cantidad = vacas[i].getPlantillaDestazados().getEspacioCantidad().getText();
            guardadoDeArchivo.escribirReportes("<br>"+nombre+" : "+cantidad);
        }
        
        guardadoDeArchivo.escribirReportes("<br><br>Semillas Adquiridas : "+reportes.getSemillasTotales());
        for (int i = 0; i < plantasDeGranos.length; i++) {
            if (plantasDeGranos[i] == null) {
                break;
            }
            nombre = plantasDeGranos[i].getPlantillaReportes().getEspacioNombre().getText();
            cantidad = plantasDeGranos[i].getPlantillaReportes().getEspacioCantidad().getText();
            guardadoDeArchivo.escribirReportes("<br>"+nombre+" : "+cantidad);
        }
        for (int i = 0; i < plantasArbol.length; i++) {
            if (plantasArbol[i] == null) {
                break;
            }
            nombre = plantasArbol[i].getPlantillaReportes().getEspacioNombre().getText();
            cantidad = plantasArbol[i].getPlantillaReportes().getEspacioCantidad().getText();
            guardadoDeArchivo.escribirReportes("<br>"+nombre+" : "+cantidad);
        }
        
        guardadoDeArchivo.escribirReportes("<br><br>Todas las Celdas Sembradas : "+reportes.getCeldasSembradasTotales());
        for (int i = 0; i < partidas.length; i++) {
            if (partidas[i] == null) {
                break;
            }
            nombre = partidas[i].getPlantillaReportes().getEspacioNombre().getText();
            cantidad = partidas[i].getPlantillaReportes().getEspacioCantidad().getText();
            guardadoDeArchivo.escribirReportes("<br>"+nombre+" : "+cantidad);
        }
    }
    
}
