package dominio;

import visitor.Visitor;

/**
 * Cine IMAX.
 */
public class CineC extends Cine {

    private int metrosPantalla;

    public CineC(String nombre, String ciudad, int salas, int metrosPantalla) {
        super(nombre, ciudad, salas);
        this.metrosPantalla = metrosPantalla;
    }

    public int getMetrosPantalla() {
        return metrosPantalla;
    }

    @Override
    public String getTipo() {
        return "CineC";
    }

    @Override
    public String getNombreComercial() {
        return "IMAX";
    }

    @Override
    public String getAtributosPropios() {
        return "Pantalla: " + metrosPantalla + " m2";
    }

    @Override
    public int aceptar(Visitor visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nPantalla: " + metrosPantalla + " m2";
    }
}
