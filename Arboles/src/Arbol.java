
public class Arbol <E> {
    
    private Nodo <E> raiz;
    
    public Arbol() { 
        raiz = null; 
    } 

// Verifica si el árbol está vacío
   public boolean isEmpty() { 
       return raiz == null;
   }
   
   public void insertar(E dato) { 
       if (raiz == null) { 
           raiz = new Nodo <> (dato);
       } else { 
           insertarRec(raiz, dato); 
       } 
   }
   
   private void insertarRec(Nodo<E> nodo, E dato) { 
       
       if (nodo.getIzquierda() == null) {
           nodo.setIzquierda(new Nodo<>(dato));
       } else if (nodo.getDerecha() == null) { 
        nodo.setDerecha(new Nodo<>(dato));
       } else {
    // Si ambos hijos están ocupados, seguimos por la izquierda 
    insertarRec(nodo.getIzquierda(), dato); 
} 
}

   // Recorrido inorden 
   public void inorden(Nodo<E> nodo) {
       
       if (nodo != null) { 
           
         inorden(nodo.getIzquierda()); 
         System.out.print(nodo.getDato() + " ");
         inorden(nodo.getDerecha()); 
       }
   }
   
    // Recorrido preorden (nodo - izquierda - derecha) 
    public void preorden(Nodo<E> nodo) {
        if (nodo != null) {
            System.out.print(nodo.getDato() + " ");
            preorden(nodo.getIzquierda());
            preorden(nodo.getDerecha());
        }
    }
    
    // Recorrido postorden (izquierda - derecha - nodo) 
    public void postorden(Nodo<E> nodo) {
        if (nodo != null) {
            postorden(nodo.getIzquierda());
            postorden(nodo.getDerecha());
            System.out.print(nodo.getDato() + " ");
        }
    }

    public Nodo<E> getRaiz() {
        return raiz;
    }
    
    
}
