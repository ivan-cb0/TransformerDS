# TAD informal y formal · TransformerDS

Este documento resume qué información guarda cada estructura y cómo debe comportarse. Los nombres de los métodos corresponden a las interfaces de `ds/Estructuras.java` y a las implementaciones del paquete `alumno/`.

## 1. TAD RepositorioMuestras

### Descripción informal

El repositorio almacena objetos `Muestra` que vienen de `train.csv`, `valid.csv` y `test.csv`. Se implementa con una lista simplemente enlazada. Cada nodo contiene una muestra y una referencia al siguiente nodo.

Operaciones:

- `insertar(muestra)`: agrega al final cuando el ID todavía no existe. Devuelve `true` si la agrega y `false` si el ID está repetido.
- `buscar(id)`: devuelve la muestra con ese ID o `null` si no existe.
- `eliminar(id)`: elimina la muestra encontrada. Devuelve `true` si la quitó o `false` si no estaba.
- `cantidad()`: devuelve el número de muestras.
- `estaVacio()`: operación predeterminada de la interfaz; devuelve `true` cuando `cantidad()` es cero.
- `recorrer()`: devuelve un arreglo nuevo con las muestras en el orden en que fueron agregadas.

### Invariantes

1. `cantidad` nunca es negativa.
2. No hay dos muestras con el mismo ID.
3. Si `cantidad == 0`, `inicio` y `fin` son `null`.
4. Si hay elementos, `inicio` y `fin` no son `null`.
5. El último nodo es `fin` y `fin.siguiente == null`.
6. El número de nodos que se recorre desde `inicio` coincide con `cantidad`.

### Contratos

**`boolean insertar(Muestra m)`**

- Precondición: `m` no es `null`; la clase `Muestra` valida que su ID y texto no estén vacíos.
- Si el ID no existe, agrega la muestra al final, aumenta `cantidad` en uno y devuelve `true`.
- Si el ID ya existe, no cambia la lista y devuelve `false`.

**`Muestra buscar(String id)`**

- Precondición: `id` no es `null`.
- No modifica la lista. Devuelve la muestra encontrada o `null`.

**`boolean eliminar(String id)`**

- Precondición: `id` no es `null`.
- Si lo encuentra, desconecta el nodo, actualiza `inicio` o `fin` cuando sea necesario, disminuye `cantidad` y devuelve `true`.
- Si no lo encuentra, deja el estado igual y devuelve `false`.

**`int cantidad()` y `boolean estaVacio()`**

- No modifican la estructura. Devuelven el contador y su condición de vacío.

**`Muestra[] recorrer()`**

- No modifica la lista. Devuelve un arreglo nuevo de longitud `cantidad`, respetando el orden de inserción.

## 2. Resumen de las otras estructuras

| Estructura | Datos y regla principal | Operaciones principales |
|---|---|---|
| Arreglo de etiquetas | El arreglo `clases` define la posición numérica de cada intención. | `codificar(clases, etiquetas)` devuelve un nuevo `int[]`; rechaza clases duplicadas, etiquetas desconocidas o repetidas. |
| Matriz de confusión | `int[][]` acumula conteos por clase. En modo simple usa fila real y columna predicha; en modo multi guarda TN, FP, FN y TP por clase. | `registrar(reales, predichas)` suma el conteo y `copia()` devuelve una copia profunda. |
| Cola FIFO | Nodos con referencias `frente` y `fin`. El primero que entra es el primero que sale. | `encolar`, `frente`, `desencolar`, `cantidad`. |
| Pila LIFO | Nodos enlazados desde `cima`. El último que entra es el primero en salir. | `apilar`, `cima`, `desapilar`, `cantidad`. |
| ABB | Cada nodo guarda un `Resultado`. Los IDs menores van a la izquierda y los mayores a la derecha. | `insertar`, `buscar`, `eliminar`, `enOrden`, `cantidad`, `altura`. |
| AVL | Es un ABB que guarda la altura de cada nodo y mantiene el balance con rotaciones. | Las mismas operaciones del ABB, con rotaciones simples y dobles después de insertar o eliminar. |

## 3. Reglas para las estructuras de índice

- Los árboles no admiten dos resultados con el mismo ID.
- El recorrido `enOrden()` devuelve un arreglo nuevo con los IDs de menor a mayor.
- La altura se cuenta en nodos: un árbol vacío tiene altura 0 y una hoja tiene altura 1.
- En el ABB, eliminar un nodo con dos hijos lo reemplaza por su sucesor inorden.
- En el AVL, después de modificar una rama se actualizan las alturas y se comprueba el factor de balance.
- El historial de la pila es independiente de los índices: eliminar un ID de los árboles no elimina ese resultado de la pila.

## 4. Casos importantes para probar

- Insertar dos muestras con el mismo ID: la segunda no debe agregarse.
- Eliminar el primer nodo, uno del medio y el último nodo de la lista.
- Desencolar el único elemento y luego volver a encolar.
- Desapilar hasta dejar vacía la pila y consultar la cima.
- Eliminar en el ABB un nodo hoja, un nodo con un hijo y un nodo con dos hijos.
- Insertar IDs en orden ascendente en ABB y AVL, y comparar sus alturas.
- Eliminar varios IDs del AVL y comprobar que conserva el balance.
- Pasar una etiqueta inexistente o repetida al arreglo.
- Registrar índices fuera de rango o repetidos en la matriz.
