
package VentanasDeDatosPartida;

import CreacionesDelJugador.Arbol.PlantaArbol;
import CreacionesDelJugador.Gallina.AnimalGallina;
import CreacionesDelJugador.Semillas.PlantaDeGrano;
import CreacionesDelJugador.Vaca.AnimalVaca;
import Exceptions.CreacionDelUsuarioException;
import MySpaceColony.Partida;
import ValidadoresDelFrontent.IngresaEspacioEnBlanco;
import javax.swing.JOptionPane;

public class RevisionDePartida {
    
    private Partida[] partidas;
    private PlantaDeGrano[] plantasDeGrano;
    private PlantaArbol[] plantasArbol;
    private AnimalGallina[] gallinas;
    private AnimalVaca[] vacas;
    private MenuPrincipal menuPrincipal;
    private CrearUsuario nuevoUsuario;
    private IngresaEspacioEnBlanco espacioBlanco;
    private int partidasCreadas;
    
    public RevisionDePartida (PlantaDeGrano[] plantasDeGrano, PlantaArbol[] plantasArbol, AnimalGallina[] gallinas, AnimalVaca[] vacas,
            MenuPrincipal menuCargarPartida, Partida[] partidas, CrearUsuario nuevoUsuario) {
        this.plantasDeGrano = plantasDeGrano;
        this.plantasArbol = plantasArbol;
        this.gallinas = gallinas;
        this.vacas = vacas;
        this.menuPrincipal = menuCargarPartida;
        this.partidas = partidas;
        this.nuevoUsuario = nuevoUsuario;
        espacioBlanco = new IngresaEspacioEnBlanco();
    }
    
    public void crearPartida(){
        try {
            buscarIteradorLibre();
            revisarNombresDuplicados();
            String nombre = nuevoUsuario.getEspacioNombre().getText();
            String nickname = nuevoUsuario.getEspacioNick().getText();
            partidas[partidasCreadas] = new Partida(partidas, plantasDeGrano, plantasArbol, gallinas, vacas, menuPrincipal, nombre, nickname);
            partidas[partidasCreadas].setNumeroDePartida(partidasCreadas);
            partidas[partidasCreadas].iniciarPartida();
            partidasCreadas++;
            nuevoUsuario.setVisible(false);
            limpiarEspaciosDeDatos();
        } catch (CreacionDelUsuarioException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void buscarIteradorLibre() throws CreacionDelUsuarioException {
        for (int i = 0; i < partidas.length; i++) {
            if (partidas[i] == null) {
                partidasCreadas = i;
                return;
            }
        }
        throw new CreacionDelUsuarioException("Ya no puedes Crear mas partidas");
    }
    
    private void revisarNombresDuplicados() throws CreacionDelUsuarioException {
        String propuestaNombre = nuevoUsuario.getEspacioNombre().getText();
        String propuestaNick = nuevoUsuario.getEspacioNick().getText();
        
        espacioBlanco.revisarEspacioEnBlanco(propuestaNombre);
        espacioBlanco.revisarEspacioEnBlanco(propuestaNick);
        
        if (partidas[0] != null) {
            String nombreActual;
            for (int i = 0; i < partidasCreadas; i++) {
                nombreActual = partidas[i].getNombre().toLowerCase();
                if (propuestaNombre.toLowerCase().equals(nombreActual)) {
                    throw new CreacionDelUsuarioException("No puedes usar este nombre porque ya esta siendo usado");
                }
            }
            String nicknameActual;
            for (int i = 0; i < partidasCreadas; i++) {
                nicknameActual = partidas[i].getNickname().toLowerCase().toLowerCase();
                if (propuestaNick.equals(nicknameActual)) {
                    throw new CreacionDelUsuarioException("No puedes usar este nickname porque ya esta siendo usado");
                }
            }
        }
        if (propuestaNombre.equals(propuestaNick)) {
            throw new CreacionDelUsuarioException("No puedes tener lo mismo en Nombre y Nick");
        }
    }
    
    private void limpiarEspaciosDeDatos() {
        nuevoUsuario.getEspacioNombre().setText("");
        nuevoUsuario.getEspacioNick().setText("");
    }
    
}
