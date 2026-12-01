package dominio;

import strategy.MetodoPago;
import util.Formato;

public class Venta {

    private Cine cine;
    private Pelicula pelicula;
    private int cantidad;
    private MetodoPago metodoPago;
    private int totalBruto;
    private int totalFinal;

    public Venta(Cine cine, Pelicula pelicula, int cantidad, MetodoPago metodoPago,
                 int totalBruto, int totalFinal) {
        this.cine = cine;
        this.pelicula = pelicula;
        this.cantidad = cantidad;
        this.metodoPago = metodoPago;
        this.totalBruto = totalBruto;
        this.totalFinal = totalFinal;
    }

    public Cine getCine() {
        return cine;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public int getCantidad() {
        return cantidad;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public int getTotalBruto() {
        return totalBruto;
    }

    public int getTotalFinal() {
        return totalFinal;
    }

    @Override
    public String toString() {
        return cine.getNombre() + " (" + cine.getCiudad() + ") | "
                + pelicula.getTitulo() + " | "
                + cantidad + (cantidad == 1 ? " boleto" : " boletos") + " | "
                + metodoPago.getNombre() + " | "
                + "Bruto: " + Formato.dinero(totalBruto) + " | "
                + "Total: " + Formato.dinero(totalFinal);
    }
}
