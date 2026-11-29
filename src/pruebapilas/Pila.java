/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebapilas;

/**
 *
 * @author ligoh
 */
/*
 * Implementación de una pila (estructura LIFO) mediante nodos enlazados.
 * Autor: Rodrigo Hernandez Perez
 * Matrícula: 20251045
 * @param <T> tipo de dato que almacena la pila
 */
public class Pila<T> {
    private Nodo<T> tope;
    private int tamano;

    // Constructor: crea una pila vacía.
    public Pila() {
        this.tope = null;
        this.tamano = 0;
    }

    // Inserta un elemento en el tope de la pila.
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(this.tope); // el nuevo nodo apunta al antiguo tope
        this.tope = nuevo;             // y se convierte en el nuevo tope
        this.tamano++;
    }

    /*
     * Elimina y devuelve el elemento del tope de la pila.
     * return el elemento eliminado
     * throws IllegalStateException si la pila está vacía
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        T valor = this.tope.getDato();
        this.tope = this.tope.getSiguiente(); // el segundo pasa a ser el nuevo tope
        this.tamano--;
        return valor;
    }

    /*
     * Devuelve el elemento del tope sin eliminarlo.
     * return el elemento del tope
     * throws IllegalStateException si la pila está vacía
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return this.tope.getDato();
    }

    /*
     * Indica si la pila no contiene elementos.
     * return true si la pila está vacía, false en caso contrario
     */
    public boolean isEmpty() {
        return this.tope == null;
    }

    /*
     * Devuelve la cantidad de elementos de la pila.
     * return número de elementos
     */
    public int size() {
        return this.tamano;
    }
}
