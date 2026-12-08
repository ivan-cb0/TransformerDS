package utp.transformerds.alumno;

import java.util.Objects;
import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Resultado;

/** Pila LIFO para conservar los últimos resultados procesados. */
public final class PilaHistorial implements Estructuras.Pila {
    private static class Nodo {
        Resultado dato;
        Nodo siguiente;

        Nodo(Resultado dato, Nodo siguiente) {
            this.dato = dato;
            this.siguiente = siguiente;
        }
    }

    private Nodo cima;
    private int cantidad;

    public void apilar(Resultado resultado) {
        Objects.requireNonNull(resultado, "El resultado no puede ser null");
        cima = new Nodo(resultado, cima);
        cantidad++;
    }

    public Resultado cima() {
        return cima == null ? null : cima.dato;
    }

    public Resultado desapilar() {
        if (cima == null) {
            return null;
        }
        Resultado salida = cima.dato;
        cima = cima.siguiente;
        cantidad--;
        return salida;
    }

    public int cantidad() {
        return cantidad;
    }
}
