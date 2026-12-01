package logica;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import gui.VentanaEstadisticas;
import sistema.Sistema;
import sistema.SistemaImpl;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Sistema sistema = SistemaImpl.getInstancia();

        leerCines(sistema);
        leerCartelera(sistema);
        leerVentas(sistema);

        int opcion;
        do {
            System.out.println();
            System.out.println("==== Bienvenido a Cinemartín ====");
            System.out.println();
            System.out.println("¿Qué deseas hacer?");
            System.out.println("1) Ver cines");
            System.out.println("2) Ver cartelera");
            System.out.println("3) Ver ventas");
            System.out.println("4) Comprar boleto");
            System.out.println("5) Ver estadísticas");
            System.out.println("6) Salir");
            opcion = leerEntero("Ingrese opción: ", 1, 6);

            switch (opcion) {
                case 1:
                    menuVerCines(sistema);
                    break;
                case 2:
                    menuVerCartelera(sistema);
                    break;
                case 3:
                    System.out.println("\n--- Ventas ---");
                    System.out.print(sistema.obtenerVentas());
                    break;
                case 4:
                    comprarBoleto(sistema);
                    break;
                case 5:
                    new VentanaEstadisticas(sistema);
                    System.out.println("Se abrió la ventana de estadísticas.");
                    break;
                case 6:
                    System.out.println("¡Gracias por usar Cinemartín! Nos vemos en la próxima función.");
                    break;
            }
        } while (opcion != 6);

        System.exit(0);   // cierra también cualquier ventana que haya quedado abierta
    }

    // =====================================================================
    // Lectura de archivos
    // =====================================================================

    private static void leerCines(Sistema sistema) {
        try (Scanner arch = new Scanner(new File("cines.txt"))) {
            while (arch.hasNextLine()) {
                String linea = arch.nextLine().trim();
                if (linea.isEmpty()) {
                    continue;
                }
                String[] cabecera = linea.split(";");
                String ciudad = cabecera[0];
                int cantidad = Integer.parseInt(cabecera[1]);
                sistema.agregarCiudad(ciudad);

                for (int i = 0; i < cantidad; i++) {
                    String[] partes = arch.nextLine().trim().split(";");
                    sistema.agregarCine(ciudad, partes);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo cines.txt");
        }
    }

    private static void leerCartelera(Sistema sistema) {
        try (Scanner arch = new Scanner(new File("cartelera.txt"))) {
            while (arch.hasNextLine()) {
                String linea = arch.nextLine().trim();
                if (linea.isEmpty()) {
                    continue;
                }
                String[] cabecera = linea.split(";");
                String tipoCine = cabecera[0];
                int cantidad = Integer.parseInt(cabecera[1]);

                for (int i = 0; i < cantidad; i++) {
                    String[] partes = arch.nextLine().trim().split(";");
                    sistema.agregarPelicula(tipoCine, partes);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo cartelera.txt");
        }
    }

    private static void leerVentas(Sistema sistema) {
        try (Scanner arch = new Scanner(new File("ventas.txt"))) {
            while (arch.hasNextLine()) {
                String linea = arch.nextLine().trim();
                if (linea.isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                boolean ok = sistema.registrarVenta(partes[0], partes[1], Integer.parseInt(partes[2]), partes[3]);
                if (!ok) {
                    System.out.println("Venta inválida en ventas.txt, se omite: " + linea);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo ventas.txt");
        }
    }

    // =====================================================================
    // 1) Ver cines
    // =====================================================================

    private static void menuVerCines(Sistema sistema) {
        int opcion;
        do {
            System.out.println("\n--- Ver cines ---");
            System.out.println("1) Todos");
            System.out.println("2) Por ciudad");
            System.out.println("3) Cine específico");
            System.out.println("4) Volver");
            opcion = leerEntero("Ingrese opción: ", 1, 4);

            switch (opcion) {
                case 1:
                    System.out.println();
                    System.out.print(sistema.obtenerTodosLosCines());
                    break;
                case 2: {
                    String ciudad = leerTexto("Ingrese el nombre de la ciudad: ");
                    String resultado = sistema.obtenerCinesDeCiudad(ciudad);
                    System.out.println();
                    System.out.print(resultado != null ? resultado : "No existe la ciudad " + ciudad + ".\n");
                    break;
                }
                case 3: {
                    String cine = leerTexto("Ingrese el nombre del cine: ");
                    String resultado = sistema.obtenerFichaCine(cine);
                    System.out.println();
                    System.out.println(resultado != null ? resultado : "No existe el cine " + cine + ".");
                    break;
                }
            }
        } while (opcion != 4);
    }

    // =====================================================================
    // 2) Ver cartelera
    // =====================================================================

    private static void menuVerCartelera(Sistema sistema) {
        int opcion;
        do {
            System.out.println("\n--- Ver cartelera ---");
            System.out.println("1) Cartelera completa");
            System.out.println("2) Cartelera de un cine");
            System.out.println("3) Volver");
            opcion = leerEntero("Ingrese opción: ", 1, 3);

            switch (opcion) {
                case 1:
                    System.out.println();
                    System.out.print(sistema.obtenerCarteleraCompleta());
                    break;
                case 2: {
                    String cine = leerTexto("Ingrese el nombre del cine: ");
                    String resultado = sistema.obtenerCarteleraDeCine(cine);
                    System.out.println();
                    System.out.print(resultado != null ? resultado : "No existe el cine " + cine + ".\n");
                    break;
                }
            }
        } while (opcion != 3);
    }

    // =====================================================================
    // 4) Comprar boleto
    // =====================================================================

    private static void comprarBoleto(Sistema sistema) {
        System.out.println("\n--- Comprar boleto ---");

        // Ciudad
        ArrayList<String> ciudades = sistema.obtenerNombresCiudades();
        System.out.println("Ciudades disponibles:");
        for (int i = 0; i < ciudades.size(); i++) {
            System.out.println((i + 1) + ") " + ciudades.get(i));
        }
        String ciudad = ciudades.get(leerEntero("Seleccione ciudad: ", 1, ciudades.size()) - 1);

        // Cine
        ArrayList<String> cines = sistema.obtenerNombresCinesDeCiudad(ciudad);
        if (cines.isEmpty()) {
            System.out.println("Esta ciudad no tiene cines registrados.");
            return;
        }
        System.out.println("\nCines en " + ciudad + ":");
        for (int i = 0; i < cines.size(); i++) {
            System.out.println((i + 1) + ") " + sistema.obtenerResumenCine(cines.get(i)));
        }
        String cine = cines.get(leerEntero("Seleccione cine: ", 1, cines.size()) - 1);

        // Película
        ArrayList<String> titulos = sistema.obtenerTitulosCartelera(cine);
        if (titulos.isEmpty()) {
            System.out.println("Este cine no tiene películas en cartelera.");
            return;
        }
        System.out.println("\nCartelera de " + cine + ":");
        for (int i = 0; i < titulos.size(); i++) {
            System.out.println((i + 1) + ") " + sistema.obtenerResumenPelicula(titulos.get(i)));
        }
        String pelicula = titulos.get(leerEntero("Seleccione película: ", 1, titulos.size()) - 1);

        // Cantidad
        System.out.println();
        int cantidad = leerEntero("Cantidad de boletos: ", 1, Integer.MAX_VALUE);

        // Método de pago
        ArrayList<String> metodos = sistema.obtenerNombresMetodosPago();
        System.out.println("\nMétodos de pago:");
        for (int i = 0; i < metodos.size(); i++) {
            System.out.println((i + 1) + ") " + sistema.obtenerResumenMetodoPago(metodos.get(i)));
        }
        String metodo = metodos.get(leerEntero("Seleccione método de pago: ", 1, metodos.size()) - 1);

        // Resumen y confirmación
        System.out.println();
        System.out.println(sistema.obtenerResumenCompra(cine, pelicula, cantidad, metodo));
        System.out.println();

        String respuesta;
        do {
            respuesta = leerTexto("¿Confirmar compra? (s/n): ").toLowerCase();
        } while (!respuesta.equals("s") && !respuesta.equals("n"));

        if (respuesta.equals("s")) {
            sistema.registrarVenta(cine, pelicula, cantidad, metodo);
            System.out.println("¡Compra realizada con éxito!");
        } else {
            System.out.println("Compra cancelada.");
        }
    }

    // =====================================================================
    // Lectura segura desde teclado
    // =====================================================================

    /** Pide un número entre min y max; si no es válido, vuelve a preguntar. */
    private static int leerEntero(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = Integer.parseInt(sc.nextLine().trim());
                if (valor >= min && valor <= max) {
                    return valor;
                }
                if (max == Integer.MAX_VALUE) {
                    System.out.println("Debe ser un número mayor o igual a " + min + ".");
                } else {
                    System.out.println("Debe ser un número entre " + min + " y " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número.");
            }
        }
    }

    /** Pide un texto no vacío. */
    private static String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }
}
