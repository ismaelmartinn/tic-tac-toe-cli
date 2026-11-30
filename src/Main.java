import java.util.Scanner;

public class Main {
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Inicialización de variables

        int fila = 1;
        int columna = 1;
        String posicion = "";
        boolean repetir = true;
        char marcaJugador1 = 'X';
        char marcaJugador2 = 'O';
        // Crear matriz del tablero
        char tablero[][] = new char[3][3];
        // Añadir valores vacíos para simular un tablero vacio
        while (repetir) {
            boolean juegoTerminado = false;
            boolean turnoJugador1 = true;
            boolean posicionValida = false;
            String jugadas[] = new String[9];
            int ronda = 0;
            char marcaTurno;
            for (int i = 0; i < tablero.length; i++) {
                for (int j = 0; j < tablero[i].length; j++) {
                    tablero[i][j] = ' ';
                }
            }

            while (!juegoTerminado) {
                // Bucle para control de errores
                while (!posicionValida) {
                    boolean posicionJugada = false;
                    // Llamar al método mostrarTablero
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
                    fila = posicion.charAt(0) - '0'; // Truco para pasar el char a entero
                    columna = posicion.charAt(2) - '0';
                    if (fila < 1 || fila > 3 || columna < 1 || columna > 3) {
                        System.out.println("Error: debes indicar una coordenada en el rango de 1 a 3 (1,2)");
                        continue;
                    }

                    for (int i = 0; i < jugadas.length; i++) {
                        if (posicion.equals(jugadas[i])) {
                            posicionJugada = true;
                        }
                    }

                    if (posicionJugada) {
                        System.out.println("Error: esa casilla está ocupada prueba otra.");
                        continue;
                    }

                    jugadas[ronda] = posicion;
                    break;
                }

                // comprobar el turno del jugador darle el caracter que usara y añadir la jugada
                // al tablero
                fila -= 1;
                columna -= 1;
                if (turnoJugador1) {
                    marcaTurno = marcaJugador1;

                } else {
                    marcaTurno = marcaJugador2;
                }
                tablero[fila][columna] = marcaTurno;
                // Llamar al método de victoria para comprobar si alguno de los jugadores ha
                // ganado
                boolean victoria = comprobarVictoria(tablero, marcaTurno);

                // Si la variable victoria es true muestra el tablero y termina el juego
                if (victoria) {
                    mostrarTablero(tablero);
                    if (turnoJugador1) {
                        System.out.println("Ha ganado el jugador 1");
                    } else {
                        System.out.println("Ha ganado el jugador 2");
                    }
                    juegoTerminado = true;
                }

                // En el caso de que estén en la última ronda y no ha ganado nadie termina la
                // partida en empate
                if (ronda == 8 && !victoria) {
                    mostrarTablero(tablero);
                    System.out.println("La partida ha acabado con empate.");
                    juegoTerminado = true;
                }
                ronda++;
                // Cambio de turno al acabar cada ronda
                turnoJugador1 = !turnoJugador1;
            }

            while (true) {
                System.out.print("Partida terminada, desea repetir? (s/n): ");
                String respuesta = sc.next();
                if (respuesta.length() != 1) {
                    System.out.println("Introduce uno de lso valores validos (s/n): ");
                    continue;
                }
                char opcion = respuesta.charAt(0);

                if (opcion == 's' || opcion == 'S') {
                    repetir = true;
                    if (marcaJugador1 == 'X') {
                        marcaJugador1 = 'O';
                        marcaJugador2 = 'X';
                    } else {
                        marcaJugador1 = 'X';
                        marcaJugador2 = 'O';
                    }
                } else {
                    System.out.println("Hasta pronto!");
                    repetir = false;
                }
                break;
            }
        }

    }
}