package factory;

import dominio.Cine;
import dominio.CineA;
import dominio.CineB;
import dominio.CineC;
import dominio.CineD;

/**
 * Patrón Factory: único lugar donde se crean los cines.
 * Recibe la línea del archivo ya separada por ";".
 */
public class CineFactory {

    private CineFactory() {
    }

    public static Cine crear(String[] partes, String ciudad) {
        String tipo = partes[0];
        String nombre = partes[1];
        int salas = Integer.parseInt(partes[2]);

        switch (tipo) {
            case "CineA":
                return new CineA(nombre, ciudad, salas, esSi(partes[3]));
            case "CineB":
                return new CineB(nombre, ciudad, salas, Integer.parseInt(partes[3]));
            case "CineC":
                return new CineC(nombre, ciudad, salas, Integer.parseInt(partes[3]));
            case "CineD":
                return new CineD(nombre, ciudad, salas, Integer.parseInt(partes[3]), esSi(partes[4]));
            default:
                return null;
        }
    }

    private static boolean esSi(String valor) {
        return valor.trim().equalsIgnoreCase("si");
    }
}
