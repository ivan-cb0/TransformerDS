package utp.transformerds.alumno;

import java.util.Objects;
import utp.transformerds.data.Muestra;
import utp.transformerds.ds.Estructuras;

/** Repositorio de muestras usando una lista simplemente enlazada. */
public final class RepositorioEnlazado implements Estructuras.Repositorio {
    private static class Nodo {
        Muestra dato;
        Nodo siguiente;

        Nodo(Muestra dato) {
            this.dato = dato;
        }
    }

    private Nodo inicio;
    private Nodo fin;
    private int cantidad;

    public boolean insertar(Muestra muestra) {
        Objects.requireNonNull(muestra, "La muestra no puede ser null");

        if (buscar(muestra.id()) != null) {
            return false;
        }

        Nodo nuevo = new Nodo(muestra);
        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        cantidad++;
        return true;
    }

    public Muestra buscar(String id) {
        Objects.requireNonNull(id, "El ID no puede ser null");
        Nodo actual = inicio;
        while (actual != null) {
            if (actual.dato.id().equals(id)) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean eliminar(String id) {
        Objects.requireNonNull(id, "El ID no puede ser null");
        Nodo actual = inicio;
        Nodo anterior = null;

        while (actual != null) {
            if (actual.dato.id().equals(id)) {
                if (anterior == null) {
                    inicio = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }

                if (actual == fin) {
                    fin = anterior;
                }
                cantidad--;
                if (cantidad == 0) {
                    inicio = null;
                    fin = null;
                }
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    public int cantidad() {
        return cantidad;
    }

    public Muestra[] recorrer() {
        Muestra[] salida = new Muestra[cantidad];
        Nodo actual = inicio;
        int i = 0;
        while (actual != null) {
            salida[i] = actual.dato;
            i++;
            actual = actual.siguiente;
        }
        return salida;
    }
}
