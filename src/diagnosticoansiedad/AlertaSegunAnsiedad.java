package diagnosticoansiedad;

import javax.swing.*;

public class AlertaSegunAnsiedad {

    public static void mostrar(String nivel) {
        String mensaje;
        int tipoIcono;

        // Normalizamos el texto por si viene con espacios o mayúsculas
        String n = nivel.trim().toLowerCase();

        switch (n) {

            case "ansiedad mínima":
                mensaje = "No se requiere intervención.\nMantener hábitos saludables.";
                tipoIcono = JOptionPane.INFORMATION_MESSAGE;
                break;

            case "ansiedad leve":
                mensaje = "Aplicar técnicas de relajación y seguimiento.";
                tipoIcono = JOptionPane.INFORMATION_MESSAGE;
                break;

            case "ansiedad moderada":
                mensaje = "Se recomienda consultar con un profesional de salud mental.";
                tipoIcono = JOptionPane.WARNING_MESSAGE;
                break;

            case "ansiedad grave":
                mensaje = "ALERTA: Acudir urgentemente a un especialista.";
                tipoIcono = JOptionPane.ERROR_MESSAGE;
                break;

            default:
                mensaje = "Nivel de ansiedad no reconocido.\nRecarga el diagnóstico.";
                tipoIcono = JOptionPane.INFORMATION_MESSAGE;
        }

        // Muestra alerta según el nivel recibido
        JOptionPane.showMessageDialog(
                null,
                mensaje,
                "Resultado del Diagnóstico",
                tipoIcono
        );

        // Si quieres que NO cambie automáticamente de ventana, avísame
        new main.InicioSistema().setVisible(true);
    }
}
