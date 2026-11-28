
package CreacionDeListeners.Fertil;

import ArreglosExtrasDeOpciones.Abono;
import GeneracionDeColonia.Celda;
import HilosDeFertil.HiloDePlantas;
import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Planta;
import Exceptions.EfectoInferiorException;
import java.util.Random;
import javax.swing.JOptionPane;

public class EfectoDePlantas {
    
    private ListenersDeFertil fertil;
    
    public EfectoDePlantas (ListenersDeFertil fertil) {
        this.fertil = fertil;
    }
    
    public void efectoPlanta(Celda celda, Planta planta) {
        int vecesQueRecolecta = 1;
        
        if (planta instanceof PlantaArbol) {
            vecesQueRecolecta = numeroAleatorio();
        }
        
        celda.setPlanta(planta);
        fertil.getRecursos().modificacionDeValoresSemilla(-planta.getCantidadNecesariaParaSembrar(), planta);
        HiloDePlantas hiloDeCelda = new HiloDePlantas(fertil, celda, vecesQueRecolecta, planta);
        celda.setHiloDelBoton(hiloDeCelda);
        celda.getHiloDelBoton().start();
        celda.setTienePlanta(true);
        actualizarReportes();
    }
    
    private void actualizarReportes() {
        fertil.getVentana().getArreglos().getPartidas()[fertil.getVentana().getNumeroPartidaActual()].actualizarCeldasSembradas();
        fertil.getVentana().getReportes().calcularCeldasSembradasTotales();
    }
    
    private int numeroAleatorio() {
        Random random = new Random();
        int repeticiones = random.nextInt(5, 11);
        return repeticiones;
    }
    
    public void reduccionTiempoPorAbono(Celda celda, Abono abono) {
        try {
            verificacionDelEfecto(celda, abono);
            celda.setMejoraDeAbono(abono.getMejoraDeTierra());
            abono.modificarUnidadesExistentes(-1);
            celda.setUnidadesPorCosecha(abono.getUnidadesPorCosecha());
        } catch (EfectoInferiorException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void verificacionDelEfecto(Celda celda, Abono abono) throws EfectoInferiorException {
        if (abono.getMejoraDeTierra() < celda.getMejoraDeAbono()) {
            throw new EfectoInferiorException("Esta celda tiene un abono mejor");
        }
    }
    
}
