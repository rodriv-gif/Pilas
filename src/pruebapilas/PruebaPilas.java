/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebapilas;

/**
 *
 * @author ligoh
 */
public class PruebaPilas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Pila<Integer> pila = new Pila<>();

        System.out.println("=== Prueba 1: pila recien creada ===");
        System.out.println("¿Esta vacia? " + pila.isEmpty());
        System.out.println("Tamaño: " + pila.size());

        System.out.println("\n=== Prueba 2: push (insertar 10, 20, 30) ===");
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println("Tamaño despues de insertar: " + pila.size());

        System.out.println("\n=== Prueba 3: peek (ver el tope sin sacarlo) ===");
        System.out.println("Tope: " + pila.peek());
        System.out.println("Tamaño (no cambia): " + pila.size());

        System.out.println("\n=== Prueba 4: pop (sacar en orden LIFO) ===");
        System.out.println("Sale: " + pila.pop());
        System.out.println("Sale: " + pila.pop());
        System.out.println("Tope actual: " + pila.peek());
        System.out.println("Tamaño: " + pila.size());

        System.out.println("\n=== Prueba 5: vaciar la pila ===");
        System.out.println("Sale: " + pila.pop());
        System.out.println("¿Esta vacia? " + pila.isEmpty());

        System.out.println("\n=== Prueba 6: pop en pila vacía (excepcion) ===");
        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
    
}
