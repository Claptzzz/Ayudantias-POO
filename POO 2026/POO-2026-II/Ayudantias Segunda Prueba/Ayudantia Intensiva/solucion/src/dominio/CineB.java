package dominio;

import util.Formato;
import visitor.Visitor;

/**
 * Cine 3D.
 */
public class CineB extends Cine {

    private int costoLentes;

    public CineB(String nombre, String ciudad, int salas, int costoLentes) {
        super(nombre, ciudad, salas);
        this.costoLentes = costoLentes;
    }

    public int getCostoLentes() {
        return costoLentes;
    }

    @Override
    public String getTipo() {
        return "CineB";
    }

    @Override
    public String getNombreComercial() {
        return "3D";
    }

    @Override
    public String getAtributosPropios() {
        return "Lentes: " + Formato.dinero(costoLentes);
    }

    @Override
    public int aceptar(Visitor visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nCosto de lentes: " + Formato.dinero(costoLentes);
    }
}
