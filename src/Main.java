import java.util.Scanner;

public class Main {
    // Método para mostrar el tablero
    public static void mostrarTablero(char tablero[][]) {
        System.out.println("   1  2  3");
        for (int i = 0; i < tablero.length; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print("[");
                System.out.print(tablero[i][j]);
                System.out.print("]");
            }
            System.out.println();
        }

    }

    // Método para comprobar victorias
    public static boolean comprobarVictoria(char tablero[][], char marcaTurno) {
        for (int i = 0; i < tablero.length; i++) {
            if (tablero[i][0] == marcaTurno && tablero[i][1] == marcaTurno && tablero[i][2] == marcaTurno) {
                return true;
            }

        }

        for (int i = 0; i < tablero.length; i++) {
            if (tablero[0][i] == marcaTurno && tablero[1][i] == marcaTurno && tablero[2][i] == marcaTurno) {
                return true;
            }

        }

        if (tablero[0][0] == marcaTurno && tablero[1][1] == marcaTurno && tablero[2][2] == marcaTurno) {
            return true;
        } else if (tablero[0][2] == marcaTurno && tablero[1][1] == marcaTurno && tablero[2][0] == marcaTurno) {
            return true;
        }
        return false;
    }

    // Método para inicializar el tablero
    public static char[][] inicializarTablero() {
        char tablero[][] = new char[3][3];
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = ' ';
            }
        }
        return tablero;
    }

    // Método de menú de pedir posición
    public static String pedirPosicion(char[][] tablero, boolean turnoJugador1,
            Scanner sc) {
        boolean posicionValida = false;
        String posicion = "";
        while (!posicionValida) {
            mostrarTablero(tablero);
            if (turnoJugador1) {
                System.out.print("Jugador 1, Introduzca la coordenada de su jugada (1-3,1-3): ");
            } else {
                System.out.print("Jugador 2, Introduzca la coordenada de su jugada (1-3,1-3): ");
            }

            posicion = sc.next();
            if (posicion.length() != 3) {
                System.out.println("Error: debes indicar una coordenada en el formato indicado (1,2)");
                continue;
            }
            if (posicion.charAt(1) != ',') {
                System.out.println("Error: debes indicar una coordenada en el formato indicado (1,2)");
                continue;
            }
            int fila = posicion.charAt(0) - '0'; // Truco para pasar el char a entero
            int columna = posicion.charAt(2) - '0';
            if (fila < 1 || fila > 3 || columna < 1 || columna > 3) {
                System.out.println("Error: debes indicar una coordenada en el rango de 1 a 3 (1,2)");
                continue;
            }

            if (tablero[fila - 1][columna - 1] != ' ') {
                System.out.println("Error: esa casilla está ocupada, prueba otra.");
                continue;
            }

            posicionValida = true;
        }
        return posicion;
    }

    // Método para preguntar si quiere jugar de nuevo
    public static boolean preguntarRepetir(Scanner sc) {
        while (true) {
            System.out.print("Partida terminada, ¿desea volver a jugar? (s/n): ");
            String respuesta = sc.next();
            if (respuesta.length() != 1) {
                System.out.println("Introduce uno de los valores válidos (s/n): ");
                continue;
            }
            char opcion = respuesta.charAt(0);

            if (opcion == 's' || opcion == 'S') {
                return true;
            } else {
                System.out.println("¡Hasta pronto!");
                return false;
            }
        }
    }

    // Método principal del tres en raya
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean repetir = true;
        char marcaJugador1 = 'X';
        char marcaJugador2 = 'O';
        while (repetir) {
            boolean juegoTerminado = false;
            boolean turnoJugador1 = true;
            int numeroJugadas = 0;
            char marcaTurno;
            char tablero[][] = inicializarTablero();

            while (!juegoTerminado) {
                String posicion = pedirPosicion(tablero, turnoJugador1, sc);
                int fila = (posicion.charAt(0) - '0') - 1; // Truco para pasar el char a entero
                int columna = (posicion.charAt(2) - '0') - 1;
                // Asignar la marca según el turno y colocarla en el tablero
                if (turnoJugador1) {
                    marcaTurno = marcaJugador1;
                } else {
                    marcaTurno = marcaJugador2;
                }
                tablero[fila][columna] = marcaTurno;

                boolean victoria = comprobarVictoria(tablero, marcaTurno);

                if (victoria) {
                    mostrarTablero(tablero);
                    if (turnoJugador1) {
                        System.out.println("Ha ganado el jugador 1");
                    } else {
                        System.out.println("Ha ganado el jugador 2");
                    }
                    juegoTerminado = true;
                }

                // En el caso de que estén en la última jugada y no ha ganado nadie termina la
                // partida en empate
                if (numeroJugadas == 8 && !victoria) {
                    mostrarTablero(tablero);
                    System.out.println("La partida ha acabado con empate.");
                    juegoTerminado = true;
                }
                numeroJugadas++;
                // Cambio de turno al acabar cada jugada
                turnoJugador1 = !turnoJugador1;
            }

            repetir = preguntarRepetir(sc);
            if (repetir) {
                if (marcaJugador1 == 'X') {
                    marcaJugador1 = 'O';
                    marcaJugador2 = 'X';
                } else {
                    marcaJugador1 = 'X';
                    marcaJugador2 = 'O';
                }
            }

        }

    }
}