/*
  Lucas Conde - 340100
  Paulina Vazquez - 325917
  M2A
 */
package Modelo;

public class Juego {

    private TableroGrande tableroGrande;// Instancia del tablero grande que contiene mini-tableros
    private int tableroChicoDestino;// Índice del mini-tablero donde se realizará la jugada
    public boolean partidaTerminada = false;// Indicador de si la partida ha terminado

    // Definición de constantes para colores en la consola
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_BLUE = "\u001B[34m";

    // Constructor que inicializa el tablero grande y establece el mini-tablero destino
    public Juego() {
        tableroGrande = new TableroGrande();// Crea una nueva instancia de TableroGrande
        tableroChicoDestino = -1;// Inicializa el mini-tablero destino a un valor inválido
    }

    // Método para jugadaExitosa un turno en el juego
    public boolean jugadaExitosa(Jugador j, String color, String miniTablero, String jugada) {
        boolean jugadaExitosa = true;
        // Verifica que el miniTablero y la jugada tengan al menos 2 caracteres

        String aliasJugadorActual = j.getAlias();// Obtiene el alias del jugador actual

        tableroChicoDestino = obtenerIndiceTableroChico(miniTablero);// Obtiene el índice del mini-tablero     

        // Validar si la jugada es valida y ejecutarla
        if (esJugadaValida(jugada)) {
            this.realizarJugada(jugada, j);// Realiza la jugada
            //Muestra el tablero

            // Verifica si se ha ganado el tablero
            if (verificarGanador(j, j.getSimbolo().charAt(0), jugada, miniTablero)) {
                // Muestra un mensaje de victoria y actualiza el contador de victorias
                System.out.println("!" + color + aliasJugadorActual + ANSI_RESET + " ha ganado!");
                j.setContVictorias(j.getContVictorias() + 1);
                partidaTerminada = true;
            } else if (tableroGrande.verificarEmpateTableroGrande()) {
                // Verifica si el juego ha terminado en empate
                System.out.println("¡El juego ha terminado en empate!");
                partidaTerminada = true;
            }
            mostrarTablero(obtenerIndiceTableroChico(jugada));

        } else {
            System.out.println("Este casillero ya esta elegido, debes jugar en otra posicion");
            jugadaExitosa = false;
        }
        return jugadaExitosa;
    }

    // Método para obtener el índice del mini-tablero basado en la jugada
    public int obtenerIndiceTableroChico(String jugada) {
        char fila = jugada.charAt(0);// Primer carácter de la jugada representa la fila
        char columna = jugada.charAt(1);// Segundo carácter de la jugada representa la columna
        return (fila - 'A') * 3 + (columna - '1');// Calcula el índice del mini-tablero
    }

    // Método para realizar una jugada en el tablero
    private void realizarJugada(String jugada, Jugador j) {
        // Obtener la posición de la jugada
        int filaMiniTablero = jugada.charAt(0) - 'A';// Fila en el mini-tablero
        int columnaMiniTablero = jugada.charAt(1) - '1';// Columna en el mini-tablero

        // Calcular la posición en el tablero grande
        int filaTableroGrande = tableroChicoDestino / 3;// Fila del tablero grande
        int columnaTableroGrande = tableroChicoDestino % 3;// Columna del tablero grande

        // Actualizar el tablero grande con la jugada del jugador
        tableroGrande.getTableroGrande()[filaTableroGrande][columnaTableroGrande].getTableroChico()[filaMiniTablero][columnaMiniTablero] = j.getSimbolo().charAt(0);
    }

    // Método para verificar si una jugada es válida
    private boolean esJugadaValida(String jugada) {
        boolean res = false;// Inicializa el resultado como falso
        // Obtener la posición de la jugada
        int fila = jugada.charAt(0) - 'A';// Fila de la jugada
        int columna = jugada.charAt(1) - '1';// Columna de la jugada

        // Calcular el mini-tablero actual
        int filaMiniTablero = tableroChicoDestino / 3;
        int columnaMiniTablero = tableroChicoDestino % 3;

        // Verificar que los índices estén dentro de los límites
        if (fila >= 0 && fila < 3 && columna >= 0 && columna < 3) {
            // Validar que la celda del mini-tablero correspondiente esté vacía
            res = tableroGrande.getTableroGrande()[filaMiniTablero][columnaMiniTablero].getTableroChico()[fila][columna] == ' ';
        }

        return res;// Devuelve el resultado de la validación
    }

    public void mostrarTablero(int tableroARemarcar) {
        // Códigos ANSI para color de fondo
        String fondoVerde = "\u001B[42m";   // Fondo verde
        String fondoAmarillo = "\u001B[43m"; // Fondo amarillo
        String resetColor = "\u001B[0m";     // Restablece los colores
        String letraRoja = "\u001B[41m";// Letra color rojo
        String letraAzul = "\u001B[44m";// Letra color azul

        char[][] tablero = new char[19][19]; // Matriz 19x19 para colocar todas las posiciones

        inicializarTablero(tablero);  // Inicializa con bordes y espacios jugables

        // Coordenadas del mini-tablero seleccionado
        int filaInicio = (tableroARemarcar / 3) * 6;  // Fila inicial del mini-tablero seleccionado
        int columnaInicio = (tableroARemarcar % 3) * 6;  // Columna inicial del mini-tablero seleccionado

        // Llenar el tablero con las jugadas actuales
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                TableroChico miniTablero = tableroGrande.getTableroGrande()[i][j];
                for (int k = 0; k < 3; k++) {
                    for (int l = 0; l < 3; l++) {
                        char valor = miniTablero.getTableroChico()[k][l];
                        int fila = i * 6 + k * 2 + 1;
                        int columna = j * 6 + l * 2 + 1;
                        tablero[fila][columna] = valor;
                    }
                }
            }
        }

        // Fila y columna fin deben ir hasta la próxima división de 6 (no incluyen el límite)
        int filaFin = filaInicio + 6;  // Fila final del mini-tablero
        int columnaFin = columnaInicio + 6;  // Columna final del mini-tablero

        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                if ((i == filaInicio || i == filaFin) && j >= columnaInicio && j <= columnaFin) {
                    System.out.print(fondoAmarillo + tablero[i][j] + resetColor);
                } else {
                    if (i > filaInicio && i < filaFin && (j == columnaInicio || j == columnaFin)) {
                        System.out.print(fondoAmarillo + tablero[i][j] + resetColor);

                    } else {
                        if (tablero[i][j] == '*') {
                            System.out.print(fondoVerde + tablero[i][j] + resetColor);

                        } else {
                            int filaTablero = i / 6;
                            int colTablero = j / 6;
                            if (tableroGrande.getTableroGrande()[filaTablero][colTablero].getGanado()) {
                                System.out.print(tableroGrande.getTableroGrande()[filaTablero][colTablero].getGanador().getColor() + tablero[i][j] + ANSI_RESET);
                            } else {
                                if (tablero[i][j] == 'X') {
                                    System.out.print(ANSI_RED + tablero[i][j] + ANSI_RESET);
                                } else if (tablero[i][j] == 'O') {
                                    System.out.print(ANSI_BLUE + tablero[i][j] + ANSI_RESET);
                                } else {
                                    System.out.print(tablero[i][j]);

                                }
                            }

                        }
                    }
                }
            }
            System.out.println();  // Nueva línea después de cada fila
        }
    }

    private static void inicializarTablero(char[][] tablero) {
        // Llenar todo el tablero con los bordes, separadores y posiciones jugables (' ')
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                if (i % 6 == 0) {
                    // Bordes horizontales grandes (con '*')
                    tablero[i][j] = '*';
                } else if (j % 6 == 0) {
                    // Bordes verticales grandes (con '*')
                    tablero[i][j] = '*';
                } else if (i % 2 == 0) {
                    // Líneas horizontales internas (con '-')
                    tablero[i][j] = '-';
                } else if (j % 2 == 0) {
                    // Líneas verticales internas (con '|')
                    tablero[i][j] = '|';
                } else {
                    // Posiciones jugables (con ' ')
                    tablero[i][j] = ' ';
                }
            }
        }
    }

    // Método para obtener el color correspondiente a un valor del tablero
    private String obtenerColor(char valor) {
        String color = "";// Inicializa la variable de color
        switch (valor) {
            case 'X':
                color = ANSI_RED;// Asigna color rojo para 'X'
                break;
            case 'O':
                color = ANSI_BLUE;// Asigna color azul para 'O'
                break;
            default:
                color = ANSI_RESET; // Asigna color por defecto para celdas vacías
        }
        return color;// Devuelve el color correspondient
    }

    // Método para verificar si un jugador ha ganado
    private boolean verificarGanador(Jugador jug, char jugador, String jugada, String miniTablero) {
        String color = jug.getColor();
        String resetColor = "\u001B[0m";
        boolean res = false; // Resultado final de la verificación

        // Verificar cada minitablero
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Verifica si se ha ganado el mini-tablero y si aún no ha sido marcado como ganado
                if (tableroGrande.getTableroGrande()[i][j].verificarGanadorTableroChico(jugador)
                        && !tableroGrande.getTableroGrande()[i][j].getGanado()) {
                    tableroGrande.getTableroGrande()[i][j].setGanado(true);
                    tableroGrande.getTableroGrande()[i][j].setGanador(jug);

                    System.out.println(color + jug.getAlias() + resetColor + " ha ganado el mini tablero " + miniTablero + "!");
                }
            }
        }

        // Verificar el tablero grande
        res = tableroGrande.verificarGanadorTableroGrande(); // Verifica el ganador en el tablero grande
        return res; // Devuelve el resultado de la verificación
    }

    // Método para generar una jugada aleatoria para la computadora
    public void realizarJugadaMagica(Jugador j, String miniTablero, String jugada) {
        // Obtener el índice del mini-tablero donde se realizará la jugada mágica
        tableroChicoDestino = obtenerIndiceTableroChico(miniTablero);

        // Calcular la fila y la columna del tablero grande donde se encuentra el mini-tablero a resetear
        int filaTableroGrande = tableroChicoDestino / 3;
        int columnaTableroGrande = tableroChicoDestino % 3;

        // Reiniciar todas las celdas del mini-tablero seleccionado
        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 3; col++) {
                tableroGrande.getTableroGrande()[filaTableroGrande][columnaTableroGrande].getTableroChico()[fila][col] = ' ';
            }
        }
        tableroGrande.getTableroGrande()[filaTableroGrande][columnaTableroGrande].setGanado(false); // Realizar la jugada en el mini-tablero especificado
        realizarJugada(jugada, j);
    }

    public String pedirJugadaComputadora(String miniTablero) {
        String jugadaComputadora = "";

        tableroChicoDestino = obtenerIndiceTableroChico(miniTablero);// Obtiene el índice del mini-tablero
        // Obtener las coordenadas del mini-tablero
        int filaMiniTablero = tableroChicoDestino / 3;
        int columnaMiniTablero = tableroChicoDestino % 3;

        char[][] tableroSeleccionado = tableroGrande.getTableroGrande()[filaMiniTablero][columnaMiniTablero].getTableroChico();
        boolean posicionValida = false;

        while (!posicionValida) {
            int filaRandom = (int) (Math.random() * 3); //Genera un numero random entre 0 y 2 para la fila
            int colRandom = (int) (Math.random() * 3); //Genera un numero random entre 0 y 2 para la columna

            if (tableroSeleccionado[filaRandom][colRandom] == ' ') {
                posicionValida = true;
                char[] caracteres = {'A', 'B', 'C'};
                jugadaComputadora = caracteres[filaRandom] + Integer.toString(colRandom + 1);
            }

        }
        System.out.println("");
        System.out.println("Juega la computadora : " + jugadaComputadora);
        System.out.println("");
        return jugadaComputadora;
    }

}
