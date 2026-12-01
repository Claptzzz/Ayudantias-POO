package dominio;

import visitor.Visitor;

/**
 * Cine VIP.
 */
public class CineD extends Cine {

    private int asientosPorSala;
    private boolean incluyeComida;

    public CineD(String nombre, String ciudad, int salas, int asientosPorSala, boolean incluyeComida) {
        super(nombre, ciudad, salas);
        this.asientosPorSala = asientosPorSala;
        this.incluyeComida = incluyeComida;
    }

    public int getAsientosPorSala() {
        return asientosPorSala;
    }

    public boolean incluyeComida() {
        return incluyeComida;
    }

    @Override
    public String getTipo() {
        return "CineD";
    }

    @Override
    public String getNombreComercial() {
        return "VIP";
    }

    @Override
    public String getAtributosPropios() {
        return "Asientos por sala: " + asientosPorSala + " | Comida: " + (incluyeComida ? "si" : "no");
    }

    @Override
    public int aceptar(Visitor visitor) {
        return visitor.visitar(this);
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nAsientos por sala: " + asientosPorSala
                + "\nIncluye comida: " + (incluyeComida ? "si" : "no");
    }
}
