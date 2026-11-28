
package Buscaminas.EfectoDeBotones;

import Buscaminas.Backend.AsignarEfectosABotonesDeTablero;
import Buscaminas.Backend.EstablecerTablero;
import Buscaminas.Buscaminas;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class EfectoBandera{
    
    private JButton botonBandera;
    private JButton[][] casillas;
    private ActionListener[][] guardarEfectos;
    private Buscaminas buscaminas;
    private EstablecerTablero valores;
    private AsignarEfectosABotonesDeTablero imagenEnCasilla;
    private ImageIcon imagenBandera;
    
    public EfectoBandera(Buscaminas buscaminas){
        this.buscaminas = buscaminas;
        valores = buscaminas.getValores();
        casillas = buscaminas.getCasillas();
        botonBandera = buscaminas.getBotonBandera();
        guardarEfectos = new ActionListener[casillas.length][casillas[0].length];
        imagenBandera = new ImageIcon(getClass().getResource("/imagenes/bandera.jpg"));
    }
    
    public void efectoDeCasilla() {
        botonBandera.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarEfecto();
            }
        });
    }
    
    private void cambiarEfecto(){
        for (int i = 0; i < casillas.length; i++) {
            for (int j = 0; j < casillas[0].length; j++) {
                
                if(casillas[i][j].getIcon() == null){
                    casillas[i][j].removeActionListener(buscaminas.getAcciones()[i][j]);
                    cambiarImagen(i, j);
                }
                if(casillas[i][j].getIcon() != null){
                    quitarCasillasConBandera(i, j);
                }
            }
        }      
    }
    
    private void cambiarImagen(int i, int j){
        ActionListener efectoBandera = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscaminas.getVerificacion().revisionYSumarORestarMinasTapadas(1, buscaminas, casillas, i, j);
                casillas[i][j].setIcon(new ImageIcon(imagenBandera.getImage().getScaledInstance(casillas[i][j].getWidth(), casillas[i][j].getHeight(), Image.SCALE_SMOOTH)));
                removerEfectoBandera();
                for(int i=0; i<valores.getFilas(); i++){
                    for(int j=0; j<valores.getColumnas(); j++){
                        imagenEnCasilla = new AsignarEfectosABotonesDeTablero(buscaminas);
                        imagenEnCasilla.asignarImagenes(casillas, botonBandera, i, j, buscaminas.getVerificacion());
                    }
                }
            }
        };
        casillas[i][j].addActionListener(efectoBandera);
        guardarEfectos[i][j] = efectoBandera;
    }
    
    private void removerEfectoBandera(){
        for (int i = 0; i < casillas.length; i++) {
            for (int j = 0; j < casillas[0].length; j++) {
                if(guardarEfectos[i][j] != null){
                    casillas[i][j].removeActionListener(guardarEfectos[i][j]);
                }
            }
        }
    }
    
    private void quitarCasillasConBandera(int i, int j){
        ActionListener quitarBandera = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscaminas.getVerificacion().revisionYSumarORestarMinasTapadas(2, buscaminas, casillas, i, j);
                casillas[i][j].setIcon(null);
                removerEfectoBandera();
                for(int i=0; i<valores.getFilas(); i++){
                    for(int j=0; j<valores.getColumnas(); j++){
                        imagenEnCasilla = new AsignarEfectosABotonesDeTablero(buscaminas);
                        imagenEnCasilla.asignarImagenes(casillas, botonBandera, i, j, buscaminas.getVerificacion());
                    }
                }
            }
        };
        casillas[i][j].addActionListener(quitarBandera);
        guardarEfectos[i][j] = quitarBandera;
    }
    
    
}
