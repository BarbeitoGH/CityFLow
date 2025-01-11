package com.example.cityflow.Estructuras;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ListaEnlazada<T> implements Iterable<T> {

    private static class Nodo<T> {
        T data;
        Nodo<T> next;

        public Nodo(T data) {
            this.data = data;
        }
    }

    Nodo<T> head;
    Nodo<T> cola;
    int size;

    public ListaEnlazada() {
        this.head = null;
        this.cola = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void insert(T data) {
        Nodo<T> newNodo = new Nodo<>(data);
        if (isEmpty()) {
            this.cola = newNodo;
        }
        newNodo.next = this.head;
        this.head = newNodo;
        this.size++;
    }

    public T remove() {
        T data = null;
        Nodo<T> aux = this.head;
        if (!isEmpty()) {
            this.head = aux.next;
            data = aux.data;
            size--;
        }
        return data;
    }

    public int size() {
        return this.size;
    }

    // Nueva función: convertir a ArrayList

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
    // Implementar la interfaz Iterable
}
