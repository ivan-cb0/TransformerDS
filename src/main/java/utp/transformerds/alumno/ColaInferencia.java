package utp.transformerds.alumno;

import java.util.Objects;
import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Solicitud;

/** Cola FIFO de solicitudes pendientes, implementada con nodos. */
public final class ColaInferencia implements Estructuras.Cola {
    private static class Nodo {
        Solicitud dato;
        Nodo siguiente;

        Nodo(Solicitud dato) {
            this.dato = dato;
        }
    }

    private Nodo frente;
    private Nodo fin;
    private int cantidad;

    public void encolar(Solicitud solicitud) {
        Objects.requireNonNull(solicitud, "La solicitud no puede ser null");
        Nodo nuevo = new Nodo(solicitud);
        if (fin == null) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        cantidad++;
    }

    public Solicitud frente() {
        return frente == null ? null : frente.dato;
    }

    public Solicitud desencolar() {
        if (frente == null) {
            return null;
        }
        Solicitud salida = frente.dato;
        frente = frente.siguiente;
        cantidad--;
        if (frente == null) {
            fin = null;
        }
        return salida;
    }

    public int cantidad() {
        return cantidad;
    }
}
