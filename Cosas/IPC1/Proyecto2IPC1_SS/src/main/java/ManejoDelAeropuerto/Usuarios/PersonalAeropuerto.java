/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoDelAeropuerto.Usuarios;

/**
 *
 * @author millin-115
 */
public class PersonalAeropuerto {
    
    private final String usuario;
    private final String contraseña;
    private final String aerolineaTrabajo;

    public PersonalAeropuerto(String usuario, String contraseña, String aerolineaTrabajo) {
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.aerolineaTrabajo = aerolineaTrabajo;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContraseña() {
        return contraseña;
    }
    
    public String getAerolinea() {
        return aerolineaTrabajo;
    }
    
}
