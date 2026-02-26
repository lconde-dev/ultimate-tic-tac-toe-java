/*
  Lucas Conde - 340100
  Paulina Vazquez - 325917
  M2A
 */
package Interfaz;

import Modelo.Jugador;
import Modelo.Sistema;
import java.util.*;

public class OblProg2 {

    public static void main(String[] args) {
        Sistema s = new Sistema();
        animacionBienvenida();// Muestra una animación de bienvenida
        mostrarMenu(s);// Muestra el menú principal
    }

    // Muestra un mensaje de bienvenida y pausa el programa por 2 segundos
    //LA FUNCION ANIMACION BIENVENIDA Y ESPERAR FUERON REALIZADAS CON INTELIGENCIA ARTIFICIAL
    public static void animacionBienvenida() {
        String[] silabas = {"Bien", "ve", "ni", "dos"};

        for (String silaba : silabas) {
            System.out.print(silaba); // Imprime la sílaba sin salto de línea
            esperar(500); // Espera 500 milisegundos entre sílabas
        }
        System.out.println(); // Salto de línea al final de la palabra
    }

    //LA FUNCION ESPETAR FUE REALIZAD CON INTELIGENCIA ARTIFICIAL
    private static void esperar(int milisegundos) {
        try {
            Thread.sleep(milisegundos); // Pausa la ejecución durante el tiempo especificado
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // En caso de interrupción, manejar la excepción
            System.out.println("Error en la espera");
        }
    }

    // Muestra el menú principal y gestiona la entrada del usuario
    public static void mostrarMenu(Sistema s) {
        String ANSI_RESET = "\u001B[0m";
        String ANSI_RED = "\u001B[31m";
        String ANSI_BLUE = "\u001B[34m";

        Scanner in = new Scanner(System.in);
        boolean continuar = true;// Controla si el menú debe seguir mostrándose

        while (continuar) {
            mostrarOpcionesMenu(s); // Muestra las opciones del menú

            // Lee la entrada del usuario
            String entrada = in.nextLine();

            // Verifica si la entrada es valida
            if (esEntradaValida(entrada)) {
                int opcion = Integer.parseInt(entrada); // Convierte la cadena en entero

                // Ejecuta la acción correspondiente a la opción seleccionada
                switch (opcion) {
                    case 1:
                        crearJugador(s); // Opción para crear un nuevo jugador
                        break;
                    case 2:
                        jugarEntreDosJugadores(s); // Opción para jugar entre dos jugadores
                        break;
                    case 3:
                        jugarVsComputadora(s); // Opción para jugar contra la computadora
                        break;
                    case 4:
                        mostrarRanking(s); //Opción para mostrar ranking
                        break;
                    case 5:
                        System.out.println("Fin del programa");
                        continuar = false;
                        break;
                    default:
                        System.out.println("Opcion no valida"); // Manejo de opción inválida
                }
            } else {
                // Si la entrada no es un número válido, se informa al usuario
                System.out.println("Entrada no valida. Por favor, ingrese un numero entre 1 y 5.");
            }
        }
    }

    // Muestra las opciones del menú principal
    public static void mostrarOpcionesMenu(Sistema s) {
        System.out.println("");
        System.out.println("******************************");
        System.out.println("GRAN TA TE TI MENU - PRINCIPAL");
        System.out.println("******************************");
        // Opciones del menú
        System.out.println("1. Registrar un jugador");
        System.out.println("2. Jugar al Gran Tateti entre 2 personas");
        System.out.println("3. Jugar al Gran Tateti vs la Computadora");
        System.out.println("4. Ver Ranking");
        System.out.println("5. Salir del Juego");
        System.out.println("");
        System.out.println("Ingrese su opcion (1-5)");
    }

    public static boolean esEntradaValida(String entrada) {
        boolean ret = false;
        try {
            int num = Integer.parseInt(entrada);
            ret = num >= 1 && num <= 5;
        } catch (NumberFormatException e) {

        }
        return ret;
    }

    // Muestra los jugadores disponibles en el sistema
    private static void mostrarJugadoresDisponibles(Sistema s) {
        if (s.getListaJugadores().size() == 1) {//Muestra si hay un solo jugador
            System.out.println(s.getListaJugadores().size() + " Jugador disponible");
        } else {//Muestra si hay mas de un jugador
            System.out.println(s.getListaJugadores().size() + " Jugadores disponibles");
        }
        System.out.println("");

        Iterator<Jugador> iterator = s.getListaJugadores().iterator();
        int cant = 1;
        while (iterator.hasNext()) {
            Jugador j = iterator.next();// Muestra información de cada jugador
            System.out.println(cant + ". " + j.getAlias() + " (" + j.getNombre() + ", " + j.getEdad() + ")");
            cant++;
        }
    }

    // Permite al usuario crear un nuevo jugador
    private static void crearJugador(Sistema s) {
        Scanner in = new Scanner(System.in);
        System.out.println("Ingrese nombre: ");
        String nombre = in.nextLine();

        // Verifica que el nombre no esté vacío
        while (nombre.length() < 3) {
            System.out.println("El nombre debe tener como minimo tres caracteres, intenta de nuevo");
            nombre = in.nextLine();
        }

        // Verifica que la edad esté en un rango válido
        System.out.println("Ingrese edad");
        String entrada = in.nextLine(); // Leer la entrada como cadena

        // Mientras la entrada no sea válida (no numérica o fuera de rango)
        while (!esEdadValida(entrada)) {
            System.out.println("Edad fuera de rango o entrada no valida. Ingrese una edad entre 1 y 100.");
            entrada = in.nextLine(); // Vuelve a pedir la entrada
        }

        int edad = Integer.parseInt(entrada); // Convertir la entrada válida a entero

        // Verifica que el alias sea único y no esté vacío
        System.out.println("Ingrese alias: ");
        String alias = in.nextLine();
        while (s.existeAlias(alias) || alias.length() == 0) {
            if (s.existeAlias(alias)) {
                System.out.println("El alias ingresado ya existe! Debes ingresar uno nuevo.");
                alias = in.nextLine();
            } else {
                if (alias.length() == 0) {
                    System.out.println("El alias no puede estar vacio. Debes ingresar uno nuevo.");
                    alias = in.nextLine();
                }
            }
        }

        // Crea el jugador en el sistema
        s.crearJugador(nombre, edad, alias);
    }

    public static boolean esEdadValida(String entrada) {
        boolean ret = false;
        try {
            int edad = Integer.parseInt(entrada); // Intentar convertir la entrada a número
            ret = edad >= 1 && edad <= 100; // Verificar si está dentro del rango
        } catch (NumberFormatException e) {

        }
        return ret;
    }

    // Inicia una partida entre dos jugadores
    private static void jugarEntreDosJugadores(Sistema s) {
        if (s.getListaJugadores().size() < 2) {
            System.out.println("Debe haber al menos 2 jugadores registrados para iniciar la partida.");

        } else {
            Jugador[] jugadores = seleccionarJugadores(s);
            String miniTableroInicial = inicializarMiniTablero();
            jugarDosJugadores(s, jugadores[0], jugadores[1], miniTableroInicial);
        }
    }

    private static Jugador[] seleccionarJugadores(Sistema s) {
        String ANSI_RED = "\u001B[31m";
        String ANSI_BLUE = "\u001B[34m";
        mostrarJugadoresDisponibles(s); // Muestra los jugadores disponibles

        // Asignar color y símbolo al momento de la selección
        Jugador jugador1 = seleccionarJugador(s, ANSI_RED, "Elija el jugador de color " + ANSI_RED + "Rojo", "X");
        Jugador jugador2 = seleccionarJugador(s, ANSI_BLUE, "Elija el jugador de color " + ANSI_BLUE + "Azul", "O");
        jugador1.setColor(ANSI_RED);
        jugador2.setColor(ANSI_BLUE);

        Jugador[] participantes = {jugador1, jugador2};
        return participantes; // Retorna un array con los jugadores
    }

    private static String inicializarMiniTablero() {
        Scanner in = new Scanner(System.in);
        String miniTableroInicial = "";
        boolean miniTableroValido = false;

        while (!miniTableroValido) {
            System.out.print("Ingrese el minitablero donde desea iniciar la partida: ");
            miniTableroInicial = in.nextLine().toUpperCase(); // Convierte a mayúsculas
            if (miniTableroInicial.matches("^[ABC][123]$")) {
                miniTableroValido = true;
            } else {
                System.out.println("Entrada invalida, el primer caracter debe ser A, B o C y el segundo 1, 2 o 3");
            }
        }
        return miniTableroInicial; // Devuelve el minitablero inicial válido
    }

    private static void jugarDosJugadores(Sistema s, Jugador jugador1, Jugador jugador2, String miniTableroInicial) {
        boolean juegoIniciado = true;
        String miniTableroDeLaJugadaAnterior = miniTableroInicial;
        boolean turnoJugadorUno = true; // Jugador 1 inicia

        while (juegoIniciado) {
            Jugador jugadorActual = turnoJugadorUno ? jugador1 : jugador2; // Determina el jugador actual
            String colorActual = turnoJugadorUno ? "\u001B[31m" : "\u001B[34m"; // Define el color según el jugador
            String jugada = pedirJugadaDosJugadores(s, jugadorActual, colorActual); // Pide la jugada al jugador actual

            switch (jugada) {
                case "X":
                    finalizarJuegoEntreDosJugadores(s, jugador1, jugador2);
                    juegoIniciado = false; // Salir del juego
                    break;
                case "M":
                    if (jugadorActual.getJugadaMagicaUsada()) {
                        System.out.println("Ya has usado tu jugada magica en esta partida");
                    } else {
                        miniTableroDeLaJugadaAnterior = usarJugadaMagica(s, jugadorActual, miniTableroDeLaJugadaAnterior, colorActual);
                        miniTableroInicial = "";
                        turnoJugadorUno = !turnoJugadorUno; // Cambiar de turno después de usar la jugada mágica

                    }
                    break;
                default:
                    boolean jugadaValida = procesarJugada(s, jugadorActual, colorActual, jugada, miniTableroInicial, miniTableroDeLaJugadaAnterior);
                    if (!jugadaValida) {
                        System.out.println("Jugada no valida. Intente de nuevo.");

                    } else {
                        miniTableroDeLaJugadaAnterior = jugada; // Actualiza el mini tablero de la jugada anterior
                        miniTableroInicial = ""; // Resetea el mini tablero inicial
                        turnoJugadorUno = !turnoJugadorUno; // Cambiar de turno solo si la jugada fue válida
                    }
                    break;
            }

            // Verificar si hay un ganador
            if (s.getJuego().partidaTerminada) {
                juegoIniciado = false; // Finaliza el juego
                s.resetearJuego(); // Reinicia el estado del juego
                jugador1.resetearJugador(); // Reinicia el jugador 1
                jugador2.resetearJugador(); // Reinicia el jugador 2
            }
        }
    }

    private static void finalizarJuegoEntreDosJugadores(Sistema s, Jugador jugador1, Jugador jugador2) {
        System.out.println("El juego ha terminado por el jugador " + jugador1.getAlias() + " y " + jugador2.getAlias());
        s.resetearJuego(); // Reinicia el estado del juego
        jugador1.resetearJugador(); // Reinicia el jugador 1
        jugador2.resetearJugador(); // Reinicia el jugador 2
    }

    private static String usarJugadaMagica(Sistema s, Jugador jugadorActual, String miniTableroDeLaJugadaAnterior, String colorActual) {
        String ANSI_RESET = "\u001B[0m";

        // Realiza la jugada mágica y obtiene la nueva jugada
        String nuevaJugada = jugadaMagica(s, miniTableroDeLaJugadaAnterior, jugadorActual);

        // Actualiza el estado del miniTableroDeLaJugadaAnterior con la nueva jugada
        miniTableroDeLaJugadaAnterior = nuevaJugada;

        // Muestra el tablero actualizado
        s.getJuego().mostrarTablero(s.getJuego().obtenerIndiceTableroChico(nuevaJugada));

        // Muestra el mensaje con el color actual
        System.out.println(colorActual + miniTableroDeLaJugadaAnterior + ANSI_RESET);
        return miniTableroDeLaJugadaAnterior;
    }

    // Realiza una jugada mágica en el juego
    private static String jugadaMagica(Sistema s, String miniTablero, Jugador j) {
        Scanner in = new Scanner(System.in);
        System.out.println("Has elegido la jugada magica!");// Mensaje de jugada mágica
        System.out.println("Ingresa la posicion en la que quieres jugar:");

        String jugada = in.nextLine().toUpperCase();// Lee la jugada
        // Verifica que la jugada sea válida
        while (!jugada.matches("^[ABC][123]$")) {
            System.out.println("Jugada invalida, el primer caracter debe ser A, B o C y el segundo 1, 2 o 3");
            jugada = in.nextLine().toUpperCase();
        }
        // Realiza la jugada mágica
        s.getJuego().realizarJugadaMagica(j, miniTablero, jugada);
        j.setJugadaMagicaUsada(true);

        return jugada;// Devuelve la jugada
    }

    private static boolean procesarJugada(Sistema s, Jugador jugadorActual, String colorActual, String jugada, String miniTableroInicial, String miniTableroDeLaJugadaAnterior) {
        boolean jugadaValida;
        if (!miniTableroInicial.equals("")) {
            jugadaValida = s.getJuego().jugadaExitosa(jugadorActual, colorActual, miniTableroInicial, jugada);
        } else {
            jugadaValida = s.getJuego().jugadaExitosa(jugadorActual, colorActual, miniTableroDeLaJugadaAnterior, jugada);
        }

        return jugadaValida; // Retorna la jugada si es válida
    }

    // Pide al jugador actual que ingrese su jugada
    private static String pedirJugadaDosJugadores(Sistema s, Jugador jugadorActual, String color) {
        String ANSI_RESET = "\u001B[0m";
        Scanner in = new Scanner(System.in);
        String jugada = "";
        boolean jugadaValida = false;
        System.out.println(color + jugadorActual.getAlias() + ANSI_RESET + ", Es tu turno:");// Indica de quién es el turno
        while (!jugadaValida) {
            System.out.print("Ingrese su jugada (o X para salir, M para jugada magica): ");
            jugada = in.nextLine().toUpperCase();// Convierte a mayúsculas
            if (jugada.matches("^[ABC][123]$") || jugada.equals("X") || jugada.equals("M")) {
                jugadaValida = true;
            } else {
                System.out.println("Entrada invalida, el primer caracter debe ser A, B o C y el segundo 1, 2 o 3");
            }
        }
        return jugada;// Devuelve la jugada
    }

    // Pide al jugador actual que ingrese su jugada
    private static String pedirJugadaUnJugador(Sistema s, Jugador jugadorActual, String color) {
        String ANSI_RESET = "\u001B[0m";
        Scanner in = new Scanner(System.in);
        String jugada = "";
        boolean jugadaValida = false;
        System.out.println(color + jugadorActual.getAlias() + ANSI_RESET + ", Es tu turno:");// Indica de quién es el turno
        while (!jugadaValida) {
            System.out.print("Ingrese su jugada (o X para salir): ");
            jugada = in.nextLine().toUpperCase();// Convierte a mayúsculas
            if (jugada.matches("^[ABC][123]$") || jugada.equals("X")) {
                jugadaValida = true;
            } else {
                System.out.println("Entrada invalida, el primer caracter debe ser A, B o C y el segundo 1, 2 o 3");
            }
        }
        return jugada;// Devuelve la jugada
    }

    // Permite al usuario seleccionar un jugador para la partida
    private static Jugador seleccionarJugador(Sistema s, String color, String mensaje, String simbolo) {
        Scanner in = new Scanner(System.in);
        Jugador jugador = null;
        boolean seleccionValida = false;
        // Controla la validez de la selección
        String ANSI_RESET = "\u001B[0m";
        while (!seleccionValida) {
            System.out.println(mensaje + ANSI_RESET + "(1-" + s.getListaJugadores().size() + ")");// Muestra el mensaje

            String entrada = in.nextLine();

            if (esNumeroValido(entrada)) {
                int jugadorIndex = Integer.parseInt(entrada) - 1; //Convierte a numero y ajusta el indice

                // Verifica que la selección sea válida
                if (jugadorIndex >= 0 && jugadorIndex < s.getListaJugadores().size()) {
                    jugador = s.getListaJugadores().get(jugadorIndex);
                    if (jugador.getSimbolo().equals("")) {
                        jugador.setSimbolo(simbolo);// Asigna el símbolo al jugador
                        seleccionValida = true;
                    } else {
                        System.out.println("El jugador ya está participando en la partida, elija otro jugador.");// Mensaje de error
                    }
                } else {
                    System.out.println("Opcion no valida, elija un jugador valido.");// Mensaje de error
                }
            } else {
                System.out.println("Entrada no valida, por favor ingrese un numero.");// Mensaje de error
            }
        }

        System.out.println(ANSI_RESET + "Jugador " + color + jugador.getAlias() + ANSI_RESET + " seleccionado.");// Confirma la selección
        return jugador;// Devuelve el jugador seleccionado
    }

    private static boolean esNumeroValido(String entrada) {
        boolean ret = false;
        try {
            int num = Integer.parseInt(entrada); // Intenta convertir la entrada a número
            ret = num > 0; // Devuelve true si el número es mayor que 0
        } catch (NumberFormatException e) {
        }
        return ret;
    }

    private static void jugarVsComputadora(Sistema s) {
        if (s.getListaJugadores().size() < 1) {
            System.out.println("Debe haber al menos 1 jugador registrado para iniciar la partida.");
        } else {
            Jugador jugador = seleccionarJugador(s);
            String miniTableroInicial = inicializarMiniTablero();
            jugarConUnJugador(s, jugador, miniTableroInicial);
        }
    }

    private static void jugarConUnJugador(Sistema s, Jugador jugador, String miniTableroInicial) {
        boolean juegoIniciado = true;
        String miniTableroDeLaJugadaAnterior = miniTableroInicial;
        boolean turnoJugador = true; // El jugador inicia

        while (juegoIniciado) {
            String colorActual = turnoJugador ? "\u001B[31m" : "\u001B[34m"; // Define el color según el jugador

            Jugador computadora = new Jugador("Computadora", 1, "Computadora");
            computadora.setSimbolo("O");
            computadora.setColor("\u001B[34m");
            jugador.setColor("\u001B[31m");

            String jugada;

            if (turnoJugador) {
                jugada = pedirJugadaUnJugador(s, jugador, colorActual); // Pide la jugada al jugador actual

                switch (jugada) {
                    case "X":
                        finalizarJuegoVsComputadora(s, jugador);
                        juegoIniciado = false; // Salir del juego
                        break;
                    default:
                        boolean jugadaValida = procesarJugada(s, jugador, colorActual, jugada, miniTableroInicial, miniTableroDeLaJugadaAnterior);
                        if (jugadaValida) {
                            miniTableroDeLaJugadaAnterior = jugada; // Actualiza el mini tablero de la jugada anterior
                            miniTableroInicial = ""; // Resetea el mini tablero inicial
                            turnoJugador = false; // Cambiar de turno solo si la jugada fue válida
                        }

                        break;
                }
            } else {
                String jugadaComputadora = s.getJuego().pedirJugadaComputadora(miniTableroDeLaJugadaAnterior);

                boolean jugadaValida = procesarJugada(s, computadora, colorActual, jugadaComputadora, miniTableroInicial, miniTableroDeLaJugadaAnterior);

                if (jugadaValida) {
                    miniTableroDeLaJugadaAnterior = jugadaComputadora; // Actualiza el mini tablero de la jugada anterior
                    miniTableroInicial = ""; // Resetea el mini tablero inicial
                    turnoJugador = true;
                }
            }

            // Verificar si hay un ganador
            if (s.getJuego().partidaTerminada) {
                juegoIniciado = false; // Finaliza el juego
                s.resetearJuego(); // Reinicia el estado del juego
                jugador.resetearJugador();
            }
        }
    }

    private static Jugador seleccionarJugador(Sistema s) {
        String ANSI_RED = "\u001B[31m";
        mostrarJugadoresDisponibles(s); // Muestra los jugadores disponibles

        Jugador j = seleccionarJugador(s, ANSI_RED, "Elija el jugador de color " + ANSI_RED + "Rojo", "X");
        return j;
    }

    private static void finalizarJuegoVsComputadora(Sistema s, Jugador jugador) {
        System.out.println("El juego ha terminado por el jugador " + jugador.getAlias());
        s.resetearJuego(); // Reinicia el estado del juego
        jugador.resetearJugador(); // Reinicia el jugador
    }

    //String.format("%-15s | %s") FUE REALIZADO CON INTELIGENCIA ARTIFICIAL
    private static void mostrarRanking(Sistema s) {
        s.ordenarRanking(); // Ordena el ranking de jugadores

        if (s.getListaJugadores().isEmpty()) {
            System.out.println("Aun no se ingreso ningun jugador!");
        } else {
            System.out.println("Este es el ranking!");
            for (Jugador j : s.getListaJugadores()) {
                String numerales = "#".repeat(j.getContVictorias()); // Crear la cadena de numerales
                String res = String.format("%-15s | %s", j.getAlias(), numerales); // Formatear cada línea
                System.out.println(res);
            }
            System.out.println(""); // Línea en blanco al final
        }
    }
}
