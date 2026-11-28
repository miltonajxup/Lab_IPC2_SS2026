
package Buscaminas.Backend;

import Buscaminas.Buscaminas;
import Buscaminas.EfectoDeBotones.EfectoBandera;
import Buscaminas.Imagenes.Bandera;
import Buscaminas.Imagenes.ImagenEnBoton;
import Reportes.GuardarReportes;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

public class CreacionDelTablero {
    
    private Buscaminas buscaminas;
    private JPanel panelJuegoBuscaminas;
    private JPanel tablero;
    private AsignarEfectosABotonesDeTablero imagenEnCasilla;
    private JButton botonBandera;
    private JButton[][] casillas;
    private EfectoBandera efectoBandera;
    
    public CreacionDelTablero(Buscaminas buscaminas){
        this.buscaminas = buscaminas;
        panelJuegoBuscaminas = buscaminas.getPanelBuscaminas();
        botonBandera = buscaminas.getBotonBandera();
        casillas = buscaminas.getCasillas();
        tablero = buscaminas.getTablero();
        efectoBandera = new EfectoBandera(buscaminas);
    }
    
    public void crearTablero(EstablecerTablero magnitud, GuardarReportes reportesArchivo, VerificacionesDeMinas verificacionMinas){
        
        //Tablero de botones 
        int columnas = magnitud.getColumnas();
        int filas = magnitud.getFilas();
        
        tablero.setLayout(null);
        tablero.setSize(40*columnas, 40*filas);
        int x = (panelJuegoBuscaminas.getWidth() - tablero.getWidth())/2-30;
        int y = (panelJuegoBuscaminas.getHeight() - tablero.getHeight())/2;
        tablero.setLocation(x, y);
        
        //Boton de Bandera 
        botonBandera.setBounds(0, 0, 70, 70);
        x = x + tablero.getWidth()+85;
        y += 50;
        botonBandera.setLocation(x, y);
        ImagenEnBoton bandera = new Bandera(); 
        botonBandera.setIcon(new ImageIcon(bandera.getImagen().getImage().getScaledInstance(botonBandera.getWidth(), botonBandera.getHeight(), Image.SCALE_SMOOTH)));
        panelJuegoBuscaminas.add(botonBandera);
        
        
        //Coloca una cantidad de botones segun lo que el usuario haya asignado
        for(int i=0; i<filas; i++){
            for(int j=0; j<columnas; j++){
                casillas[i][j] = new JButton();
                casillas[i][j].setBounds(j*40, i*40, 40, 40);
                tablero.add(casillas[i][j]);
                imagenEnCasilla = new AsignarEfectosABotonesDeTablero(buscaminas);
                imagenEnCasilla.asignarImagenes(casillas, buscaminas.getBotonBandera(), i, j, verificacionMinas);
            }
        }
        
        efectoBandera.efectoDeCasilla();
        
        panelJuegoBuscaminas.add(tablero);
        
        panelJuegoBuscaminas.revalidate();
        panelJuegoBuscaminas.repaint();
        
    }
    
}
