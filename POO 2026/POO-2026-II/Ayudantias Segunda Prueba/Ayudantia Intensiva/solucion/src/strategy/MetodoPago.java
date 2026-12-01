package strategy;


public interface MetodoPago {

    int aplicarDescuento(int monto);

    String getNombre();

    int getPorcentajeDescuento();
}
