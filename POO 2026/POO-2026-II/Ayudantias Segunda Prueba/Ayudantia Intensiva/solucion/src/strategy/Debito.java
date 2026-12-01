package strategy;

public class Debito implements MetodoPago {

    @Override
    public int aplicarDescuento(int monto) {
        return (int) Math.round(monto * 0.90);
    }

    @Override
    public String getNombre() {
        return "Debito";
    }

    @Override
    public int getPorcentajeDescuento() {
        return 10;
    }
}
