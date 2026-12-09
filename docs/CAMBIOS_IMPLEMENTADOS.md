# Cambios implementados sobre el proyecto base

Se mantuvo la estructura general del proyecto TransformerDS. La mayor parte de la implementación propia está en el paquete `utp.transformerds.alumno`; también se conectaron las implementaciones en `Main` mediante la selección predeterminada `alumno`.

| Archivo | Trabajo realizado |
|---|---|
| `RepositorioEnlazado.java` | Lista simplemente enlazada con inserción al final, búsqueda, eliminación y recorrido. |
| `ColaInferencia.java` | Cola FIFO con nodos, frente y final. |
| `PilaHistorial.java` | Pila LIFO con nodos y cima. |
| `IndiceAbb.java` | Árbol binario de búsqueda por ID, con inserción, búsqueda, eliminación y recorrido inorden. |
| `IndiceAvl.java` | Árbol AVL con alturas y rotaciones para mantener el balance. |
| `ArregloEtiquetas.java` | Convierte las etiquetas de texto en posiciones numéricas. |
| `MatrizConfusion.java` | Registra conteos de clasificación simple y multietiqueta y devuelve una copia profunda. |
| `Main.java` | Utiliza las estructuras del estudiante por defecto; conserva la opción `--ds referencia` para comparación. |

## Comprobaciones realizadas

- Compilación con `java Compilar.java`.
- Verificación de contratos con `java -jar transformer-ds.jar verificar`: 7 de 7 estructuras aprobadas.
- Entrenamiento de 14 épocas con semilla 42 sobre MASSIVE 1.1 en español.
- Evaluación del conjunto de prueba: 280 ejemplos, exactitud 91.79 % y macro-F1 0.9167.
- Prueba de la demo y de la consola con la selección `--ds alumno`.

El modelo ajustado y los archivos de evaluación se encuentran en `resultados/`.
