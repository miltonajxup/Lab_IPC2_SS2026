/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Usuarios;

/**
 *
 * @author millin-115
 */
public class Operador extends PersonalAeropuerto {
    
    private final String aeropuertoTrabajo;

    public Operador(String usuario, String contraseña, String aerolineaTrabajo, String aeropuertoTrabajo) {
        super(usuario, contraseña, aerolineaTrabajo);
        this.aeropuertoTrabajo = aeropuertoTrabajo;
    }
    
    public String getAeropuerto() {
        return aeropuertoTrabajo;
    }
    
}
