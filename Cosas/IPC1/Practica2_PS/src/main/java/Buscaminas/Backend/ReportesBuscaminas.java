
package Buscaminas.Backend;

import Buscaminas.Buscaminas;
import Reportes.GuardarReportes;
import javax.swing.JButton;

public class ReportesBuscaminas {
    
    private JButton[][] casillas;
    private EstablecerTablero valores;
    private int contadorCasillasDescubiertas;

    public ReportesBuscaminas(JButton[][] casillas, EstablecerTablero valores) {
        this.casillas = casillas;
        this.valores = valores;
    }

    public void mandarReportes(int eleccion, GuardarReportes reportesArchivo, Buscaminas buscaminas, String tiempo){
        contadorDeCasillas();
        String nombre = valores.getNombre();
        int cantidadMinasDescubiertas = buscaminas.getVerificacion().getMinasTapadas();
        String texto = "  "+nombre+"                                     "+contadorCasillasDescubiertas+"                                   "+cantidadMinasDescubiertas+"                                 "+tiempo;
        if(eleccion == 1){
            reportesArchivo.escribirVictoriasBuscaminas(texto);
        }else if(eleccion == 2){
            reportesArchivo.escribirDerrotasBuscaminas(texto);
        }
    }
    
    private void contadorDeCasillas(){
        contadorCasillasDescubiertas = 0;
        for(int i=0; i<casillas.length; i++){
            for(int j=0; j<casillas[0].length; j++){
                if(valores.getValoresTablero()[i][j] != 9){
                    if(casillas[i][j].getIcon() != null){
                        contadorCasillasDescubiertas++;
                    }
                }
            }
        }
    }
    
    
    
    
}
