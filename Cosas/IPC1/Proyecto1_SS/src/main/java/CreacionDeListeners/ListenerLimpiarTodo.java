
package CreacionDeListeners;

import CreacionDeListeners.Fertil.ListenersDeFertil;
import GeneracionDeColonia.Celda;
import Exceptions.CreditosException;
import GeneracionDeColonia.ColaDeCoordenadas;
import MySpaceColony.GestorDeRecursos;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class ListenerLimpiarTodo {
    
    private final Celda[][] colonia;
    private final ColaDeCoordenadas colaCoordenadasLimpieza;
    private final ListenersDeFertil listenerDeFertil;
    private final GestorDeRecursos recursos;
    
    public ListenerLimpiarTodo (Celda[][] colonia, ColaDeCoordenadas colaCoordenadasLimpieza, ListenersDeFertil listenerDeFertil, GestorDeRecursos recursos) {
        this.colonia = colonia;
        this.colaCoordenadasLimpieza = colaCoordenadasLimpieza;
        this.listenerDeFertil = listenerDeFertil;
        this.recursos = recursos;
    }
    
    public void agregarEfectoDeLimpiezaTotal(JButton boton) {
        ActionListener efectoLimpiarTodo = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    limpiarTodosLosBotones();
                } catch (CreditosException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        };
        boton.addActionListener(efectoLimpiarTodo);
    }
    
    private void limpiarTodosLosBotones() throws CreditosException {
        
        int botonesALimpiar = colaCoordenadasLimpieza.getCantidadElementos();
        
        if (botonesALimpiar*15 > recursos.getCreditos()) {
            throw new CreditosException("No tienes creditos suficientes para limpiar todo");
        }
        
        int coordX;
        int coordY;
        
        for (int i = 0; i < botonesALimpiar; i++) {
            coordX = colaCoordenadasLimpieza.getCoordenadas()[0];
            coordY = colaCoordenadasLimpieza.getCoordenadas()[1];
            
            if (colonia[coordY][coordX].getCompañero() != null) {
                i++;
            }
            
            listenerDeFertil.efectoDeLimpieza(colonia[coordY][coordX]);
        }
        
    }
}
