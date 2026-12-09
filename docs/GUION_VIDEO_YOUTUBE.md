# Guion para el video de demostración · TransformerDS

**Estudiante:** Ivan Jonathan Chura Barrientos · **Código:** U24237067  
**Duración sugerida:** 5 a 7 minutos  
**Publicación:** YouTube público o no listado, con acceso para el docente.

El guion está escrito para explicar el proyecto de forma sencilla. No es necesario memorizarlo palabra por palabra; puedes decirlo de manera natural mientras muestras el programa.

## Antes de grabar

1. Abre Apache NetBeans con el proyecto TransformerDS.
2. Ten abierta una terminal en la carpeta raíz del proyecto.
3. Ten ubicadas las carpetas `data/massive-es`, `modelo`, `resultados` y `src/main/java/utp/transformerds/alumno`.
4. Comprueba previamente que los comandos funcionan.
5. Cierra archivos o ventanas que no vayas a mostrar.

## Parte 1. Presentación del proyecto (30–40 segundos)

**En pantalla:** NetBeans mostrando el nombre del proyecto y el README.

> Hola profesor. Mi nombre es Ivan Jonathan Chura Barrientos, mi código es U24237067 y este proyecto lo desarrollé de manera individual para el curso de Algoritmos y Estructuras de Datos.
>
> El proyecto se llama TransformerDS. Básicamente, es un programa que recibe solicitudes escritas en español y trata de reconocer qué está pidiendo el usuario, por ejemplo, colocar una alarma, consultar el clima o reproducir música.
>
> Además de trabajar con el modelo, el objetivo del curso fue implementar las estructuras de datos y conectarlas al programa.

## Parte 2. Dataset y modelo de inteligencia artificial (50–60 segundos)

**En pantalla:** carpetas `data/massive-es` y `modelo`.

> Para el proyecto utilizamos el dataset MASSIVE 1.1 en español. Trabajamos con seis intenciones: alarmas, calendario, recetas, correos, música y clima.
>
> Los datos están separados en tres archivos. Tenemos 960 ejemplos para entrenar, 191 para validar y 280 para hacer la prueba final.
>
> Sobre la inteligencia artificial, el proyecto ya incluye un modelo Transformer Encoder implementado en Java y un encoder base. Lo que hicimos fue ajustar ese modelo con los datos en español durante 14 épocas. No usamos ChatGPT para clasificar las frases; ChatGPT fue una herramienta de apoyo durante el desarrollo y eso también está declarado en el documento.

## Parte 3. Las siete estructuras implementadas (1 minuto 40 segundos)

**En pantalla:** carpeta `src/main/java/utp/transformerds/alumno` y abre brevemente las clases.

> En esta carpeta están las siete estructuras que implementé.
>
> Primero está `RepositorioEnlazado`, que es una lista enlazada simple y sirve para guardar las muestras del dataset.
>
> Después tenemos `ArregloEtiquetas`, que convierte los nombres de las categorías en números, y `MatrizConfusion`, que ayuda a registrar si las predicciones fueron correctas o no.
>
> También está `ColaInferencia`, que trabaja con FIFO; eso significa que la primera solicitud que entra es la primera que se procesa.
>
> `PilaHistorial` trabaja con LIFO, así que el último resultado guardado es el primero que podemos consultar.
>
> Por último están `IndiceAbb` e `IndiceAvl`. Los dos permiten guardar y buscar resultados por su ID. La diferencia es que el AVL se va balanceando para que el árbol no crezca solo hacia un lado.
>
> Estas clases utilizan nodos y arreglos propios y respetan las interfaces que vienen en el proyecto.

## Parte 4. Compilación y pruebas (45–60 segundos)

**En pantalla:** terminal ubicada en la carpeta raíz.

Ejecuta:

```bash
java Compilar.java
java -jar transformer-ds.jar verificar
```

> Primero compilo el proyecto. Después ejecuto el verificador para revisar las siete estructuras. Como se observa, todas las pruebas salen aprobadas: son siete de siete.

## Parte 5. Demostración del programa (1 minuto 30 segundos)

**En pantalla:** terminal.

Ejecuta:

```bash
java -jar transformer-ds.jar demo --ds alumno
```

> Ahora ejecuto la demostración usando las estructuras que implementé. El programa realiza el ajuste fino, evalúa los datos de prueba y luego muestra algunas solicitudes.
>
> En esta corrida se obtuvo una exactitud de 91.79 por ciento y un macro-F1 de 0.9167 sobre 280 ejemplos. Después se puede ver cómo se agregan solicitudes a la cola, cómo se procesan, cómo se guarda el último resultado en la pila y cómo se busca y elimina un resultado en los dos árboles.

Después, si deseas mostrar la consola interactiva, ejecuta:

```bash
java -jar transformer-ds.jar consola --ds alumno
```

Escribe estos comandos, uno por uno:

```text
agregar pon una alarma para las siete
agregar pon una cancion de rock
agregar dime como esta el clima hoy
frente
procesar
procesar
ultimo
buscar 1
estado
eliminar 1
orden
estado
salir
```

Puedes explicar brevemente:

> Aquí agregué tres solicitudes, pero procesé solo dos. Por eso todavía queda una pendiente en la cola. La pila muestra el último resultado procesado y los árboles permiten buscar y eliminar los resultados por su ID.

## Parte 6. Resultados y declaración de IA (40–50 segundos)

**En pantalla:** carpeta `resultados` y archivo `docs/RESUMEN_EJECUTIVO.md`.

> El modelo entrenado se guarda en la carpeta resultados, junto con las métricas, las predicciones y la matriz de confusión.
>
> También quiero mencionar que utilicé ChatGPT como apoyo para revisar las indicaciones, entender algunos métodos, corregir y organizar el código y preparar la documentación. Después revisé las implementaciones y ejecuté las pruebas para comprobar su funcionamiento.
>
> El modelo que hace las predicciones es el Transformer que viene implementado en Java dentro del proyecto, no ChatGPT.

## Parte 7. Cierre (15–20 segundos)

**En pantalla:** repositorio de GitHub.

> Finalmente, todo el código y la documentación están en mi repositorio de GitHub, que también contiene el historial de commits. Con esto termino la presentación del proyecto TransformerDS. Muchas gracias, profesor.

## Recomendaciones para grabar

- Habla con calma y explica con tus propias palabras.
- No leas todo el código; muestra solo las partes importantes.
- Cuando menciones las estructuras, señala sus archivos.
- Asegúrate de que se vea el resultado `7/7` del verificador.
- No digas que ChatGPT entrenó el modelo. Explica que se utilizó el Transformer de Java incluido en el proyecto.
- Al publicar el video, copia el enlace de YouTube y agrégalo al `README.md` y a `RESUMEN_EJECUTIVO.md`.

## Enlace del video

**Pendiente:** pegar aquí el enlace real de YouTube después de grabar y publicar el video.
