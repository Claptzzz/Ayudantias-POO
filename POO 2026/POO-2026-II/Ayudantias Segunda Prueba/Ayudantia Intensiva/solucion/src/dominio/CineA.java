package dominio;

import visitor.Visitor;

/**
 * Cine tradicional.
 */
public class CineA extends Cine {

    private boolean tieneEstacionamiento;

    public CineA(String nombre, String ciudad, int salas, boolean tieneEstacionamiento) {
        super(nombre, ciudad, salas);
        this.tieneEstacionamiento = tieneEstacionamiento;
    }

    public boolean tieneEstacionamiento() {
        return tieneEstacionamiento;
    }

    @Override
    public String getTipo() {
        return "CineA";
    }

    @Override
    public String getNombreComercial() {
        return "Tradicional";
    }

    @Override
    public String getAtributosPropios() {
        return "Estacionamiento: " + (tieneEstacionamiento ? "si" : "no");
    }

    @Override
    public int aceptar(Visitor visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nEstacionamiento: " + (tieneEstacionamiento ? "si" : "no");
    }
}
