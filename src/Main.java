import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Creamos una variable para saber si la partida a terminado
        boolean juegoTerminado = false;
        boolean ganado = false;
        String posicion = "";
        // guardar posiciones de jugadas
        String tiradas[] = new String[9];
        // variable para contar la ronda en la que va
        int ronda = 0;
        // variable para guardar o y x.
        char marcaActual;
        // VAriable para comprobar el turno
        boolean turnoJugador1 = true;
        // Inicialiszación de fila y columna
        int fila = 0;
        int columna = 0;
        // Creamos el tablero
        char tablero[][] = new char[3][3];

        // Bucle para simular el tablero vació
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = ' ';
            }
        }

        // Bucle del juego hasta que termine el juego
        while (!juegoTerminado) {
            for (int i = 0; i < tablero.length; i++) {
                System.out.print(i + " ");
                for (int j = 0; j < tablero[i].length; j++) {
                    System.out.print("[");
                    System.out.print(tablero[i][j]);
                    System.out.print("]");
                }
                System.out.println();
            }
            System.out.println("   0  1  2");

            // Bucle de validación de posición de tirada
            while (true) {
                if (turnoJugador1) {
                    System.out.print("Jugador 1: Indique la posición de su jugada ej: 0,1: ");
                } else {
                    System.out.print("Jugador 2: Indique la posición de su jugada ej: 0,1: ");
                }

                posicion = sc.next();

                // Condicional para comprobar que se introduzca la coordenada de la forma
                // indicada 0,1
                if (posicion.length() != 3) {
                    System.out.println("Debes introducir las coordenadas exactas ");
                    continue;
                }
                // comprobar que el indice 1 es el de la coma
                if (posicion.charAt(1) != ',') {
                    System.out.println("Formato inesperado:  separa la fila y la columna con una coma ej: (0,1)");
                    continue;
                }

                fila = (int) posicion.charAt(0) - '0'; // restamos con caracter 0 para convertir el caracter en su
                // valor
                // numérico ('0'-'2') (0-2)
                columna = (int) posicion.charAt(2) - '0';
                if (fila < 0 || fila > 2 || columna < 0 || columna > 2) {
                    System.out.println("El valor de la posición debe estar dentro del rango 0 -2");
                    continue;
                }
                boolean casillaOcupada = false;
                for (int i = 0; i < tiradas.length; i++) {
                    if (posicion.equals(tiradas[i])) {
                        casillaOcupada = true;
                    }
                }

                if (casillaOcupada) {
                    System.out.println("Error: Debes seleccionar una casilla vacía.");
                    continue;
                } else {
                    tiradas[ronda] = posicion;
                }
                break;
            }

            // leer posición y añadirla al tablero

            if (turnoJugador1) {
                marcaActual = 'x';
                tablero[fila][columna] = marcaActual;
                turnoJugador1 = false;
            } else {
                marcaActual = 'o';
                tablero[fila][columna] = marcaActual;
                turnoJugador1 = true;
            }

            // Comprobar filas para victoria
            for (int i = 0; i < tablero.length; i++) {
                if (tablero[i][0] == marcaActual && tablero[i][1] == marcaActual && tablero[i][2] == marcaActual) {
                    if (marcaActual == 'x') {
                        System.out.print("EL jugador 1 ha ganado");
                        juegoTerminado = true;
                        ganado = true;
                    } else {
                        System.out.print("El jugador 2 ha ganado");
                        juegoTerminado = true;
                        ganado = true;
                    }
                }

            }
            // Comprobar columnas para victoria
            for (int i = 0; i < tablero.length; i++) {
                if (tablero[0][i] == marcaActual && tablero[1][i] == marcaActual && tablero[2][i] == marcaActual) {
                    if (marcaActual == 'x') {
                        System.out.print("EL jugador 1 ha ganado");
                        juegoTerminado = true;
                        ganado = true;
                    } else {
                        System.out.print("El jugador 2 ha ganado");
                        juegoTerminado = true;
                        ganado = true;
                    }
                }

            }
            // comprobar diagonales
            if (tablero[0][0] == marcaActual && tablero[1][1] == marcaActual && tablero[2][2] == marcaActual) {
                if (marcaActual == 'x') {
                    System.out.print("EL jugador 1 ha ganado");
                    juegoTerminado = true;
                    ganado = true;
                } else {
                    System.out.print("El jugador 2 ha ganado");
                    juegoTerminado = true;
                    ganado = true;
                }
            } else if (tablero[0][2] == marcaActual && tablero[1][1] == marcaActual && tablero[2][0] == marcaActual) {
                if (marcaActual == 'x') {
                    System.out.print("EL jugador 1 ha ganado");
                    juegoTerminado = true;
                    ganado = true;
                } else {
                    System.out.print("El jugador 2 ha ganado");
                    juegoTerminado = true;
                    ganado = true;
                }
            }
            // Si no se cumple ningún condicional es empate
            if (ronda == 8 && !ganado) {
                System.out.print("El resultado es un empate");
                juegoTerminado = true;
            }
            ronda++;
        }
        for (int i = 0; i < tablero.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print("[");
                System.out.print(tablero[i][j]);
                System.out.print("]");
            }
            System.out.println();
        }
    }
}