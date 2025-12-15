package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PantallaBienvenida extends JFrame {

    public PantallaBienvenida() {
        // Configuración de la ventana
        setTitle("TRANSTORNO DE ANSIEDAD");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel principal con color de fondo
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setBackground(new Color(230, 240, 255));
        panelPrincipal.setLayout(new BorderLayout());

        // Etiqueta del título
        JLabel titulo = new JLabel("TRANSTORNO DE ANSIEDAD", SwingConstants.CENTER);
        System.out.println("main.PantallaBienvenida.<init>()");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(new Color(50, 70, 130));
        titulo.setBorder(BorderFactory.createEmptyBorder(50, 0, 20, 0));
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        
        
        
        // Panel inferior con los botones
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(230, 240, 255));
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));

        JButton btnIniciar = new JButton("🚀 Iniciar");
        JButton btnCerrar = new JButton("❌ Cerrar");

        btnIniciar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 16));

        btnIniciar.setBackground(new Color(153, 204, 255));
        btnCerrar.setBackground(new Color(255, 153, 153));

        btnIniciar.setFocusPainted(false);
        btnCerrar.setFocusPainted(false);

        panelBotones.add(btnIniciar);
        panelBotones.add(btnCerrar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // Evento del botón Iniciar
        btnIniciar.addActionListener((ActionEvent e) -> {
            new InicioSistema().setVisible(true); // Abre la ventana principal
            this.dispose(); // Cierra la pantalla de bienvenida
        });

        // Evento del botón Cerrar
        btnCerrar.addActionListener((ActionEvent e) -> {
            System.exit(0); // Cierra toda la aplicación
        });

        add(panelPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PantallaBienvenida().setVisible(true);
        });
    }
}
