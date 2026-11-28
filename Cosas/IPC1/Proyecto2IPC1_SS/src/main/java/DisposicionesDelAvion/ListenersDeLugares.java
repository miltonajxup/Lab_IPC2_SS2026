/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DisposicionesDelAvion;

import Pasajero.VerificacionComprarBoletos;
import Exceptions.ListaException;
import Listas.ListaGenerica;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public class ListenersDeLugares {
    
    private ListaGenerica<LugarDelAvion> asientosSeleccionados;
    private int lugaresSeleccionados;
    private int boletosSeleccionados;
    private boolean efectoActivado;
    
    public void setEfectoActivado(boolean efectoActivado) {
        this.efectoActivado = efectoActivado;
    }
    
    public void limpiarLugaresSeleccionados() {
        lugaresSeleccionados = 0;
        boletosSeleccionados = 0;
    }
    
    public void setValoresVuelo(VerificacionComprarBoletos verificacionBoletos) {
        efectoActivado = true;
        if (asientosSeleccionados == null) {
            this.asientosSeleccionados = verificacionBoletos.getAsientosElegidos();
        }
        this.boletosSeleccionados = verificacionBoletos.getBoletosSeleccionados();
    }
    
    public int getLugaresSeleccionados() {
        return lugaresSeleccionados;
    }
    
    public void listenerDePasillo(JButton boton) {
        ActionListener mensaje = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (efectoActivado) {
                    JOptionPane.showMessageDialog(null, "No puedes escojer un pasillo como asiento");
                }
            }
        };
        boton.addActionListener(mensaje);
    }
    
    public void listenerDeAsiento(LugarDelAvion lugar) {
        if (!lugar.getEstaOcupado()) {
            lugar.getBotonLugar().setBackground(Color.blue);
        } else {
            lugar.getBotonLugar().setBackground(Color.red);
        }
        ActionListener elegir = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (efectoActivado) {
                        efectoEleccion(lugar);
                    }
                } catch (ListaException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        lugar.agregarActionListener(elegir);
    }
    
    private void efectoEleccion(LugarDelAvion lugar) throws ListaException {
        if (!lugar.getEstaOcupado()) {
            if (!lugar.getEstaSeleccionado()) {
                lugaresSeleccionados++;
                if (lugaresSeleccionados > boletosSeleccionados) {
                    lugaresSeleccionados--;
                    JOptionPane.showMessageDialog(null, "No puede elegir mas boletos de los que se quieren comprar");
                    return;
                }
                lugar.seleccionarLugar(true);
                asientosSeleccionados.agregarElemento(lugar);
            } else {
                lugaresSeleccionados--;
                lugar.seleccionarLugar(false);
                asientosSeleccionados.eliminarPorContenido(lugar);
            }
        } else {
            JOptionPane.showMessageDialog(null, "No puedes seleccionar un lugar ocupado");
        }
    }
    
}
