/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DisposicionesDelAvion;

import Archivos.ObjetosCargados.Avion;
import Exceptions.ListaException;
import Listas.ListaGenerica;

/**
 *
 * @author millin-115
 */
public class BoletosRecomendados {
    
    private final ListaGenerica<LugarDelAvion> recomendaciones;
    private int boletosSeleccionados;
    private boolean terminar;
    
    public BoletosRecomendados() {
        this.recomendaciones = new ListaGenerica<>();
    }
    
    public void colocarRecomendaciones(Avion avion, int boletosSeleccionados) throws ListaException {
        this.boletosSeleccionados = boletosSeleccionados;
        terminar = false;
        buscarAsientos(avion);
    }
    
    private void buscarAsientos(Avion avion) throws ListaException {
        LugarDelAvion[][] lugares = avion.getLugares();
        int pasillo = avion.getPasillo();
        
        for (int i = 0; i < lugares.length; i++) {
            for (int j = 0; j < lugares[0].length; j++) {
                if (!lugares[i][j].getEstaOcupado() && j != pasillo) {
                    lugares[i][j].recomendarLugar(true);
                    recomendaciones.agregarElemento(lugares[i][j]);
                    busqueda(avion, i, j);
                    if (terminar) {
                        return;
                    }
                }
            }
        }
    }
    
    private void busqueda(Avion avion, int i, int j) throws ListaException {
        LugarDelAvion[][] lugares = avion.getLugares();
        int pasillo = avion.getPasillo();
        int lugaresRecomendados = 1;
        
        for (int k = -1; k < 2; k++) {
            for (int l = -1; l < 2; l++) {
                if (k == 0 && l == 0) {
                    continue;
                }
                if (i+k < 0 || i+k >= lugares.length || j+l < 0 || j+l >= lugares[0].length) {
                    continue;
                }
                if (j+l == pasillo) {
                    continue;
                }
                if (!lugares[i+k][j+l].getEstaOcupado() && !lugares[i+k][j+l].getEstaRecomendado()) {
                    lugaresRecomendados++;
                    lugares[i+k][j+l].recomendarLugar(true);
                    recomendaciones.agregarElemento(lugares[i+k][j+l]);
                }
                if (recomendaciones.getTamaño() == boletosSeleccionados) {
                    terminar = true;
                }
            }
        }
        if (lugaresRecomendados == 1) {
            vaciarRecomendaciones();
        }
    }
    
    public void vaciarRecomendaciones() throws ListaException {
        int repeticiones = recomendaciones.getTamaño();
        for (int i = 0; i < recomendaciones.getTamaño(); i++) {
            recomendaciones.getContenido(i).recomendarLugar(false);
        }
        for (int i = 0; i < repeticiones; i++) {
            recomendaciones.eliminarNodo(0);
        }
    }
    
}
