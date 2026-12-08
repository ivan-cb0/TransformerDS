package utp.transformerds.alumno;

import java.util.Objects;
import utp.transformerds.ds.Estructuras;

/** Convierte nombres de etiquetas en posiciones de un arreglo. */
public final class ArregloEtiquetas implements Estructuras.Etiquetas {
    public int[] codificar(String[] clases, String[] etiquetas) {
        Objects.requireNonNull(clases, "Las clases no pueden ser null");
        Objects.requireNonNull(etiquetas, "Las etiquetas no pueden ser null");

        // Las clases deben ser únicas para que cada etiqueta tenga un solo índice.
        for (int i = 0; i < clases.length; i++) {
            if (clases[i] == null) {
                throw new IllegalArgumentException("No puede haber clases null.");
            }
            for (int j = i + 1; j < clases.length; j++) {
                if (clases[i].equals(clases[j])) {
                    throw new IllegalArgumentException("Hay una clase repetida: " + clases[i]);
                }
            }
        }

        int[] salida = new int[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            if (etiquetas[i] == null) {
                throw new IllegalArgumentException("La etiqueta no puede ser null.");
            }

            int posicion = -1;
            for (int j = 0; j < clases.length; j++) {
                if (clases[j].equals(etiquetas[i])) {
                    posicion = j;
                    break;
                }
            }
            if (posicion == -1) {
                throw new IllegalArgumentException("Etiqueta desconocida: " + etiquetas[i]);
            }

            // No se permite repetir una misma etiqueta en la entrada.
            for (int j = 0; j < i; j++) {
                if (salida[j] == posicion) {
                    throw new IllegalArgumentException("Etiqueta repetida: " + etiquetas[i]);
                }
            }
            salida[i] = posicion;
        }
        return salida;
    }
}
