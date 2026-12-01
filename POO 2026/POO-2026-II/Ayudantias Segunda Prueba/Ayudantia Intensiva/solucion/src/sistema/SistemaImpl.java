package sistema;

import java.util.ArrayList;

import dominio.Cine;
import dominio.Ciudad;
import dominio.Pelicula;
import dominio.Venta;
import factory.CineFactory;
import strategy.Credito;
import strategy.Debito;
import strategy.Efectivo;
import strategy.MetodoPago;
import util.Formato;
import visitor.Visitor;
import visitor.VisitorTarifa;

/**
 * Toda la lógica de Cinemartín. Patrón Singleton.
 * No usa Scanner ni System.out: recibe datos y retorna resultados.
 */
public class SistemaImpl implements Sistema {

    private static SistemaImpl instancia;

    private ArrayList<Ciudad> ciudades;
    private ArrayList<Pelicula> peliculas;
    private ArrayList<Venta> ventas;
    private ArrayList<MetodoPago> metodosPago;
    private Visitor visitorTarifa;

    private SistemaImpl() {
        ciudades = new ArrayList<>();
        peliculas = new ArrayList<>();
        ventas = new ArrayList<>();
        visitorTarifa = new VisitorTarifa();

        metodosPago = new ArrayList<>();
        metodosPago.add(new Efectivo());
        metodosPago.add(new Debito());
        metodosPago.add(new Credito());
    }

    public static SistemaImpl getInstancia() {
        if (instancia == null) {
            instancia = new SistemaImpl();
        }
        return instancia;
    }

    // =====================================================================
    // Carga de archivos
    // =====================================================================

    @Override
    public void agregarCiudad(String nombre) {
        if (buscarCiudad(nombre) == null) {
            ciudades.add(new Ciudad(nombre));
        }
    }

    @Override
    public void agregarCine(String nombreCiudad, String[] partes) {
        Ciudad ciudad = buscarCiudad(nombreCiudad);
        Cine cine = CineFactory.crear(partes, nombreCiudad);
        if (ciudad != null && cine != null) {
            ciudad.agregarCine(cine);
        }
    }

    @Override
    public void agregarPelicula(String tipoCine, String[] partes) {
        String titulo = partes[0];
        int duracion = Integer.parseInt(partes[1]);
        String clasificacion = partes[2];
        peliculas.add(new Pelicula(titulo, duracion, clasificacion, tipoCine));
    }

    @Override
    public boolean registrarVenta(String nombreCine, String tituloPelicula, int cantidad, String nombreMetodo) {
        Cine cine = buscarCine(nombreCine);
        Pelicula pelicula = buscarPelicula(tituloPelicula);
        MetodoPago metodo = buscarMetodoPago(nombreMetodo);

        if (cine == null || pelicula == null || metodo == null || cantidad <= 0) {
            return false;
        }
        if (!pelicula.getTipoCine().equals(cine.getTipo())) {
            return false;   // la película no está en la cartelera de ese cine
        }

        int totalBruto = cine.aceptar(visitorTarifa) * cantidad;   // Visitor
        int totalFinal = metodo.aplicarDescuento(totalBruto);       // Strategy
        ventas.add(new Venta(cine, pelicula, cantidad, metodo, totalBruto, totalFinal));
        return true;
    }

    // =====================================================================
    // 1) Ver cines
    // =====================================================================

    @Override
    public String obtenerTodosLosCines() {
        String texto = "";
        for (Ciudad ciudad : ciudades) {
            texto += listarCinesDeCiudad(ciudad);
        }
        return texto;
    }

    @Override
    public String obtenerCinesDeCiudad(String nombreCiudad) {
        Ciudad ciudad = buscarCiudad(nombreCiudad);
        if (ciudad == null) {
            return null;
        }
        return listarCinesDeCiudad(ciudad);
    }

    @Override
    public String obtenerFichaCine(String nombreCine) {
        Cine cine = buscarCine(nombreCine);
        if (cine == null) {
            return null;
        }
        return cine.toString() + "\nPrecio por boleto: " + Formato.dinero(cine.aceptar(visitorTarifa));
    }

    // =====================================================================
    // 2) Ver cartelera
    // =====================================================================

    @Override
    public String obtenerCarteleraCompleta() {
        String texto = "";
        String tipoActual = "";
        for (Pelicula pelicula : peliculas) {
            if (!pelicula.getTipoCine().equals(tipoActual)) {
                tipoActual = pelicula.getTipoCine();
                texto += "[" + tipoActual + nombreComercialDeTipo(tipoActual) + "]\n";
            }
            texto += "  - " + pelicula + "\n";
        }
        return texto;
    }

    @Override
    public String obtenerCarteleraDeCine(String nombreCine) {
        Cine cine = buscarCine(nombreCine);
        if (cine == null) {
            return null;
        }
        String texto = "Cartelera de " + cine.getNombre() + " (" + cine.getNombreComercial() + "):\n";
        int numero = 1;
        for (Pelicula pelicula : peliculasDeTipo(cine.getTipo())) {
            texto += numero + ") " + pelicula + "\n";
            numero++;
        }
        return texto;
    }

    // =====================================================================
    // 3) Ver ventas
    // =====================================================================

    @Override
    public String obtenerVentas() {
        if (ventas.isEmpty()) {
            return "No hay ventas registradas.\n";
        }
        String texto = "";
        for (int i = 0; i < ventas.size(); i++) {
            texto += "#" + (i + 1) + " | " + ventas.get(i) + "\n";
        }
        return texto;
    }

    // =====================================================================
    // 4) Comprar boleto
    // =====================================================================

    @Override
    public ArrayList<String> obtenerNombresCiudades() {
        ArrayList<String> nombres = new ArrayList<>();
        for (Ciudad ciudad : ciudades) {
            nombres.add(ciudad.getNombre());
        }
        return nombres;
    }

    @Override
    public ArrayList<String> obtenerNombresCinesDeCiudad(String nombreCiudad) {
        ArrayList<String> nombres = new ArrayList<>();
        Ciudad ciudad = buscarCiudad(nombreCiudad);
        if (ciudad != null) {
            for (Cine cine : ciudad.getCines()) {
                nombres.add(cine.getNombre());
            }
        }
        return nombres;
    }

    @Override
    public String obtenerResumenCine(String nombreCine) {
        Cine cine = buscarCine(nombreCine);
        if (cine == null) {
            return null;
        }
        return cine.getNombre() + " (" + cine.getNombreComercial() + ") - "
                + Formato.dinero(cine.aceptar(visitorTarifa));
    }

    @Override
    public ArrayList<String> obtenerTitulosCartelera(String nombreCine) {
        ArrayList<String> titulos = new ArrayList<>();
        Cine cine = buscarCine(nombreCine);
        if (cine != null) {
            for (Pelicula pelicula : peliculasDeTipo(cine.getTipo())) {
                titulos.add(pelicula.getTitulo());
            }
        }
        return titulos;
    }

    @Override
    public String obtenerResumenPelicula(String titulo) {
        Pelicula pelicula = buscarPelicula(titulo);
        if (pelicula == null) {
            return null;
        }
        return pelicula.getTitulo() + " (" + pelicula.getDuracion() + " min, " + pelicula.getClasificacion() + ")";
    }

    @Override
    public ArrayList<String> obtenerNombresMetodosPago() {
        ArrayList<String> nombres = new ArrayList<>();
        for (MetodoPago metodo : metodosPago) {
            nombres.add(metodo.getNombre());
        }
        return nombres;
    }

    @Override
    public String obtenerResumenMetodoPago(String nombre) {
        MetodoPago metodo = buscarMetodoPago(nombre);
        if (metodo == null) {
            return null;
        }
        return metodo.getNombre() + " (" + metodo.getPorcentajeDescuento() + "%)";
    }

    @Override
    public String obtenerResumenCompra(String nombreCine, String tituloPelicula, int cantidad, String nombreMetodo) {
        Cine cine = buscarCine(nombreCine);
        MetodoPago metodo = buscarMetodoPago(nombreMetodo);
        if (cine == null || metodo == null) {
            return null;
        }

        int precioUnitario = cine.aceptar(visitorTarifa);   // Visitor
        int totalBruto = precioUnitario * cantidad;
        int totalFinal = metodo.aplicarDescuento(totalBruto); // Strategy
        int descuento = totalBruto - totalFinal;

        return "==== Resumen ====\n"
                + "Cine: " + cine.getNombre() + " (" + cine.getCiudad() + ")\n"
                + "Película: " + tituloPelicula + "\n"
                + "Boletos: " + cantidad + " x " + Formato.dinero(precioUnitario)
                + " = " + Formato.dinero(totalBruto) + "\n"
                + "Descuento " + metodo.getNombre() + " (" + metodo.getPorcentajeDescuento() + "%): -"
                + Formato.dinero(descuento) + "\n"
                + "Total a pagar: " + Formato.dinero(totalFinal);
    }

    // =====================================================================
    // 5) Estadísticas
    // =====================================================================

    @Override
    public int obtenerTotalBoletos() {
        int total = 0;
        for (Venta venta : ventas) {
            total += venta.getCantidad();
        }
        return total;
    }

    @Override
    public int obtenerTotalRecaudado() {
        int total = 0;
        for (Venta venta : ventas) {
            total += venta.getTotalFinal();
        }
        return total;
    }

    @Override
    public String obtenerCineMayorRecaudacion() {
        Cine mejor = null;
        int mayor = 0;
        for (Ciudad ciudad : ciudades) {
            for (Cine cine : ciudad.getCines()) {
                int recaudado = 0;
                for (Venta venta : ventas) {
                    if (venta.getCine() == cine) {
                        recaudado += venta.getTotalFinal();
                    }
                }
                if (recaudado > mayor) {
                    mayor = recaudado;
                    mejor = cine;
                }
            }
        }
        if (mejor == null) {
            return "Sin ventas";
        }
        return mejor.getNombre() + " (" + Formato.dinero(mayor) + ")";
    }

    @Override
    public String obtenerPeliculaMasVendida() {
        Pelicula mejor = null;
        int mayor = 0;
        for (Pelicula pelicula : peliculas) {
            int boletos = 0;
            for (Venta venta : ventas) {
                if (venta.getPelicula() == pelicula) {
                    boletos += venta.getCantidad();
                }
            }
            if (boletos > mayor) {
                mayor = boletos;
                mejor = pelicula;
            }
        }
        if (mejor == null) {
            return "Sin ventas";
        }
        return mejor.getTitulo() + " (" + mayor + " boletos)";
    }

    @Override
    public String obtenerMetodoMasUsado() {
        MetodoPago mejor = null;
        int mayor = 0;
        for (MetodoPago metodo : metodosPago) {
            int boletos = 0;
            for (Venta venta : ventas) {
                if (venta.getMetodoPago() == metodo) {
                    boletos += venta.getCantidad();
                }
            }
            if (boletos > mayor) {
                mayor = boletos;
                mejor = metodo;
            }
        }
        if (mejor == null) {
            return "Sin ventas";
        }
        return mejor.getNombre() + " (" + mayor + " boletos)";
    }

    @Override
    public ArrayList<String> obtenerRecaudacionPorCiudad() {
        ArrayList<String> lineas = new ArrayList<>();
        for (Ciudad ciudad : ciudades) {
            int recaudado = 0;
            for (Venta venta : ventas) {
                if (venta.getCine().getCiudad().equals(ciudad.getNombre())) {
                    recaudado += venta.getTotalFinal();
                }
            }
            lineas.add(ciudad.getNombre() + ": " + Formato.dinero(recaudado));
        }
        return lineas;
    }

    // =====================================================================
    // Métodos auxiliares privados
    // =====================================================================

    private Ciudad buscarCiudad(String nombre) {
        for (Ciudad ciudad : ciudades) {
            if (ciudad.getNombre().equalsIgnoreCase(nombre.trim())) {
                return ciudad;
            }
        }
        return null;
    }

    private Cine buscarCine(String nombre) {
        for (Ciudad ciudad : ciudades) {
            for (Cine cine : ciudad.getCines()) {
                if (cine.getNombre().equalsIgnoreCase(nombre.trim())) {
                    return cine;
                }
            }
        }
        return null;
    }

    private Pelicula buscarPelicula(String titulo) {
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getTitulo().equalsIgnoreCase(titulo.trim())) {
                return pelicula;
            }
        }
        return null;
    }

    private MetodoPago buscarMetodoPago(String nombre) {
        for (MetodoPago metodo : metodosPago) {
            if (metodo.getNombre().equalsIgnoreCase(nombre.trim())) {
                return metodo;
            }
        }
        return null;
    }

    /** Filtra por tipo, aquí sí se usa getTipo(), porque no se calcula ningún precio. */
    private ArrayList<Pelicula> peliculasDeTipo(String tipo) {
        ArrayList<Pelicula> resultado = new ArrayList<>();
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getTipoCine().equals(tipo)) {
                resultado.add(pelicula);
            }
        }
        return resultado;
    }

    /** Busca algún cine de ese tipo para obtener su nombre comercial. */
    private String nombreComercialDeTipo(String tipo) {
        for (Ciudad ciudad : ciudades) {
            for (Cine cine : ciudad.getCines()) {
                if (cine.getTipo().equals(tipo)) {
                    return " - " + cine.getNombreComercial();
                }
            }
        }
        return "";
    }

    private String listarCinesDeCiudad(Ciudad ciudad) {
        String texto = "[" + ciudad.getNombre() + "]\n";
        for (Cine cine : ciudad.getCines()) {
            texto += "  - " + cine.getNombre()
                    + " | " + cine.getNombreComercial()
                    + " | " + cine.getSalas() + " salas"
                    + " | " + cine.getAtributosPropios()
                    + " | " + Formato.dinero(cine.aceptar(visitorTarifa)) + " por boleto\n";
        }
        return texto;
    }
}
