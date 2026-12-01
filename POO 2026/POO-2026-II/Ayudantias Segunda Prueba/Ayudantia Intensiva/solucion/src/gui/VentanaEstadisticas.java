package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import sistema.Sistema;
import util.Formato;

/**
 * Ventana de estadísticas. Es parte del "front": no calcula nada,
 * solo le pide los datos al Sistema y los muestra.
 */
public class VentanaEstadisticas extends JFrame {

    public VentanaEstadisticas(Sistema sistema) {
        setTitle("Estadísticas Cinemartín");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);   // cierra solo la ventana

        // Panel principal: título arriba, datos al centro, botón abajo
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitulo = new JLabel("Estadísticas Cinemartín");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Datos generales en una grilla de 2 columnas: nombre | valor
        JPanel panelDatos = new JPanel(new GridLayout(0, 2, 10, 6));
        panelDatos.add(new JLabel("Boletos vendidos:"));
        panelDatos.add(new JLabel(String.valueOf(sistema.obtenerTotalBoletos())));
        panelDatos.add(new JLabel("Total recaudado:"));
        panelDatos.add(new JLabel(Formato.dinero(sistema.obtenerTotalRecaudado())));
        panelDatos.add(new JLabel("Cine con mayor recaudación:"));
        panelDatos.add(new JLabel(sistema.obtenerCineMayorRecaudacion()));
        panelDatos.add(new JLabel("Película más vendida:"));
        panelDatos.add(new JLabel(sistema.obtenerPeliculaMasVendida()));
        panelDatos.add(new JLabel("Método de pago más usado:"));
        panelDatos.add(new JLabel(sistema.obtenerMetodoMasUsado()));

        // Recaudación por ciudad, también en grilla
        JPanel panelCiudades = new JPanel(new GridLayout(0, 2, 10, 6));
        panelCiudades.setBorder(BorderFactory.createTitledBorder("Recaudación por ciudad"));
        ArrayList<String> lineas = sistema.obtenerRecaudacionPorCiudad();
        for (String linea : lineas) {
            panelCiudades.add(new JLabel(linea));
        }

        JPanel panelCentro = new JPanel(new BorderLayout(10, 14));
        panelCentro.add(panelDatos, BorderLayout.NORTH);
        panelCentro.add(panelCiudades, BorderLayout.CENTER);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        JPanel panelBoton = new JPanel();   // FlowLayout centra el botón
        panelBoton.add(btnCerrar);
        panelPrincipal.add(panelBoton, BorderLayout.SOUTH);

        add(panelPrincipal);
        pack();                         // ajusta el tamaño al contenido
        setLocationRelativeTo(null);    // centra la ventana en la pantalla
        setVisible(true);
    }
}
