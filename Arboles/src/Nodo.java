
public class Nodo <E>{
    
    E dato;
    Nodo <E> izquierda;
    Nodo <E> derecha;

    public Nodo(E dato) {
        this.dato = dato;
        this.izquierda = null;
        this.derecha = null;
    }

    public Nodo(E dato, Nodo<E> izquierda, Nodo<E> dercegha) {
        this.dato = dato;
        this.izquierda = izquierda;
        this.derecha = dercegha;
    }
    

    public E getDato() {
        return dato;
    }

    public void setDato(E dato) {
        this.dato = dato;
    }

    public Nodo<E> getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(Nodo<E> izquierda) {
        this.izquierda = izquierda;
    }

    public Nodo<E> getDerecha() {
        return derecha;
    }

    public void setDerecha(Nodo<E> dercegha) {
        this.derecha = dercegha;
    }
    
   
    @Override
    public String toString() {
        return "Nodo {" + "Dato = " + dato + ", Izquierda=" + izquierda + ", Dercegha=" + derecha + '}';
    }
    
    
    
    
}
