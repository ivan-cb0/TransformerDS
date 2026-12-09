# Arquitectura, complejidad y resultados · TransformerDS

## 1. Arquitectura general

TransformerDS tiene un flujo de entrenamiento y otro de inferencia. Las estructuras propias se conectan mediante las interfaces de `src/main/java/utp/transformerds/ds/Estructuras.java`.

### Flujo de entrenamiento y evaluación

```mermaid
flowchart TD
    A[train.csv y valid.csv] --> B[Lectura y validación del Dataset]
    B --> C[RepositorioEnlazado]
    C --> D[ArregloEtiquetas]
    D --> E[Transformer Encoder]
    E --> F[Ajuste fino con Adam]
    F --> G[Selección de época con validación]
    G --> H[test.csv]
    H --> I[MatrizConfusion]
    I --> J[Métricas y modelo ajustado]
```

1. `Dataset` lee y valida los archivos CSV.
2. Cada partición se carga en `RepositorioEnlazado`, que evita IDs duplicados y conserva el orden de inserción.
3. `ArregloEtiquetas` convierte las intenciones a posiciones numéricas.
4. El motor carga `modelo/base.tds` y realiza ajuste fino con los ejemplos de entrenamiento.
5. En cada época se mide el resultado sobre validación y se guarda la mejor época según macro-F1 (desempate por menor pérdida).
6. `Evaluacion` clasifica los ejemplos de test y utiliza `MatrizConfusion` para guardar los conteos y calcular las métricas.

### Flujo de inferencia desde la consola

```mermaid
flowchart TD
    A[Usuario escribe una solicitud] --> B[ColaInferencia FIFO]
    B --> C[Main y ServicioInferencia]
    C --> D[Transformer: predicción]
    D --> E[PilaHistorial LIFO]
    D --> F[IndiceAbb]
    D --> G[IndiceAvl]
    E --> H[Consulta del último resultado]
    F --> I[Búsqueda, eliminación y recorrido]
    G --> I
```

1. Cada texto nuevo recibe un ID y se agrega a `ColaInferencia`.
2. Al procesar, se toma la solicitud que está al frente y el Transformer predice su intención.
3. El resultado se guarda en `PilaHistorial` y se indexa en el ABB y el AVL.
4. Desde la consola se puede consultar el último resultado, buscar un ID, recorrer en orden y eliminarlo de los árboles.

## 2. Tecnologías utilizadas

| Elemento | Uso en el proyecto |
|---|---|
| Java 17 | Lenguaje del programa y del motor Transformer. |
| Apache NetBeans | IDE opcional para abrir y ejecutar el proyecto. |
| Apache Maven | Estructura de proyecto y construcción opcional. |
| Transformer Encoder didáctico | Modelo implementado en el paquete `utp.transformerds.ai`. |
| MASSIVE 1.1 es-ES | Dataset de seis intenciones en español. |
| CSV y TXT | Archivos de entrenamiento, validación, prueba y corpus. |
| JAR | Archivo ejecutable generado desde el código fuente. |

El encoder incluido es pequeño y didáctico: una capa, dos cabezas de atención, dimensión 24 y longitud máxima de 24 posiciones (incluye `[CLS]`). No es un servicio externo ni una llamada a ChatGPT.

## 3. Dataset y configuración del entrenamiento

| Partición | Ejemplos | Función |
|---|---:|---|
| Train | 960 | Ajuste del modelo |
| Valid | 191 | Medición por época y selección del checkpoint |
| Test | 280 | Evaluación final reservada |

Configuración de la corrida incluida:

- Épocas solicitadas: 14.
- Época seleccionada: 14.
- Tamaño de lote: 16.
- Tasa de aprendizaje: 0.0015.
- Semilla: 42.
- Optimizador: Adam.

## 4. Complejidad temporal (Big O)

Sea `n` el número de elementos, `h` la altura del árbol, `K` la cantidad de clases y `e` la cantidad de etiquetas recibidas por `ArregloEtiquetas`.

| Estructura | Operación | Complejidad | Explicación sencilla |
|---|---|---:|---|
| Lista enlazada | `insertar` | O(n) | Primero busca si el ID ya existe; después agrega al final. |
| Lista enlazada | `buscar` / `eliminar` | O(n) | Puede recorrer todos los nodos. |
| Lista enlazada | `recorrer` | O(n) | Visita cada muestra una vez. |
| Lista enlazada | `cantidad` / `estaVacio` | O(1) | Consulta el contador. |
| Arreglo de etiquetas | `codificar` | O(K² + eK + e²) | Valida clases repetidas, busca cada etiqueta y evita duplicados. |
| Matriz de confusión | `registrar` | O(K + r + p) | Valida índices; luego actualiza la celda o los cuatro contadores por clase. |
| Matriz de confusión | `copia` | O(K²) | Copia todas las filas y columnas (en modo multietiqueta son cuatro columnas por clase). |
| Cola FIFO | `encolar`, `desencolar`, `frente`, `cantidad` | O(1) | Usa referencias directas al frente y al final. |
| Pila LIFO | `apilar`, `desapilar`, `cima`, `cantidad` | O(1) | Opera directamente sobre la cima. |
| ABB | `insertar`, `buscar`, `eliminar` | O(h) | Depende de la altura; el peor caso es O(n). |
| ABB | `enOrden` / `altura` | O(n) | Recorre el árbol. |
| AVL | `insertar`, `buscar`, `eliminar` | O(log n) | El balanceo mantiene la altura logarítmica. |
| AVL | `enOrden` | O(n) | Visita cada nodo. |
| AVL | `altura` | O(1) | La altura está guardada en la raíz. |

En la fila de matriz, `r` es la cantidad de índices reales y `p` la cantidad de índices predichos. La validación crea arreglos auxiliares del tamaño `K`; por eso se incluye `K` en el costo.

## 5. Diferencia entre ABB y AVL

El ABB ordena los resultados por su ID, pero no se balancea automáticamente. Si se insertan IDs ascendentes, puede formar una cadena y llegar a una altura cercana a `n`. En ese caso, buscar también puede costar O(n).

El AVL realiza rotaciones después de las inserciones y eliminaciones para conservar el balance. Así mantiene operaciones de búsqueda, inserción y eliminación en O(log n).

En las verificaciones del proyecto se insertan IDs consecutivos y se comprueba el comportamiento de ambos índices. El AVL también se prueba después de varias eliminaciones.

## 6. Resultados de la evaluación

Los datos de `resultados/metrics.json` corresponden a la corrida incluida:

| Métrica | Resultado |
|---|---:|
| Exactitud | 91.79 % |
| Aciertos | 257 de 280 |
| Macro-F1 | 0.9167 |
| Pérdida | 0.3173 |

La clase `email_sendemail` obtuvo el mejor F1 de esta evaluación (`0.9895`, 47 aciertos de 48). Entre las confusiones observadas aparecen solicitudes de alarma clasificadas como calendario y algunas solicitudes del clima clasificadas como recetas.

Los resultados pueden cambiar si se modifica el dataset, la semilla, la configuración o el código de entrenamiento.

## 7. Archivos de resultados

| Archivo | Contenido |
|---|---|
| `resultados/modelo.tds` | Pesos y configuración del modelo ajustado. |
| `resultados/metrics.json` | Métricas generales y por clase, configuración y huellas de los datos. |
| `resultados/confusion_matrix.csv` | Conteos de la matriz de confusión. |
| `resultados/predicciones.csv` | Etiqueta real, predicción y puntuaciones por caso. |
| `resultados/historial_validacion.csv` | Pérdida y macro-F1 por época. |
