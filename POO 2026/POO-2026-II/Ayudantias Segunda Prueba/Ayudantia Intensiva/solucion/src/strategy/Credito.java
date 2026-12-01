package strategy;

public class Credito implements MetodoPago {

    @Override
    public int aplicarDescuento(int monto) {
        return (int) Math.round(monto * 0.80);
    }

    @Override
    public String getNombre() {
        return "Credito";
    }

    @Override
    public int getPorcentajeDescuento() {
        return 20;
    }
}
