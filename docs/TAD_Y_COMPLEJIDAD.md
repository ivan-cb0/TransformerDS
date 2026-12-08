# TAD y complejidad de las estructuras

## 1. TAD Repositorio de muestras

**Propósito:** guardar las muestras del dataset para que el programa pueda insertarlas, buscarlas, eliminarlas y recorrerlas.

**Datos:** una lista de nodos. Cada nodo guarda un objeto `Muestra` y una referencia al siguiente nodo. El repositorio conserva una referencia al primer y al último nodo, además de un contador.

**Operaciones:**

| Operación | Descripción |
|---|---|
| `insertar(muestra)` | Agrega la muestra al final si su ID todavía no existe. |
| `buscar(id)` | Busca una muestra por su ID. Si no existe, devuelve `null`. |
| `eliminar(id)` | Retira la muestra con ese ID. Devuelve `false` si no la encuentra. |
| `cantidad()` | Devuelve la cantidad de muestras guardadas. |
| `estaVacio()` | Indica si el repositorio no tiene muestras. |
| `recorrer()` | Devuelve un arreglo nuevo con las muestras en orden de inserción. |

### Invariantes

- La cantidad nunca es negativa.
- No se guardan dos muestras con el mismo ID.
- Si la cantidad es cero, el inicio y el final son `null`.
- Si hay elementos, el último nodo no apunta a otro nodo.
- La cantidad coincide con el número de nodos de la lista.

### Contrato de insertar

**Precondición:** la muestra no es `null` y su ID no está guardado.

**Postcondición si el ID no existe:** devuelve `true`, agrega la muestra al final y aumenta la cantidad en uno.

**Postcondición si el ID ya existe:** devuelve `false` y no modifica la lista.

### Contrato de eliminar

**Precondición:** se recibe un ID válido.

**Postcondición si existe:** devuelve `true`, retira el nodo y disminuye la cantidad en uno.

**Postcondición si no existe:** devuelve `false` y conserva el estado.

## 2. Complejidad de las estructuras

En la tabla, `n` es la cantidad de elementos, `h` es la altura del árbol y `k` es la cantidad de clases.

| Estructura | Operación | Costo aproximado | Explicación sencilla |
|---|---|---:|---|
| Lista enlazada | Insertar | O(n) | Primero revisa que el ID no esté repetido y después agrega al final. |
| Lista enlazada | Buscar / eliminar | O(n) | Puede tener que revisar todos los nodos. |
| Lista enlazada | Cantidad | O(1) | Usa un contador. |
| Lista enlazada | Recorrer | O(n) | Visita cada nodo una vez. |
| Cola | Encolar / desencolar / frente | O(1) | Tiene referencias al inicio y al final. |
| Pila | Apilar / desapilar / cima | O(1) | Trabaja directamente con el primer nodo. |
| ABB | Buscar / insertar / eliminar | O(h) | Depende de la altura; puede llegar a O(n) si se degenera. |
| ABB | Recorrido inorden | O(n) | Visita todos los nodos. |
| AVL | Buscar / insertar / eliminar | O(log n) | Mantiene el árbol balanceado. |
| AVL | Recorrido inorden | O(n) | Visita todos los nodos. |
| Arreglo de etiquetas | Codificar | O(k² + k·e + e²) | Compara clases y etiquetas para encontrar posiciones y evitar repetidos. |
| Matriz de confusión | Registrar | O(k + r + p) | Revisa las clases y los índices reales y predichos. |
| Matriz de confusión | Copiar | O(k²) simple | Copia todas las filas y columnas de la matriz. |

`e` representa la cantidad de etiquetas recibidas, `r` la cantidad de índices reales y `p` la cantidad de índices predichos. En el modo multietiqueta la matriz tiene cuatro columnas por clase.

## 3. Uso dentro del programa

- El repositorio y la lista enlazada guardan las muestras que se leen de `data/massive-es/`.
- El arreglo convierte los nombres de las intenciones en números para el entrenamiento.
- La matriz registra las predicciones para evaluar el modelo.
- La cola conserva las solicitudes pendientes en orden de llegada (FIFO).
- La pila conserva los resultados procesados y permite consultar el último (LIFO).
- El ABB y el AVL guardan resultados por ID para buscarlos y eliminarlos.

Las implementaciones propias están en `src/main/java/utp/transformerds/alumno/`. Las interfaces que deben cumplir están en `src/main/java/utp/transformerds/ds/Estructuras.java`.
