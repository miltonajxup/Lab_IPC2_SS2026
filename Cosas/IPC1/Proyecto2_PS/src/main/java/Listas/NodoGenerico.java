
package Listas;

public class NodoGenerico<T> {
    
    private T elemento1;
    private T elemento2;
    private NodoGenerico siguiente;
    
    public NodoGenerico (T elemento1, T elemento2){
        this.elemento1 = elemento1;
        this.elemento2 = elemento2;
    }
    public T getElemento1(){
        return elemento1;
    }
    public T getElemento2() {
        return elemento2;
    }
    public void setSiguiente(NodoGenerico siguiente) {
        this.siguiente = siguiente;
    }
    public NodoGenerico getSiguiente() {
        return siguiente;
    }
    
}
