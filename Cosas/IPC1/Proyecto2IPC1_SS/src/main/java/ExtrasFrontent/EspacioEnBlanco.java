/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExtrasFrontent;

import Exceptions.CreacionDeElementoException;

/**
 *
 * @author millin-115
 */
public class EspacioEnBlanco {
    public void verificar(String texto) throws CreacionDeElementoException {
        if (texto.isBlank()) {
            throw new CreacionDeElementoException("No puedes dejar un espacio en blanco");
        }
    }
}
