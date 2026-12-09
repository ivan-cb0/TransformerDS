# Contratos y casos de prueba

Las siete implementaciones se encuentran en `src/main/java/utp/transformerds/alumno/`. Todas respetan las firmas de `src/main/java/utp/transformerds/ds/Estructuras.java`.

| Clase | Interfaz | Comportamiento que debe cumplir |
|---|---|---|
| `RepositorioEnlazado` | `Estructuras.Repositorio` | Inserta al final, evita IDs repetidos, busca, elimina y devuelve las muestras en orden de inserción. |
| `ColaInferencia` | `Estructuras.Cola` | Cola FIFO con nodos; inserta por el final y retira por el frente. |
| `PilaHistorial` | `Estructuras.Pila` | Pila LIFO con nodos; agrega y retira por la cima. |
| `IndiceAbb` | `Estructuras.Indice` | Árbol de búsqueda por ID; permite insertar, buscar, eliminar y recorrer en orden. |
| `IndiceAvl` | `Estructuras.Indice` | ABB balanceado; actualiza alturas y realiza rotaciones simples o dobles. |
| `ArregloEtiquetas` | `Estructuras.Etiquetas` | Convierte etiquetas de texto a índices enteros usando arreglos. |
| `MatrizConfusion` | `Estructuras.Matriz` | Registra los conteos de clasificación y devuelve una copia profunda. |

## Reglas importantes

- Las estructuras propias usan nodos y arreglos; no reemplazan las implementaciones solicitadas por colecciones como `ArrayList`, `LinkedList`, `Stack`, `Queue` o `TreeMap`.
- Las inserciones de muestras y resultados rechazan IDs duplicados.
- Las operaciones que reciben referencias o IDs inválidos producen un error controlado o devuelven el valor indicado por el contrato.
- En una cola o pila vacía, las consultas y retiros devuelven `null`.
- Los árboles devuelven resultados ordenados de menor a mayor mediante `enOrden()`.
- La consola busca y elimina resultados en ambos árboles. La pila conserva su propio historial.

## Verificación automática

Desde la carpeta raíz del proyecto:

```bash
java Compilar.java
java -jar transformer-ds.jar verificar
```

Para probar una estructura específica:

```bash
java -jar transformer-ds.jar verificar --solo repo
java -jar transformer-ds.jar verificar --solo cola
java -jar transformer-ds.jar verificar --solo pila
java -jar transformer-ds.jar verificar --solo abb
java -jar transformer-ds.jar verificar --solo avl
java -jar transformer-ds.jar verificar --solo arreglo
java -jar transformer-ds.jar verificar --solo matriz
```

La verificación completa de esta versión termina con `Estructuras aprobadas: 7/7`.

Para revisar la especificación de precondiciones, postcondiciones e invariantes, consulta [TAD_INFORMAL_Y_FORMAL.md](TAD_INFORMAL_Y_FORMAL.md).
