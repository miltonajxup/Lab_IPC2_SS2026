
package Reportes;

import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import CreacionesDelJugador.Vaca.AnimalVaca;
import MySpaceColony.Partida;
import MySpaceColony.VentanaMyColony;

public class Reportes {
    
    private VentanaMyColony ventana;
    private PanelReportes panelReportes;
    private Partida[] partidas;
    private PlantaDeGrano[] plantasDeGranos;
    private PlantaArbol[] plantasArbol;
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private GuardadoDeArchivo guardadoDeArchivo;
    private ExportarReportes exportar;
    private int creditosGenerados;
    private int alimentoGenerado;
    private int alimentoConsumido;
    private int celdasCompradas;
    private int semillasTotales;
    private int criasTotales;
    private int unidadesDestazadasTotales;
    private int celdasSembradasTotales;
    
    public Reportes (VentanaMyColony ventana, ArreglosDeOpciones arreglos) {
        this.ventana = ventana;
        partidas = arreglos.getPartidas();
        plantasDeGranos = arreglos.getPlantasDeGranos();
        plantasArbol = arreglos.getPlantasArbol();
        gallinas = arreglos.getGallinas();
        vacas = arreglos.getVacas();
        panelReportes = new PanelReportes();
        guardadoDeArchivo = new GuardadoDeArchivo();
        exportar = new ExportarReportes(guardadoDeArchivo, this, panelReportes, arreglos);
        panelReportes.setExportar(exportar);
    }
    
    public PanelReportes getPanelReportes() {
        return panelReportes;
    }
    
    public int getCreditosGenerados() {
        return creditosGenerados;
    }
    
    public int getAlimentoGenerado() {
        return alimentoGenerado;
    }
    
    public int getAlimentoConsumido() {
        return alimentoConsumido;
    }
    
    public int getCeldasCompradas() {
        return celdasCompradas;
    }
    
    public int getSemillasTotales() {
        return semillasTotales;
    }
    
    public int getCriasTotales() {
        return criasTotales;
    }
    
    public int getUnidadesDestazadasTotales() {
        return unidadesDestazadasTotales;
    }
    
    public int getCeldasSembradasTotales() {
        return celdasSembradasTotales;
    }
    
    public void agregarPanelReportes() {
        ventana.getEspacioParaReportes().add(panelReportes);
        ventana.getEspacioParaReportes().repaint();
        ventana.getEspacioParaReportes().revalidate();
        panelReportes.inicializarPaneles();
    }
    
    public void agregarPanelesReportesGlobales() {
        for (int i = 0; i < plantasDeGranos.length; i++) {
            if (plantasDeGranos[i] == null) {
                break;
            }
            panelReportes.getEspacioSemillasAdquiridasPanel().add(plantasDeGranos[i].getPlantillaReportes());
            panelReportes.getEspacioSemillasAdquiridasPanel().repaint();
            panelReportes.getEspacioSemillasAdquiridasPanel().revalidate();
        }
        for (int i = 0; i < plantasArbol.length; i++) {
            if (plantasArbol[i] == null) {
                break;
            }
            panelReportes.getEspacioSemillasAdquiridasPanel().add(plantasArbol[i].getPlantillaReportes());
            panelReportes.getEspacioSemillasAdquiridasPanel().repaint();
            panelReportes.getEspacioSemillasAdquiridasPanel().revalidate();
        }
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i] == null) {
                break;
            }
            panelReportes.getEspacioCriasAdquiridasPanel().add(gallinas[i].getPlantillaCrias());
            panelReportes.getEspacioCriasAdquiridasPanel().repaint();
            panelReportes.getEspacioCriasAdquiridasPanel().revalidate();
        }
        for (int i = 0; i < vacas.length; i++) {
            if (vacas[i] == null) {
                break;
            }
            panelReportes.getEspacioCriasAdquiridasPanel().add(vacas[i].getPlantillaCrias());
            panelReportes.getEspacioCriasAdquiridasPanel().repaint();
            panelReportes.getEspacioCriasAdquiridasPanel().revalidate();
        }
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i] == null) {
                break;
            }
            panelReportes.getEspacioDestazadosTotales().add(gallinas[i].getPlantillaDestazados());
            panelReportes.getEspacioDestazadosTotales().repaint();
            panelReportes.getEspacioDestazadosTotales().revalidate();
        }
        for (int i = 0; i < vacas.length; i++) {
            if (vacas[i] == null) {
                break;
            }
            panelReportes.getEspacioDestazadosTotales().add(vacas[i].getPlantillaDestazados());
            panelReportes.getEspacioDestazadosTotales().repaint();
            panelReportes.getEspacioDestazadosTotales().revalidate();
        }
        for (int i = 0; i < partidas.length; i++) {
            if (partidas[i] == null) {
                break;
            }
            panelReportes.getEspacioCeldasSembradasPanel().add(partidas[i].getPlantillaReportes());
            panelReportes.getEspacioCeldasSembradasPanel().repaint();
            panelReportes.getEspacioCeldasSembradasPanel().revalidate();
        }
    }
    
    public void actualizarTodosLosLabels() {
        calcularSemillasTotales();
        calcularCriasTotales();
        calcularUnidadesDestazadasTotales();
        calcularCeldasSembradasTotales();
    }
    
    public void calcularSemillasTotales() {
        int semillas = 0;
        for (int i = 0; i < plantasDeGranos.length; i++) {
            if (plantasDeGranos[i] == null) {
                break;
            }
            semillas += plantasDeGranos[i].getSemillasAdquiridas();
        }
        for (int i = 0; i < plantasArbol.length; i++) {
            if (plantasArbol[i] == null) {
                break;
            }
            semillas += plantasArbol[i].getSemillasAdquiridas();
        }
        semillasTotales = semillas;
        panelReportes.escribirSemillasAdquiridasTotales(semillasTotales);
    }
    
    public void calcularCriasTotales() {
        int crias = 0;
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i] == null) {
                break;
            }
            crias += gallinas[i].getCriasAdquiridas();
        }
        for (int i = 0; i < vacas.length; i++) {
            if (vacas[i] == null) {
                break;
            }
            crias += vacas[i].getCriasAdquiridas();
        }
        criasTotales = crias;
        panelReportes.escribirCriasCompradasTotales(criasTotales);
    }
    
    public void calcularUnidadesDestazadasTotales() {
        int destazados = 0;
        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i] == null) {
                break;
            }
            destazados += gallinas[i].getUnidadesDestazadas();
        }
        for (int i = 0; i < vacas.length; i++) {
            if (vacas[i] == null) {
                break;
            }
            destazados += vacas[i].getUnidadesDestazadas();
        }
        unidadesDestazadasTotales = destazados;
        panelReportes.escribirUnidadesDestazadasTotales(unidadesDestazadasTotales);
    }
    
    public void calcularCeldasSembradasTotales() {
        int sembradas = 0;
        for (int i = 0; i < partidas.length; i++) {
            if (partidas[i] == null) {
                break;
            }
            sembradas += partidas[i].getCeldasSembredas();
        }
        celdasSembradasTotales = sembradas;
        panelReportes.escribirCeldasSembradasTotales(celdasSembradasTotales);
    }
    
    public void actualizarCreditosGenerados(int creditosExtra) {
        creditosGenerados += creditosExtra;
        panelReportes.escribirCreditosGenerados(creditosGenerados);
    }
    
    public void actualizarAlimentosGenerados(int modificacion) {
        alimentoGenerado += modificacion;
        panelReportes.escribirAlimentosGenerados(alimentoGenerado);
    }
    
    public void actualizarAlimentosConsumido() {
        alimentoConsumido++;
        panelReportes.escribirAlimentosConsumidos(alimentoConsumido);
    }
    
    public void actualizarCeldasCompradas() {
        celdasCompradas++;
        panelReportes.escribirCeldasCompradas(celdasCompradas);
    }
    
    
}
