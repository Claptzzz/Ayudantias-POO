package dominio;

import java.util.ArrayList;

public class Ciudad {

    private String nombre;
    private ArrayList<Cine> cines;

    public Ciudad(String nombre) {
        this.nombre = nombre;
        this.cines = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Cine> getCines() {
        return cines;
    }

    public void agregarCine(Cine cine) {
        cines.add(cine);
    }
}
