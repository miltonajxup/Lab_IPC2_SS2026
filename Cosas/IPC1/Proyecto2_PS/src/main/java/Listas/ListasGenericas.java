
package Listas;

public class ListasGenericas<T> {
    
    private NodoGenerico<T> inicio;
    private NodoGenerico<T> fin;
    private int tamaño;
    
    public NodoGenerico<T> getInicio(){
        return inicio;
    }
    public int getTamaño(){
        return tamaño;
    }
    
    public void agregarAlFinal(T elemento1, T elemento2){
        NodoGenerico<T> nuevoElemento = new NodoGenerico(elemento1, elemento2);
        tamaño++;
        if(listaVacia()){
            inicio = nuevoElemento;
            
        }else{
            fin.setSiguiente(nuevoElemento);
        }
        fin = nuevoElemento;
        System.out.println("tamaño "+tamaño);
    }
    private boolean listaVacia(){
        return inicio == null;
    }
    public void usarPPrimero(){
        if(inicio == null){
            return;
        }
        inicio = inicio.getSiguiente();
        if(inicio == null){
            fin = null;
        }
        tamaño--;
        System.out.println("tamaño "+tamaño);
    }
    public NodoGenerico obtenerNodo(int busqueda){
        NodoGenerico nodoActual = inicio;
        for(int i=0; i<=busqueda; i++){
            nodoActual = nodoActual.getSiguiente();
        }
        return nodoActual;
    }
    public void eliminarNodo(int busqueda){
        if(busqueda == 0){
            inicio = inicio.getSiguiente();
            if(inicio == null){
                fin = null;
            }
        } else {
            NodoGenerico anterior = obtenerNodo(busqueda);
            NodoGenerico nodoAEliminar = anterior.getSiguiente();
            NodoGenerico nodoSiguiente = nodoAEliminar.getSiguiente();
            anterior.setSiguiente(nodoSiguiente);
        }
        tamaño--;
        System.out.println("tamaño "+tamaño);
    }
    
}
