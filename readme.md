<h1 align="center">Tres en Raya · CLI</h1>

<p align="center">
  Juego de Tres en Raya (Tic-Tac-Toe) para dos jugadores, desarrollado en Java y ejecutado en la consola.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Consola-161b22?style=flat-square&logo=gnubash&logoColor=white" alt="Consola" />
  <img src="https://img.shields.io/badge/DAW-Actividad%203-1f6feb?style=flat-square" alt="DAW · Actividad 3" />
</p>

<br/>

Proyecto realizado como **Actividad 3** del módulo de Programación del ciclo de **Desarrollo de Aplicaciones Web (DAW)**. Dos jugadores comparten el mismo equipo y se alternan los turnos hasta que uno gana o la partida termina en empate.

## Objetivo

- Practicar el uso de **matrices** para representar el estado de un juego.
- Trabajar la **entrada por teclado** y su validación.
- Aplicar **bucles y condicionales** para controlar el flujo de una partida.
- Escribir código legible siguiendo principios de **clean code**.

## Tecnologías

- Java (JDK 11 o superior)
- `java.util.Scanner` para la entrada por consola

## Características

- Tablero de **3x3** representado con una matriz `char[][]`.
- Tablero dibujado en consola con coordenadas después de cada jugada.
- Turnos alternos: el **Jugador 1** juega con `X` y el **Jugador 2** con `O`.
- Validación de las jugadas:
  - formato `fila,columna` (por ejemplo, `0,1`),
  - coordenadas dentro del rango `0-2`,
  - casilla no ocupada.
- Detección de **victoria** por fila, columna o cualquiera de las dos diagonales.
- Detección de **empate** cuando se llenan las nueve casillas sin ganador.
- Mensaje final con el resultado de la partida.

## Cómo jugar

En cada turno, el jugador escribe la posición donde quiere colocar su marca con el formato `fila,columna`, numeradas del `0` al `2`:

```text
0 [X][ ][ ]
1 [ ][O][ ]
2 [ ][ ][ ]
   0  1  2
Jugador 1: Indique la posición de su jugada ej: 0,1: 2,2
```

Si la posición no es válida o la casilla ya está ocupada, el programa muestra un error y vuelve a pedir la jugada al mismo jugador.

Gana el primero que consigue **tres marcas en línea**. Si el tablero se llena sin ganador, la partida termina en **empate**.

## Arquitectura

```text
tic-tac-toe-cli/
├── src/
│   └── Main.java        # Lógica del juego
├── .gitignore
└── README.md
```

El flujo de una partida es el siguiente:

1. Se inicializa el tablero con todas las casillas vacías.
2. Se muestra el tablero y se pide la jugada al jugador del turno actual.
3. Se valida la entrada (formato, rango y casilla libre) hasta que sea correcta.
4. Se coloca la marca y se comprueba si hay victoria o empate.
5. Si la partida no ha terminado, se cambia de turno y se repite desde el paso 2.

## Desarrollo local

### Requisitos

- JDK 11 o superior

### Ejecución

1. Clona el repositorio:

   ```bash
   git clone https://github.com/ismaelmartinn/tic-tac-toe-cli.git
   cd tic-tac-toe-cli/src
   ```

2. Compila y ejecuta el juego:

   ```bash
   javac Main.java
   java Main
   ```

También puedes abrir el proyecto en **IntelliJ IDEA** y ejecutar la clase `Main`.

## Estado del proyecto

**Terminado.** Entregado como actividad del ciclo DAW.

## Contacto

Puedes conocer más sobre mí y ver el resto de mis proyectos en mi portfolio:

[ismartin.com](https://ismartin.com/) · [LinkedIn](https://www.linkedin.com/in/ismaelmartinn) · [GitHub](https://github.com/ismaelmartinn)
