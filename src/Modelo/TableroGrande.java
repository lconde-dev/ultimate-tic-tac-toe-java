/*
  Lucas Conde - 340100
  Paulina Vazquez - 325917
  M2A
 */
package Modelo;

class TableroGrande {

    private TableroChico[][] tableroGrande;

    public TableroChico[][] getTableroGrande() {
        return tableroGrande;
    }

    public void setTableroGrande(TableroChico[][] tab) {
        this.tableroGrande = tab;
    }

    public TableroGrande() {
        TableroChico[][] tab = new TableroChico[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tab[i][j] = new TableroChico();
            }
        }
        setTableroGrande(tab);
    }

    public boolean verificarGanadorTableroGrande() {
        boolean res = false;
        char[][] tableroAux = new char[3][3];

        // Guardar resultados de los minitableros
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (this.getTableroGrande()[i][j].getGanado()) {
                    tableroAux[i][j] = this.getTableroGrande()[i][j].getGanador().getSimbolo().charAt(0);
                } else {
                    tableroAux[i][j] = ' ';
                }
            }
        }

        // Verificar filas
        for (int i = 0; i < 3 && !res; i++) {
            if (tableroAux[i][0] != ' ' && tableroAux[i][0] == tableroAux[i][1] && tableroAux[i][1] == tableroAux[i][2]) {
                res = true;
            }
        }

        // Verificar columnas
        for (int j = 0; j < 3 && !res; j++) {
            if (tableroAux[0][j] != ' ' && tableroAux[0][j] == tableroAux[1][j] && tableroAux[1][j] == tableroAux[2][j]) {
                res = true;
            }
        }

        // Verificar diagonales
        if (!res && tableroAux[0][0] != ' ' && tableroAux[0][0] == tableroAux[1][1] && tableroAux[1][1] == tableroAux[2][2]) {
            res = true;
        }
        if (!res && tableroAux[0][2] != ' ' && tableroAux[0][2] == tableroAux[1][1] && tableroAux[1][1] == tableroAux[2][0]) {
            res = true;
        }

        return res;
    }

    public boolean verificarEmpateTableroGrande() {
        boolean res = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (!this.getTableroGrande()[i][j].getGanado()) {
                    res = false; // Si algún minitablero no está ganado, no hay empate
                }
            }
        }
        return res; // Todos los minitableros están ganados
    }

}
