package utp.transformerds.alumno;

import java.util.Objects;
import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Resultado;

/** Arbol binario de busqueda ordenado por el ID del resultado. */
public final class IndiceAbb implements Estructuras.Indice {
    private static class Nodo {
        Resultado dato;
        Nodo izquierdo;
        Nodo derecho;

        Nodo(Resultado dato) {
            this.dato = dato;
        }
    }

    private Nodo raiz;
    private int cantidad;

    public boolean insertar(Resultado resultado) {
        Objects.requireNonNull(resultado, "El resultado no puede ser null");
        boolean[] insertado = {false};
        raiz = insertar(raiz, resultado, insertado);
        if (insertado[0]) {
            cantidad++;
        }
        return insertado[0];
    }

    private Nodo insertar(Nodo actual, Resultado resultado, boolean[] insertado) {
        if (actual == null) {
            insertado[0] = true;
            return new Nodo(resultado);
        }
        if (resultado.id() < actual.dato.id()) {
            actual.izquierdo = insertar(actual.izquierdo, resultado, insertado);
        } else if (resultado.id() > actual.dato.id()) {
            actual.derecho = insertar(actual.derecho, resultado, insertado);
        }
        return actual;
    }

    public Resultado buscar(long id) {
        Nodo actual = raiz;
        while (actual != null) {
            if (id == actual.dato.id()) {
                return actual.dato;
            }
            actual = id < actual.dato.id() ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public boolean eliminar(long id) {
        boolean[] eliminado = {false};
        raiz = eliminar(raiz, id, eliminado);
        if (eliminado[0]) {
            cantidad--;
        }
        return eliminado[0];
    }

    private Nodo eliminar(Nodo actual, long id, boolean[] eliminado) {
        if (actual == null) {
            return null;
        }
        if (id < actual.dato.id()) {
            actual.izquierdo = eliminar(actual.izquierdo, id, eliminado);
        } else if (id > actual.dato.id()) {
            actual.derecho = eliminar(actual.derecho, id, eliminado);
        } else {
            eliminado[0] = true;
            if (actual.izquierdo == null) {
                return actual.derecho;
            }
            if (actual.derecho == null) {
                return actual.izquierdo;
            }

            // Si tiene dos hijos, se reemplaza por el menor del subarbol derecho.
            Nodo sucesor = menor(actual.derecho);
            actual.dato = sucesor.dato;
            actual.derecho = eliminarMenor(actual.derecho);
        }
        return actual;
    }

    private Nodo menor(Nodo actual) {
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual;
    }

    private Nodo eliminarMenor(Nodo actual) {
        if (actual.izquierdo == null) {
            return actual.derecho;
        }
        actual.izquierdo = eliminarMenor(actual.izquierdo);
        return actual;
    }

    public Resultado[] enOrden() {
        Resultado[] salida = new Resultado[cantidad];
        int[] posicion = {0};
        recorrer(raiz, salida, posicion);
        return salida;
    }

    private void recorrer(Nodo actual, Resultado[] salida, int[] posicion) {
        if (actual != null) {
            recorrer(actual.izquierdo, salida, posicion);
            salida[posicion[0]++] = actual.dato;
            recorrer(actual.derecho, salida, posicion);
        }
    }

    public int cantidad() {
        return cantidad;
    }

    public int altura() {
        return altura(raiz);
    }

    private int altura(Nodo actual) {
        if (actual == null) {
            return 0;
        }
        return 1 + Math.max(altura(actual.izquierdo), altura(actual.derecho));
    }
}
