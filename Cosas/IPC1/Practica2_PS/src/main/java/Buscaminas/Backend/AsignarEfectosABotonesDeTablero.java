
package Buscaminas.Backend;

import Buscaminas.MensajeAlFinalizar;
import Buscaminas.Buscaminas;
import Buscaminas.EfectoDeBotones.EfectoBomba;
import Buscaminas.EfectoDeBotones.EfectoCasillaEnBlanco;
import Buscaminas.EfectoDeBotones.EfectoDeBotones;
import Buscaminas.Imagenes.Bomba;
import Buscaminas.Imagenes.CasillaEnBlanco;
import Buscaminas.Imagenes.Cinco;
import Buscaminas.Imagenes.Cuatro;
import Buscaminas.Imagenes.Dos;
import Buscaminas.Imagenes.ImagenEnBoton;
import Buscaminas.Imagenes.Ocho;
import Buscaminas.Imagenes.Seis;
import Buscaminas.Imagenes.Siete;
import Buscaminas.Imagenes.Tres;
import Buscaminas.Imagenes.Uno;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;

//Clase que le asigna los listeners a los botones
public class AsignarEfectosABotonesDeTablero {
    
    private Buscaminas buscaminas;
    private ImageIcon identificador;
    private ImagenEnBoton imagen;
    private EstablecerTablero valores;
    private EfectoDeBotones efecto;
    private int[][] tablero;
    private int[][] ubicacionesBomba;
    private boolean victoria;
    
    public AsignarEfectosABotonesDeTablero(Buscaminas buscaminas){
        this.buscaminas = buscaminas;
        valores = buscaminas.getValores();
    }
    
    public void asignarImagenes(JButton[][] casillas, JButton bandera, int i, int j, VerificacionesDeMinas verificacionMinas){
        
        if(casillas[i][j].getIcon() == null){
            tablero = valores.getValoresTablero();
            ubicacionesBomba = valores.getBombas();

            //Designa una imagen segun el numero de bombas que tenga al rededor
            if(tablero[i][j] == 0){
                imagen = new CasillaEnBlanco(); 
            }else if(tablero[i][j] == 1){
                imagen = new Uno();
            }else if(tablero[i][j] == 2){
                imagen = new Dos();
            }else if(tablero[i][j] == 3){
                imagen = new Tres();
            }else if(tablero[i][j] == 4){
                imagen = new Cuatro();
            }else if(tablero[i][j] == 5){
                imagen = new Cinco();
            }else if(tablero[i][j] == 6){
                imagen = new Seis();
            }else if(tablero[i][j] == 7){
                imagen = new Siete();
            }else if(tablero[i][j] == 8){
                imagen = new Ocho();
            }else if(tablero[i][j] == 9){
                imagen = new Bomba();
            }

            identificador = imagen.getImagen();
            
            
            //Añade una imagen acorde, cuando el boton es clickeado
            ActionListener oyenteCasilla = new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e) {
                    casillas[i][j].setIcon(new ImageIcon(identificador.getImage().getScaledInstance(casillas[i][j].getWidth(), casillas[i][j].getHeight(), Image.SCALE_SMOOTH)));
                    if(tablero[i][j] == 0){
                        efecto = new EfectoCasillaEnBlanco();
                        efecto.efectoDeCasilla(buscaminas, casillas, i, j);
                    }else if(tablero[i][j] == 9) {
                        efecto = new EfectoBomba();
                        efecto.efectoDeCasilla(buscaminas, casillas, i, j);
                    }
                    
                    if(verificacionCasillasNormales(casillas) && verificacionBombas(casillas)){
                        victoria = true;
                    }
                    //victoria = verificacionDeVictoria(casillas);

                    if(victoria){
                        if(!buscaminas.getRepEnviados()){
                            for(int i=0; i<casillas.length; i++){
                                for(int j=0; j<casillas[0].length; j++){
                                    casillas[i][j].setEnabled(false);
                                }
                            }
                            bandera.setEnabled(false);
                            buscaminas.getCronometro().setDetenerCronometro(1);
                            MensajeAlFinalizar mensaje = new MensajeAlFinalizar();
                            mensaje.mensajeFinPartida(buscaminas.getPanelBuscaminas(), "Felicades has Ganado", Color.GREEN);
                        }
                    }
                }
            };
            casillas[i][j].addActionListener(oyenteCasilla);
            buscaminas.getAcciones()[i][j] = oyenteCasilla;
        }
        
        
    }
    
    private boolean verificacionCasillasNormales(JButton[][] casillas){
        //Revisa si las casillas que se han revelado conincide con el numero de de casillas no-bombas
        int cantCasillasSinBomba = casillas.length * casillas[0].length - ubicacionesBomba.length;
        int contadorCasillasDescubiertas = 0;
        for(int i=0; i<casillas.length; i++){
            for(int j=0; j<casillas[0].length; j++){
                if(tablero[i][j] != 9){
                    if(casillas[i][j].getIcon() != null){
                        contadorCasillasDescubiertas++;
                    }
                }
            }
        }
        if(cantCasillasSinBomba == contadorCasillasDescubiertas){
            return true;
        }
        return false;
    }
    
    private boolean verificacionBombas(JButton[][] casillas){
        int contadorBombasEncontradas = 0;
        for(int i=0; i<valores.getBombas().length; i++){
            for(int j=0; j<valores.getBombas()[0].length; j+=2){
                if(casillas[valores.getBombas()[i][j+1]][valores.getBombas()[i][j]].getIcon() != null){
                    contadorBombasEncontradas++;
                }
            }
        }
        if(contadorBombasEncontradas == valores.getBombas().length){
            return true;
        }
        return false;
    }
    
    
    
}
