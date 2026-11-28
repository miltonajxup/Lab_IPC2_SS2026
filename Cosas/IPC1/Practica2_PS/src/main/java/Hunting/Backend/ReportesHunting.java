
package Hunting.Backend;

import Reportes.GuardarReportes;

public class ReportesHunting {
    
    public void mandarReportes(GuardarReportes reportesArchivo, AjustesDePartida datos, int puntuacion){
        String nombre = datos.getNombre();
        int tmpVisualizacion = datos.getTiempoVisualizacionPatos();
        int numAciertos = datos.getAciertosParaAcelerar();
        int tmpReduccion = datos.getTiempoDeReduccion();
        int cantidadFallos = datos.getContadorDeErroresTotales();
        String texto = "  "+nombre+"                      "+tmpVisualizacion+"                                        "+numAciertos+"                                              "+tmpReduccion+"                                    "+cantidadFallos+"                          "+puntuacion;
        reportesArchivo.escribirReportesDeHunting(texto);
    }
    
}
