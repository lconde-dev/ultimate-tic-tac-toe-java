/*
  Lucas Conde - 340100
  Paulina Vazquez - 325917
  M2A
 */
package Modelo;

import java.util.*;

public class Sistema {

    private ArrayList<Jugador> listaJugadores;
    private Juego juego;

    public ArrayList<Jugador> getListaJugadores() {
        return listaJugadores;
    }

    public void setListaJugadores(ArrayList<Jugador> listaJugadores) {
        this.listaJugadores = listaJugadores;
    }

    public Juego getJuego() {
        return juego;
    }

    public void setJuego(Juego juego) {
        this.juego = juego;
    }

    public Sistema() {
        listaJugadores = new ArrayList<>();
        juego = new Juego();
    }

    public void crearJugador(String nombre, int edad, String alias) {
        Jugador j = new Jugador(nombre, edad, alias);
        this.getListaJugadores().add(j);
    }

    public void ordenarRanking() {
        Collections.sort(listaJugadores, new Comparator<Jugador>() {
            //@Override
            public int compare(Jugador j1, Jugador j2) {
                return Integer.compare(j2.getContVictorias(), j1.getContVictorias());
            }
        });
    }

    public boolean existeAlias(String unAlias) {
        Iterator<Jugador> it = this.listaJugadores.iterator();
        boolean ok = false;
        while (it.hasNext()) {
            if (unAlias.equalsIgnoreCase(it.next().getAlias())) {
                ok = true;
            }
        }

        return ok;
    }

    public void resetearJuego() {
        Juego j = new Juego();
        this.setJuego(j);
    }
}
