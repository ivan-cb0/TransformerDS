# Cambios realizados sobre el proyecto base

Se mantuvo el proyecto TransformerDS original. Los cambios principales se hicieron en las clases de `alumno/` y en la selección de las estructuras desde `Main`.

| Archivo | Implementación realizada |
|---|---|
| `RepositorioEnlazado.java` | Lista simplemente enlazada con inserción al final, búsqueda, eliminación y recorrido. |
| `ColaInferencia.java` | Cola FIFO con nodos, frente y final. |
| `PilaHistorial.java` | Pila LIFO con nodos y cima. |
| `IndiceAbb.java` | Árbol binario de búsqueda por ID, con inserción, búsqueda, eliminación y recorrido inorden. |
| `IndiceAvl.java` | Árbol AVL con alturas y rotaciones para mantener el balance. |
| `ArregloEtiquetas.java` | Convierte las etiquetas a posiciones de un arreglo de enteros. |
| `MatrizConfusion.java` | Registra conteos de clasificación simple y multietiqueta y devuelve una copia profunda. |
| `Main.java` | Usa las implementaciones del equipo por defecto; se mantiene la opción `--ds referencia` para comparar. |

También se agregó `TAD_Y_COMPLEJIDAD.md` con el contrato del repositorio y el análisis básico de costos.

## Comprobaciones realizadas

- Compilación con `java Compilar.java`.
- Pruebas de contrato: `java -jar transformer-ds.jar verificar` (7 de 7 aprobadas).
- Entrenamiento con 14 épocas, semilla 42 y el dataset MASSIVE en español.
- Evaluación de test: 280 ejemplos, exactitud 91.79 % y macro-F1 0.9167.
- Prueba de consola con cola, pila, ABB y AVL.

El modelo ajustado y los archivos de evaluación están en la carpeta `resultados/`.
