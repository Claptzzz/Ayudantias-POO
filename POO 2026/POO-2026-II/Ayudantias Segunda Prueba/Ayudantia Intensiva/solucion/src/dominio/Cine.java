package dominio;

import visitor.Visitor;

/**
 * Clase padre de todos los cines. Guarda lo que todos tienen en común.
 */
public abstract class Cine {

    private String nombre;
    private String ciudad;
    private int salas;

    public Cine(String nombre, String ciudad, int salas) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.salas = salas;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getSalas() {
        return salas;
    }

    /** Tipo tal como aparece en los archivos: "CineA", "CineB"... */
    public abstract String getTipo();

    /** Nombre comercial del tipo: "Tradicional", "3D"... */
    public abstract String getNombreComercial();

    /** Atributos propios en una línea, para los listados. */
    public abstract String getAtributosPropios();

    /** Patrón Visitor: cada subclase llama al visitar(...) que le corresponde. */
    public abstract int aceptar(Visitor visitor);

    @Override
    public String toString() {
        return "Nombre: " + nombre
                + "\nCiudad: " + ciudad
                + "\nTipo: " + getNombreComercial() + " (" + getTipo() + ")"
                + "\nSalas: " + salas;
    }
}
