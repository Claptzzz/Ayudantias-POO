package visitor;

import dominio.CineA;
import dominio.CineB;
import dominio.CineC;
import dominio.CineD;

public class VisitorTarifa implements Visitor {

    @Override
    public int visitar(CineA cine) {
        int precio = 4000;
        if (cine.tieneEstacionamiento()) {
            precio += 500;
        }
        return precio;
    }

    @Override
    public int visitar(CineB cine) {
        return 5000 + cine.getCostoLentes();
    }

    @Override
    public int visitar(CineC cine) {
        return 6000 + 10 * cine.getMetrosPantalla();
    }

    @Override
    public int visitar(CineD cine) {
        int precio = 8000;
        if (cine.incluyeComida()) {
            precio += 3000;
        }
        if (cine.getAsientosPorSala() <= 20) {
            return (int) Math.round(precio * 1.15);
        }
        return precio;
    }
}
