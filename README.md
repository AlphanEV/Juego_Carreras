# Juego de carreras (Java y JavaFX)

Videojuego de carreras en vista cenital: el jugador conduce un auto por una pista larga, esquiva a los autos enemigos, recoge puntos y trata de llegar a la meta antes de quedarse sin vidas.

## Qué hace

- **Controla el auto** con las flechas del teclado.
- **Esquiva tráfico.** Los autos enemigos aparecen al azar, y cada choque cuesta una vida (se empieza con cinco).
- **Suma puntos** con el tiempo recorrido y al recoger los autos de bonificación.
- **Se acelera** al avanzar, y el fondo se desplaza más rápido para dar sensación de velocidad.
- **Detecta colisiones** con otros autos y con los bordes de la pista, con imagen de choque y de explosión.
- **Termina** con una pantalla de victoria al llegar a la meta o de derrota al perder todas las vidas.
- **Reproduce música** en ciclo con la biblioteca JLayer.

## Tecnologías y conceptos

Java, JavaFX, interfaz definida en FXML (diseñada con Scene Builder), JLayer para el audio y programación orientada a objetos. El juego se organiza en clases para el auto, los enemigos, el fondo y el ciclo de juego con detección de colisiones.

## Estructura

```
src/fes/aragon/Main.java            Arranque de la aplicación
src/fes/aragon/controller/          Ciclo del juego, colisiones y puntaje
src/fes/aragon/modelo/              Carro, Enemigo(s), Fondo y música
src/fes/aragon/fxml/Inicio.fxml     Vista principal
src/fes/aragon/resource/            Imágenes y audio
jar/jl1.0.1.jar                     JLayer (reproducción de MP3)
```

## Cómo ejecutarlo

Requiere un JDK con JavaFX (por ejemplo JDK 17 y OpenJFX). Es un proyecto de Eclipse con e(fx)clipse: impórtalo con *File > Import > Existing Projects*, agrega JavaFX al *module path* y ejecuta `fes.aragon.Main`.

## Nota sobre los recursos

En esta versión de muestra las imágenes y el audio son marcadores sencillos generados para poder publicarla sin material de terceros. Si quieres cambiar el aspecto, reemplaza los archivos de `resource/` conservando los nombres.
