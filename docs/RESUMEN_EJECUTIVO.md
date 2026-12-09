# Resumen ejecutivo · TransformerDS

**Curso:** Algoritmos y Estructuras de Datos — Universidad Tecnológica del Perú (UTP)  
**Proyecto:** TransformerDS  
**Estudiante:** Ivan Jonathan Chura Barrientos  
**Código universitario:** U24237067  
**Usuario de GitHub:** `ivan-cb0`  
**Repositorio:** [https://github.com/ivan-cb0/TransformerDS](https://github.com/ivan-cb0/TransformerDS)

## 1. Descripción del proyecto a alto nivel

### Problemática identificada

Un asistente virtual recibe solicitudes escritas de diferentes maneras. Para responder correctamente, primero necesita reconocer qué está pidiendo la persona. Por ejemplo, una solicitud puede tratar sobre una alarma, una fecha del calendario, una receta, un correo, música o el clima.

El problema que se trabaja en este proyecto es clasificar esas solicitudes de texto en una de las intenciones disponibles y organizar tanto los datos de entrenamiento como las solicitudes que llegan al programa.

### Objetivo

Desarrollar en Java un clasificador sencillo de intenciones en español y demostrar el uso de las estructuras de datos estudiadas en el curso, conectándolas con el proceso de entrenamiento, evaluación e inferencia del modelo.

### Solución implementada

Se utiliza el dataset MASSIVE 1.1 en español (Track D), un encoder Transformer base incluido en el proyecto y un proceso de ajuste fino (*fine-tuning*) ejecutado localmente en Java. Además, se implementaron siete estructuras propias para almacenar muestras, convertir etiquetas, evaluar predicciones, organizar solicitudes y buscar resultados.

El programa se utiliza desde una consola. No requiere una interfaz gráfica.

## 2. Funcionalidades principales

- Leer y validar las particiones `train.csv`, `valid.csv` y `test.csv`.
- Guardar las muestras en una lista enlazada y evitar IDs repetidos.
- Convertir las intenciones de texto a índices numéricos.
- Ajustar el modelo Transformer con los datos de entrenamiento y seleccionar una época usando la validación.
- Evaluar el modelo con el conjunto de prueba y registrar una matriz de confusión.
- Recibir solicitudes en una cola FIFO y procesarlas en orden de llegada.
- Guardar los resultados en una pila LIFO.
- Buscar, ordenar y eliminar resultados mediante un ABB y un AVL.

## 3. Arquitectura y tecnologías utilizadas

**Lenguaje:** Java 17.  
**Entorno de trabajo:** Apache NetBeans puede utilizarse para abrir el proyecto Maven; también funciona desde la terminal.  
**Modelo:** Transformer Encoder didáctico implementado en Java en el paquete `utp.transformerds.ai`.  
**Dataset:** MASSIVE 1.1, localización es-ES, seis intenciones.  
**Construcción:** `Compilar.java` o Maven.

El sistema se divide en cuatro partes principales:

1. **Datos:** carga y valida los CSV del dataset.
2. **Estructuras propias:** implementaciones en `utp.transformerds.alumno`.
3. **Motor de IA:** tokenización, encoder, ajuste fino, predicción y evaluación.
4. **Aplicación:** `Main` ofrece los comandos `verificar`, `demo`, `entrenar`, `evaluar`, `predecir` y `consola`.

Las implementaciones se conectan al motor mediante las interfaces de `ds/Estructuras.java`. La selección predeterminada del programa es `alumno`, que utiliza las estructuras implementadas para el trabajo.

## 4. Estructuras de datos implementadas

| Clase | Estructura | Uso dentro del proyecto |
|---|---|---|
| `RepositorioEnlazado` | Lista simplemente enlazada | Guarda las muestras del dataset y permite insertar, buscar, eliminar y recorrer. |
| `ArregloEtiquetas` | Arreglo unidimensional | Convierte cada nombre de intención en su índice numérico. |
| `MatrizConfusion` | Matriz bidimensional | Cuenta las clasificaciones reales y predichas. |
| `ColaInferencia` | Cola FIFO | Organiza las solicitudes pendientes por orden de llegada. |
| `PilaHistorial` | Pila LIFO | Guarda los resultados procesados y permite consultar el último. |
| `IndiceAbb` | Árbol binario de búsqueda | Indexa resultados por ID para buscar, eliminar y recorrer en orden. |
| `IndiceAvl` | Árbol AVL | Realiza las mismas operaciones manteniendo balanceado el árbol. |

Las clases están en `src/main/java/utp/transformerds/alumno/`. Se implementaron utilizando nodos y arreglos propios, respetando los contratos definidos en `ds/Estructuras.java`.

## 5. Dataset y entrenamiento del modelo

Se utilizó el subconjunto MASSIVE 1.1 en español (es-ES), con seis intenciones: `alarm_set`, `calendar_set`, `cooking_recipe`, `email_sendemail`, `play_music` y `weather_query`.

| Partición | Cantidad de ejemplos | Uso |
|---|---:|---|
| `train.csv` | 960 | Entrenamiento |
| `valid.csv` | 191 | Selección de la época durante el entrenamiento |
| `test.csv` | 280 | Evaluación final |

El proyecto incluye el encoder base en `modelo/base.tds`. Se ejecutó el ajuste fino en Java durante 14 épocas, con lote 16, tasa de aprendizaje 0.0015 y semilla 42. El modelo ajustado se guardó en `resultados/modelo.tds`.

### Resultados alcanzados

| Métrica | Resultado |
|---|---:|
| Exactitud en test | 91.79 % |
| Macro-F1 en test | 0.9167 |
| Pérdida en test | 0.3173 |
| Casos evaluados | 280 |
| Época seleccionada | 14 |

Estos resultados corresponden a la corrida guardada en `resultados/metrics.json` y al conjunto de prueba incluido. La exactitud indica que el modelo clasificó correctamente 257 de los 280 ejemplos.

## 6. Repositorio de GitHub

**Enlace:** [https://github.com/ivan-cb0/TransformerDS](https://github.com/ivan-cb0/TransformerDS)  
**Visibilidad prevista:** Público, para que el docente pueda acceder al código, la documentación y el historial de commits.

El archivo `README.md` contiene los requisitos, pasos de compilación y ejecución, comandos de consola y descripción de las carpetas principales. El historial se preparó con commits separados por las estructuras implementadas, la integración, las pruebas y la documentación.

## 7. Video de demostración

**Enlace de YouTube:** pendiente de grabación y publicación.

El video mostrará la presentación del proyecto, el dataset y el modelo, las siete estructuras, la verificación de las pruebas y una demostración de la consola. Se publicará como público o no listado, asegurando que el docente pueda abrirlo.

## 8. Tabla de contribución individual

El proyecto fue desarrollado individualmente.

| Integrante | Usuario GitHub | Actividades realizadas | Evidencias o commits | Contribución |
|---|---|---|---:|---:|
| Chura Barrientos, Ivan Jonathan (U24237067) | `ivan-cb0` | Implementación de las siete estructuras, integración con el motor, entrenamiento y evaluación, pruebas, documentación y preparación del repositorio. | 13 commits locales preparados | 100 % |
| **Total** | — | — | **13** | **100 %** |

Los commits se registraron con el autor `Ivan Jonathan Chura Barrientos` y el correo de Git `ivancb060@gmail.com`. Al publicar el proyecto, el historial podrá revisarse en la pestaña **Commits** de GitHub.

## 9. Declaración de uso de inteligencia artificial

Se declara que **sí se utilizaron herramientas de inteligencia artificial como apoyo durante el desarrollo**.

### Herramienta utilizada

- **ChatGPT, de OpenAI:** se utilizó como apoyo para revisar los materiales e indicaciones del proyecto, comprender los contratos de las estructuras, orientar la implementación y corrección de código, y preparar la documentación y el guion de sustentación.

### Dónde se utilizó

El apoyo se relacionó con la revisión y desarrollo de las siete clases de `src/main/java/utp/transformerds/alumno/`:

- `RepositorioEnlazado.java`
- `ColaInferencia.java`
- `PilaHistorial.java`
- `IndiceAbb.java`
- `IndiceAvl.java`
- `ArregloEtiquetas.java`
- `MatrizConfusion.java`

También se utilizó para organizar los documentos del directorio `docs/` y las instrucciones del `README.md`.

### Diferencia entre la herramienta de apoyo y el modelo del proyecto

ChatGPT **no es el modelo que clasifica las solicitudes**. El clasificador utiliza el Transformer Encoder didáctico implementado en Java dentro del proyecto (`utp.transformerds.ai`), junto con el encoder base `modelo/base.tds`. Ese modelo se ajustó con el dataset MASSIVE en español y genera predicciones desde el programa.

### Incorporación y validación

Las sugerencias se revisaron y adaptaron a las firmas de `ds/Estructuras.java` y al código base. Después se compiló el proyecto con `java Compilar.java`, se ejecutó `java -jar transformer-ds.jar verificar` y se obtuvieron siete pruebas aprobadas de siete. También se ejecutó `demo --ds alumno`, se revisaron las métricas del conjunto de prueba y se probó el uso de cola, pila, ABB y AVL desde la consola.

### Responsable

La utilización de ChatGPT y la revisión de los resultados estuvieron a cargo del único integrante: **Ivan Jonathan Chura Barrientos (U24237067, `ivan-cb0`)**. El estudiante es responsable de comprender, explicar y modificar el código durante la sustentación.
