/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CreacionesDelJugador.Productos;

import CreacionesDelJugador.Animal;
import Exceptions.CreacionDelUsuarioException;
import ValidadoresDelFrontent.IngresaEspacioEnBlanco;
import VentanasDeDatosPartida.MenuParaCrear;
import javax.swing.JOptionPane;

/**
 *
 * @author millin-115
 */
public abstract class VerificacionParaCrearProducto {
    
    private MenuParaCrear menuCrear;
    private DiseñadorDeProducto diseñador;
    private IngresaEspacioEnBlanco espacioEnBlanco;
    protected PlantillaProducto[] plantillas;
    private Animal animal;
    protected String nombre;
    private String iconoSeleccionado;
    
    public VerificacionParaCrearProducto(MenuParaCrear menuCrear, DiseñadorDeProducto diseñador) {
        this.menuCrear = menuCrear;
        this.diseñador = diseñador;
        espacioEnBlanco = new IngresaEspacioEnBlanco();
    }
    
    protected MenuParaCrear getMenuCrear() {
        return menuCrear;
    }
    
    protected DiseñadorDeProducto getDiseñador() {
        return diseñador;
    }
    
    protected IngresaEspacioEnBlanco getEspacioEnBlanco() {
        return espacioEnBlanco;
    }
    
    protected PlantillaProducto[] getPlantillas() {
        return plantillas;
    }
    
    public void setAnimal(Animal animal) {
        this.animal = animal;
    }
    
    public Animal getAnimal() {
        return animal;
    }
    
    protected String getIconoSeleccionado() {
        return iconoSeleccionado;
    }
    
    public void setIcono(String iconoSeleccionado) {
        this.iconoSeleccionado = iconoSeleccionado;
    }
    
    public void validadorDeProducto() {
        try {
            validarNombre();
            revisarImagenSeleccionada();
            revisarNumeros();
            revisarPorcentajes();
            crearProducto();
            diseñador.setVisible(false);
            menuCrear.setVisible(true);
            diseñador.limpiarTextField();
            diseñador.limpiarEspacioProductosActuales();
            iconoSeleccionado = null;
        } catch (CreacionDelUsuarioException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public abstract void colocarProductosActuales(Animal animal) ;
    
    protected abstract void validarNombre() throws CreacionDelUsuarioException ;
    
    protected abstract void crearProducto() ;
    
    protected void revisarImagenSeleccionada() throws CreacionDelUsuarioException {
        if (iconoSeleccionado == null) {
            throw new CreacionDelUsuarioException("No has seleccionado una imagen");
        }
    }
    
    private void revisarNumeros() throws CreacionDelUsuarioException {
        int porcentajePropuesto;
        for (int i = 0; i < plantillas.length; i++) {
            try {
                porcentajePropuesto = Integer.parseInt(plantillas[i].getEspacioPorcentaje().getText());
            } catch (NumberFormatException e) {
                throw new CreacionDelUsuarioException("Los porcentajes tienen que ser numeros");
            }
        }
    }
    
    private void revisarPorcentajes() throws CreacionDelUsuarioException {
        int sumaDePorcentajes = 0;
        for (int i = 0; i < getPlantillas().length; i++) {
            sumaDePorcentajes += Integer.parseInt(getPlantillas()[i].getEspacioPorcentaje().getText());
        }
        if (sumaDePorcentajes < 100) {
            throw new CreacionDelUsuarioException("Los productos tienen que sumar un 100%");
        }
        if (sumaDePorcentajes > 100) {
            throw new CreacionDelUsuarioException("Tus porcentajes son mas de 100%");
        }
    }
    
}
