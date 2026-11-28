
package VentanasDeDatosPartida;

import MySpaceColony.Partida;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

public class AgregarBotonesJugadores {
    
    private JugadoresDisponibles jugadoresDisponibles;
    private Partida[] partidas;
    private int partidasTotales;
    
    public AgregarBotonesJugadores (Partida[] partidas) {
        this.partidas = partidas;
    }
    
    public void setJugadoresDisponibles(JugadoresDisponibles jugadoresDisponibles) {
        this.jugadoresDisponibles = jugadoresDisponibles;
    }
    
    public void agregarBotonesAPanel(JPanel panel) {
        int alturaBoton = 90;
        calcularPartidasTotales();
        for (int i = 0; i < partidasTotales; i++) {
            JButton boton = new JButton(partidas[i].getNombre());
            boton.setBounds(0, alturaBoton*i, panel.getWidth(), alturaBoton);
            efectoLlamarJugador(boton, i);
            panel.add(boton);
        }
    }
    
    private void efectoLlamarJugador(JButton boton, int iterador) {
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                partidas[iterador].getVentana().setVisible(true);
                partidas[iterador].getVentana().getPausaDePartida().pausarPartida(false);
                partidas[iterador].getVentana().getReportes().agregarPanelesReportesGlobales();
                partidas[iterador].getVentana().getReportes().actualizarTodosLosLabels();
                jugadoresDisponibles.setVisible(false);
            }
            
        };
        boton.addActionListener(listener);
    }
    
    private void calcularPartidasTotales() {
        partidasTotales = 0;
        for (int i = 0; i < partidas.length; i++) {
            if (partidas[i] == null) {
                partidasTotales = i;
                return;
            }
        }
    }
    
}
