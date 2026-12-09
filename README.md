# TransformerDS · Proyecto final en Java

**Curso:** Algoritmos y Estructuras de Datos — UTP  
**Estudiante:** Ivan Jonathan Chura Barrientos · **Código:** U24237067  
**GitHub:** [ivan-cb0/TransformerDS](https://github.com/ivan-cb0/TransformerDS)  
**Dataset:** MASSIVE 1.1 en español (Track D, seis intenciones)

TransformerDS es un programa de consola que clasifica solicitudes cortas escritas en español. El proyecto combina un modelo Transformer Encoder incluido en el material base con siete estructuras de datos implementadas en Java.

## ¿Qué hace el proyecto?

El usuario puede escribir solicitudes como «pon una alarma para mañana» o «qué temperatura hará mañana». El modelo analiza el texto y devuelve la intención que considera más probable.

Para cumplir el trabajo del curso, el programa utiliza estas estructuras propias:

1. **RepositorioEnlazado:** lista enlazada simple para guardar y recorrer las muestras del dataset.
2. **ArregloEtiquetas:** convierte las etiquetas de texto en posiciones numéricas.
3. **MatrizConfusion:** registra las predicciones para evaluar el modelo.
4. **ColaInferencia:** organiza las solicitudes pendientes con FIFO.
5. **PilaHistorial:** conserva los resultados con LIFO.
6. **IndiceAbb:** permite buscar y eliminar resultados por ID usando un árbol binario de búsqueda.
7. **IndiceAvl:** realiza esas operaciones con un árbol que se mantiene balanceado.

Las implementaciones están en `src/main/java/utp/transformerds/alumno/` y cumplen las interfaces de `ds/Estructuras.java`.

## Requisitos

- JDK 17 o superior.
- Windows, Linux o macOS.
- Apache NetBeans es opcional. El proyecto también se puede ejecutar desde CMD, PowerShell o cualquier terminal.
- Maven es opcional para abrir y construir el proyecto como proyecto Maven.

## Primera ejecución

Descomprime el proyecto y abre una terminal en la carpeta que contiene `Compilar.java` y `pom.xml`.

```bash
java -version
java Compilar.java
java -jar transformer-ds.jar verificar
java -jar transformer-ds.jar demo --ds alumno
```

El comando `verificar` comprueba las siete estructuras. La salida esperada termina con `Estructuras aprobadas: 7/7`.

El comando `demo --ds alumno` utiliza nuestras implementaciones, ejecuta el ajuste fino, evalúa el conjunto de prueba y muestra una pequeña demostración de la cola, pila, ABB y AVL.

## Abrir en Apache NetBeans

1. Abre Apache NetBeans.
2. Selecciona **File → Open Project**.
3. Busca y selecciona la carpeta del proyecto, donde está el archivo `pom.xml`.
4. Abre el proyecto y ejecuta **Clean and Build**.
5. Para ejecutar los comandos del programa, abre la terminal integrada de NetBeans en la carpeta raíz y escribe uno de los comandos de la sección anterior.

También puedes abrirlo con Maven desde una terminal:

```bash
mvn package
java -jar target/transformer-ds.jar verificar
```

## Usar la consola interactiva

Después de generar el modelo entrenado, ejecuta:

```bash
java -jar transformer-ds.jar consola --ds alumno
```

Dentro de la consola puedes escribir:

```text
agregar pon una alarma para las siete
agregar pon una cancion de rock
agregar dime como esta el clima hoy
frente
procesar
procesar
ultimo
buscar 1
orden
eliminar 1
estado
salir
```

`agregar` pone una solicitud en la cola. `procesar` toma la primera solicitud y la clasifica. `ultimo` consulta la cima de la pila. `buscar`, `orden` y `eliminar` permiten revisar los resultados en los árboles.

## Entrenamiento y evaluación por separado

El proyecto incluye el encoder base en `modelo/base.tds` y el dataset preparado en `data/massive-es/`. Para repetir el ajuste fino y luego evaluar:

```bash
java -jar transformer-ds.jar entrenar --ds alumno
java -jar transformer-ds.jar evaluar --ds alumno
```

La configuración usada para los resultados incluidos es: 14 épocas, lote 16, tasa de aprendizaje 0.0015 y semilla 42. El programa guarda el modelo ajustado y las métricas en `resultados/`.

## Resultados registrados

En la corrida incluida, el modelo obtuvo los siguientes resultados en los 280 ejemplos reservados para prueba:

| Métrica | Resultado |
|---|---:|
| Exactitud | 91.79 % |
| Macro-F1 | 0.9167 |
| Pérdida | 0.3173 |
| Ejemplos de prueba | 280 |

Son resultados de la configuración y particiones incluidas en este proyecto. No significan que el modelo tenga la misma exactitud para cualquier texto o dataset.

## ¿Qué IA se utilizó?

El clasificador no utiliza ChatGPT para predecir. El proyecto trae un Transformer Encoder didáctico implementado en Java dentro de `utp.transformerds.ai`, un encoder base en `modelo/base.tds` y un proceso de ajuste fino con el dataset MASSIVE en español. ChatGPT se utilizó como herramienta de apoyo durante el desarrollo y la documentación; este uso se declara en `docs/RESUMEN_EJECUTIVO.md`.

## Estructura principal de carpetas

```text
TransformerDS/
├── data/massive-es/       Dataset y corpus de preentrenamiento
├── docs/                  Resumen, arquitectura, TAD y guía del video
├── modelo/                Encoder base
├── resultados/            Modelo ajustado y métricas de la corrida
├── src/main/java/
│   └── utp/transformerds/
│       ├── ai/             Motor Transformer y entrenamiento
│       ├── alumno/         Siete estructuras implementadas
│       ├── app/            Main, consola y verificaciones
│       ├── data/           Lectura y validación del dataset
│       └── ds/             Interfaces y clases del proyecto
├── Compilar.java
├── pom.xml
└── transformer-ds.jar
```

## Documentación

- [Resumen ejecutivo, contribución y declaración de IA](docs/RESUMEN_EJECUTIVO.md)
- [Arquitectura, resultados y complejidad Big O](docs/COMPLEJIDAD_Y_ARQUITECTURA.md)
- [Especificación TAD informal y formal](docs/TAD_INFORMAL_Y_FORMAL.md)
- [Contratos y casos de prueba](docs/CONTRATOS.md)
- [Guion para el video de YouTube](docs/GUION_VIDEO_YOUTUBE.md)
- [Indicaciones de entrega](docs/ENTREGA.md)
- [Cambios implementados](docs/CAMBIOS_IMPLEMENTADOS.md)

## Video de demostración

**Enlace de YouTube:** pendiente de grabación y publicación. Cuando el video esté listo, se agregará aquí y en el resumen ejecutivo. El video puede ser público o no listado, pero debe permitir el acceso al docente.
