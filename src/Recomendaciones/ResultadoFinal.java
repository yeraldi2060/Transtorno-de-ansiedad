package recomendaciones;

import ClasificacionAnsiedad.DiagnosticoAnsiedad;
import main.InicioSistema;

import javax.swing.*;
import java.awt.*;

public class ResultadoFinal extends JFrame {

    public ResultadoFinal() {

        setTitle("Resultado Final y Recomendaciones");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String diagnostico = DiagnosticoAnsiedad.obtenerDiagnosticoFinal();

        if (diagnostico == null || diagnostico.isEmpty()) {
            diagnostico = "No se realizó diagnóstico";
        }

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        area.setMargin(new Insets(15, 15, 15, 15));

        area.setText(
                "🧠 DIAGNÓSTICO CLÍNICO\n"
                        + "-----------------------------\n"
                        + diagnostico
                        + "\n\n💡 RECOMENDACIONES\n"
                        + "-----------------------------\n"
                        + obtenerRecomendaciones(diagnostico)
        );

        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton btnVolver = new JButton("Volver al Inicio");
        btnVolver.addActionListener(e -> {
            new InicioSistema().setVisible(true);
            dispose();
        });

        JPanel panel = new JPanel();
        panel.add(btnVolver);
        add(panel, BorderLayout.SOUTH);
    }

    private String obtenerRecomendaciones(String d) {
        switch (d) {

            case "Trastorno de Pánico":
                return """
                        • Técnicas de respiración profunda
                        • Evitar estimulantes como cafeína
                        • Educación sobre ataques de pánico
                        • Acompañamiento psicológico
                        """;

            case "Trastorno de Ansiedad Generalizada":
                return """
                        • Rutinas organizadas
                        • Ejercicio físico regular
                        • Técnicas de relajación
                        • Apoyo profesional
                        """;

            case "Sin trastorno de ansiedad":
                return """
                        • Mantener hábitos saludables
                        • Autocuidado emocional
                        """;

            default:
                return "No hay recomendaciones disponibles.";
        }
    }
}
