package dominio;

public class Pelicula {

    private String titulo;
    private int duracion;
    private String clasificacion;
    private String tipoCine;

    public Pelicula(String titulo, int duracion, String clasificacion, String tipoCine) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.clasificacion = clasificacion;
        this.tipoCine = tipoCine;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public String getTipoCine() {
        return tipoCine;
    }

    @Override
    public String toString() {
        return titulo + " | " + duracion + " min | " + clasificacion;
    }
}
