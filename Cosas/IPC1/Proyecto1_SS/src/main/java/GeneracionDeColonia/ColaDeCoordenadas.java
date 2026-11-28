
package GeneracionDeColonia;

import Exceptions.ColaException;

public class ColaDeCoordenadas {
    
    private int[][] coordenadas;
    private int ultimaPosicion;

    public ColaDeCoordenadas(int tamaño) {
        coordenadas = new int[tamaño][2];
        ultimaPosicion = -1;
    }
    
    public int[] getCoordenadas() {
        return coordenadas[0];
    }
    
    public int getCantidadElementos() {
        return ultimaPosicion + 1;
    }
    
    public void agregarCoordenadas (int coordX, int coordY) throws ColaException {
        if (colaLlena()) {
            throw new ColaException("La cola esta llena");
        }
        coordenadas[ultimaPosicion+1][0] = coordX;
        coordenadas[ultimaPosicion+1][1] = coordY;
        ultimaPosicion++;
    }
    
    public void sacarElemento(int indiceDelElemento) throws ColaException {
        indiceDelElemento++;
        if (colaVacia()) {
            throw new ColaException("La cola esta vacia");
        }
        for (int i = indiceDelElemento; i <= ultimaPosicion+1; i++) {
            coordenadas[i-1][0] = coordenadas[i][0];
            coordenadas[i-1][1] = coordenadas[i][1];
        }
        ultimaPosicion--;
    }
    
    public void eliminarConCoordenadas (int coordX, int coordY) throws ColaException {
        if (colaVacia()) {
            throw new ColaException("La cola esta vacia");
        }
        for (int i = 0; i <= ultimaPosicion; i++) {
            if (coordenadas[i][0] == coordX && coordenadas[i][1] == coordY) {
                sacarElemento(i);
            }
        }
    }
    
    private boolean colaVacia() {
        return ultimaPosicion == -1;
    }
    
    private boolean colaLlena() {
        return ultimaPosicion+1 == coordenadas.length;
    }
    
}
