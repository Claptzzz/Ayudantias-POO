package sistema;

import java.util.ArrayList;


public interface Sistema {

    // ---------- Carga de archivos ----------

    void agregarCiudad(String nombre);

    void agregarCine(String ciudad, String[] partes);

    void agregarPelicula(String tipoCine, String[] partes);

    boolean registrarVenta(String nombreCine, String tituloPelicula, int cantidad, String metodoPago);

    String obtenerTodosLosCines();

    String obtenerCinesDeCiudad(String ciudad);

    String obtenerFichaCine(String nombreCine);

    String obtenerCarteleraCompleta();

    String obtenerCarteleraDeCine(String nombreCine);

    String obtenerVentas();

    ArrayList<String> obtenerNombresCiudades();

    ArrayList<String> obtenerNombresCinesDeCiudad(String ciudad);

    String obtenerResumenCine(String nombreCine);

    ArrayList<String> obtenerTitulosCartelera(String nombreCine);

    String obtenerResumenPelicula(String titulo);

    ArrayList<String> obtenerNombresMetodosPago();

    String obtenerResumenMetodoPago(String nombre);

    String obtenerResumenCompra(String nombreCine, String tituloPelicula, int cantidad, String metodoPago);

    int obtenerTotalBoletos();

    int obtenerTotalRecaudado();

    String obtenerCineMayorRecaudacion();

    String obtenerPeliculaMasVendida();

    String obtenerMetodoMasUsado();

    ArrayList<String> obtenerRecaudacionPorCiudad();
}
