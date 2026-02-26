/*
  Lucas Conde - 340100
  Paulina Vazquez - 325917
  M2A
 */
package Modelo;

public class TableroChico {

    private char[][] tableroChico;
    private boolean ganado;
    private Jugador ganador;

    public TableroChico() {
        char[][] tab = new char[3][3];

        // Inicializar el tablero con espacios vacíos
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tab[i][j] = ' ';
            }
        }
        this.setTableroChico(tab);

        this.setGanado(false); // Inicialmente no está ganado

        Jugador ganador = new Jugador();
        this.setGanador(ganador);
    }

    public void setTableroChico(char[][] tablero) {
        this.tableroChico = tablero;
    }

    public char[][] getTableroChico() {
        return tableroChico;
    }

    public boolean getGanado() {
        return ganado;
    }

    public void setGanado(boolean ganado) {
        this.ganado = ganado;
    }

    public Jugador getGanador() {
        return ganador;
    }

    public void setGanador(Jugador ganador) {
        this.ganador = ganador;
    }

    public boolean verificarGanadorTableroChico(char jugador) {
        boolean res = false;
        char[][] matriz = this.getTableroChico();

        // Verificar filas
        for (int i = 0; i < 3 && !res; i++) {
            if (matriz[i][0] == jugador && matriz[i][1] == jugador && matriz[i][2] == jugador) {
                res = true;
            }
        }

        // Verificar columnas
        for (int j = 0; j < 3 && !res; j++) {
            if (matriz[0][j] == jugador && matriz[1][j] == jugador && matriz[2][j] == jugador) {
                res = true;
            }
        }

        // Verificar diagonales
        if (!res && matriz[0][0] == jugador && matriz[1][1] == jugador && matriz[2][2] == jugador) {
            res = true;
        }
        if (!res && matriz[0][2] == jugador && matriz[1][1] == jugador && matriz[2][0] == jugador) {
            res = true;
        }
        return res;
    }
}
