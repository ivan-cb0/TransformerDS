package utp.transformerds.alumno;

import java.util.Objects;
import utp.transformerds.ds.Estructuras;

/** Matriz de confusion para clasificacion simple o multietiqueta. */
public final class MatrizConfusion implements Estructuras.Matriz {
    private final int[][] celdas;
    private final boolean multi;

    public MatrizConfusion(int clases, boolean multi) {
        if (clases <= 0) {
            throw new IllegalArgumentException("La cantidad de clases debe ser mayor que cero.");
        }
        this.celdas = new int[clases][multi ? 4 : clases];
        this.multi = multi;
    }

    public void registrar(int[] reales, int[] predichas) {
        Objects.requireNonNull(reales, "Los índices reales no pueden ser null");
        Objects.requireNonNull(predichas, "Los índices predichos no pueden ser null");
        int clases = celdas.length;

        boolean[] realesMarcadas = new boolean[clases];
        boolean[] predichasMarcadas = new boolean[clases];
        validarIndices(reales, realesMarcadas);
        validarIndices(predichas, predichasMarcadas);

        if (!multi) {
            if (reales.length != 1 || predichas.length != 1) {
                throw new IllegalArgumentException("En modo simple se necesita un índice real y uno predicho.");
            }
            celdas[reales[0]][predichas[0]]++;
            return;
        }

        // En multietiqueta las columnas se guardan como TN, FP, FN y TP.
        for (int i = 0; i < clases; i++) {
            boolean real = realesMarcadas[i];
            boolean predicha = predichasMarcadas[i];
            if (!real && !predicha) {
                celdas[i][0]++; // TN
            } else if (!real) {
                celdas[i][1]++; // FP
            } else if (!predicha) {
                celdas[i][2]++; // FN
            } else {
                celdas[i][3]++; // TP
            }
        }
    }

    private void validarIndices(int[] indices, boolean[] marcados) {
        for (int indice : indices) {
            if (indice < 0 || indice >= marcados.length) {
                throw new IllegalArgumentException("Índice de clase fuera de rango: " + indice);
            }
            if (marcados[indice]) {
                throw new IllegalArgumentException("No se permiten índices repetidos: " + indice);
            }
            marcados[indice] = true;
        }
    }

    public int[][] copia() {
        int[][] copia = new int[celdas.length][];
        for (int i = 0; i < celdas.length; i++) {
            copia[i] = celdas[i].clone();
        }
        return copia;
    }
}
