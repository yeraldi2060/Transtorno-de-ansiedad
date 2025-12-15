package recomendaciones;

import ClasificacionAnsiedad.DiagnosticoAnsiedad;
import javax.swing.*;

public class RecomendacionesBasicas {

    public static void mostrar() {

        String diagnostico = DiagnosticoAnsiedad.obtenerDiagnosticoFinal();
        String mensaje;

        switch (diagnostico) {

            case "Trastorno de Pánico":
                mensaje = """
                DIAGNÓSTICO: Trastorno de Pánico
                ------------------------------
                RECOMENDACIONES:
                • Técnicas de respiración controlada
                • Evitar cafeína y estimulantes
                • Terapia cognitivo-conductual
                • Seguimiento psicológico
                """;
                break;

            case "Trastorno de Ansiedad Generalizada":
                mensaje = """
                DIAGNÓSTICO: Trastorno de Ansiedad Generalizada
                -----------------------------------------------
                RECOMENDACIONES:
                • Organización de rutinas
                • Técnicas de relajación
                • Actividad física regular
                • Apoyo profesional
                """;
                break;

            case "Sin trastorno de ansiedad":
                mensaje = """
                DIAGNÓSTICO: Sin trastorno de ansiedad
                --------------------------------------
                RECOMENDACIONES:
                • Mantener hábitos saludables
                • Control del estrés
                • Buen descanso
                """;
                break;

            default:
                mensaje = "No hay diagnóstico registrado.";
        }

        // 🔹 Mostrar mensaje con OK
        JOptionPane.showMessageDialog(
                null,
                mensaje,
                "Recomendaciones según diagnóstico",
                JOptionPane.INFORMATION_MESSAGE
        );

        // 🔹 Al dar OK → abrir ResultadoFinal
        new ResultadoFinal().setVisible(true);
    }
}
