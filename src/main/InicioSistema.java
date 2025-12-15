package main;

import diagnosticoansiedad.FormularioSintomas;
import ClasificacionAnsiedad.DiagnosticoAnsiedad;
import Reporte.InterfazVisualizacion;
import recomendaciones.RecomendacionesBasicas;

import javax.swing.*;
import java.awt.*;

public class InicioSistema extends JFrame {

    public InicioSistema() {

        setTitle("Sistema de Diagnóstico de Ansiedad");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== TÍTULO =====
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(79, 129, 189));

        JLabel titulo = new JLabel("🧠 Sistema de Diagnóstico de Trastornos de Ansiedad");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(Color.WHITE);

        panelTitulo.add(titulo);
        add(panelTitulo, BorderLayout.NORTH);

        // ===== BOTONES =====
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 15, 15));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
        panelBotones.setBackground(new Color(230, 240, 255));

        JButton btnRegistro = new JButton(" Registro de Síntomas ");
        JButton btnClasificacion = new JButton(" Clasificación de Ansiedad ");
        JButton btnRecomendaciones = new JButton(" Recomendaciones ");
        JButton btnReportes = new JButton(" Reportes del Paciente ");

        JButton[] botones = {btnRegistro, btnClasificacion, btnRecomendaciones, btnReportes};

        for (JButton b : botones) {
            b.setFont(new Font("Segoe UI", Font.BOLD, 14));
            b.setBackground(new Color(204, 229, 255));
            b.setFocusPainted(false);
            panelBotones.add(b);
        }

        // ===== EVENTOS =====

        // Registro de síntomas
        btnRegistro.addActionListener(e -> {
            new FormularioSintomas().setVisible(true);
            dispose();
        });

        // Clasificación / Diagnóstico automático
        btnClasificacion.addActionListener(e -> {
            new DiagnosticoAnsiedad().setVisible(true);
            dispose();
        });

        // ✅ RECOMENDACIONES (CORRECTO)
        btnRecomendaciones.addActionListener(e -> {
            RecomendacionesBasicas.mostrar();
        });
        btnReportes.addActionListener(e -> {
    new InterfazVisualizacion().setVisible(true);
    dispose();
});


        btnReportes.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Módulo en desarrollo")
        );

        add(panelBotones, BorderLayout.CENTER);

        // ===== PIE =====
        JPanel panelPie = new JPanel();
        panelPie.setBackground(new Color(79, 129, 189));
        JLabel pie = new JLabel("Desarrollado por: YERALDI ZAFRA Y ESTEPHANI HERAS");
        pie.setForeground(Color.WHITE);
        panelPie.add(pie);
        add(panelPie, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InicioSistema().setVisible(true));
    }
}
