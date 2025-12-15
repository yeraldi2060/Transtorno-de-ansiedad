package Reporte;

import diagnosticoansiedad.FormularioSintomas;
import ClasificacionAnsiedad.DiagnosticoAnsiedad;

import javax.swing.*;
import java.awt.*;

public class InterfazVisualizacion extends JFrame {

    public InterfazVisualizacion() {

        setTitle("Reporte Completo del Paciente");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== ÁREA DE TEXTO =====
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setMargin(new Insets(15, 15, 15, 15));

        String diagnostico = DiagnosticoAnsiedad.obtenerDiagnosticoFinal();

        area.setText(
                "📄 REPORTE DEL PACIENTE\n"
              + "=============================\n\n"

              + "👤 DATOS PERSONALES\n"
              + "-----------------------------\n"
              + "Nombre: " + FormularioSintomas.gNombre + "\n"
              + "Edad: " + FormularioSintomas.gEdad + "\n"
              + "Sexo: " + FormularioSintomas.gSexo + "\n\n"

              + "🩺 SÍNTOMAS REGISTRADOS\n"
              + "-----------------------------\n"
              + FormularioSintomas.gSintomas + "\n\n"

              + "🧠 DIAGNÓSTICO CLÍNICO\n"
              + "-----------------------------\n"
              + diagnostico + "\n\n"

              + "💡 RECOMENDACIONES\n"
              + "-----------------------------\n"
              + obtenerRecomendaciones(diagnostico)
        );

        add(new JScrollPane(area), BorderLayout.CENTER);

        // ===== BOTÓN =====
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());

        JPanel panel = new JPanel();
        panel.add(btnCerrar);
        add(panel, BorderLayout.SOUTH);
    }

    private String obtenerRecomendaciones(String d) {

        switch (d) {

            case "Trastorno de Pánico":
                return """
                        • Técnicas de respiración profunda
                        • Evitar cafeína y estimulantes
                        • Terapia cognitivo-conductual
                        • Seguimiento psicológico
                        """;

            case "Trastorno de Ansiedad Generalizada":
                return """
                        • Organización de rutinas
                        • Técnicas de relajación
                        • Actividad física regular
                        • Apoyo profesional
                        """;

            case "Sin trastorno de ansiedad":
                return """
                        • Mantener hábitos saludables
                        • Manejo del estrés
                        • Buen descanso
                        """;

            default:
                return "No hay recomendaciones disponibles.";
        }
    }
}
