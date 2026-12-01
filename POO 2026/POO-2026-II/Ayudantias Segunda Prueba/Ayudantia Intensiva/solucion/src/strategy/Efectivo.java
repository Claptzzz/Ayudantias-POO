package strategy;

public class Efectivo implements MetodoPago {

    @Override
    public int aplicarDescuento(int monto) {
        return monto;
    }

    @Override
    public String getNombre() {
        return "Efectivo";
    }

    @Override
    public int getPorcentajeDescuento() {
        return 0;
    }
}
