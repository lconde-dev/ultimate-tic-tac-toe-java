/*
  Lucas Conde - 340100
  Paulina Vazquez - 325917
  M2A
 */
package Modelo;

public class Jugador {

    private String nombre;
    private int edad;
    private String alias;
    private int contVictorias;
    private boolean jugadaMagicaUsada;
    private String color;
    private String simbolo;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public int getContVictorias() {
        return contVictorias;
    }

    public void setContVictorias(int contVictorias) {
        this.contVictorias = contVictorias;
    }

    public boolean getJugadaMagicaUsada() {
        return jugadaMagicaUsada;
    }

    public void setJugadaMagicaUsada(boolean JugadaMagicaUsada) {
        this.jugadaMagicaUsada = JugadaMagicaUsada;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public Jugador() {
        String ANSI_RESET = "\u001B[0m";

        this.setNombre("Sin Nombre");
        this.setEdad(0);
        this.setAlias("Sin Alias");
        this.setContVictorias(0);
        this.setJugadaMagicaUsada(false);
        this.setColor(ANSI_RESET);
        this.setSimbolo("");
    }

    public Jugador(String UnNombre, int UnaEdad, String UnAlias) {
        String ANSI_RESET = "\u001B[0m";

        this.setNombre(UnNombre);
        this.setEdad(UnaEdad);
        this.setAlias(UnAlias);
        this.setContVictorias(0);
        this.setJugadaMagicaUsada(false);
        this.setColor(ANSI_RESET);
        this.setSimbolo("");
    }

    public void resetearJugador() {
        this.setJugadaMagicaUsada(false);
        this.setColor("");
        this.setSimbolo("");
    }
}
