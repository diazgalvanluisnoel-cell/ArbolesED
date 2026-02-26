
public class Principal {
    
    public static void main (String [] args){
    
    Arbol <String> arbol = new Arbol <> ();
    
    arbol.insertar("A");
    arbol.insertar("B"); 
    arbol.insertar("C"); 
    arbol.insertar("D");
    
    System.out.println("Recorrido inorden:"); 
    arbol.inorden(arbol.getRaiz()); // Ejemplo: B A D C 
    
    System.out.println("\n\nRecorrido preorden:"); 
    arbol.preorden(arbol.getRaiz()); // Ejemplo: A B C D
    
    System.out.println("\n\nRecorrido postorden:"); 
    arbol.postorden(arbol.getRaiz()); // Ejemplo: B D C A
    
    
    }
}
