package ClasificacionAnsiedad;

import main.InicioSistema;
import javax.swing.*;
import java.awt.*;

public class DiagnosticoAnsiedad extends JFrame {

    private JLabel lblPregunta;
    private JButton btnSi, btnNo, btnFinalizar;

    private int paso = 1;
    private boolean respuesta;

    // 🔴 ESTE VALOR LO USAN RECOMENDACIONES
    public static String diagnosticoFinal = "";

    public DiagnosticoAnsiedad() {

        setTitle("Clasificación Clínica de Ansiedad");
        setSize(700, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        lblPregunta = new JLabel("¿Presenta ataques intensos de miedo repentino (pánico)?", 
                SwingConstants.CENTER);
        lblPregunta.setFont(new Font("Arial", Font.BOLD, 17));
        add(lblPregunta, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        btnSi = new JButton("Sí");
        btnNo = new JButton("No");
        btnFinalizar = new JButton("Finalizar");

        btnFinalizar.setVisible(false);

        panelBotones.add(btnSi);
        panelBotones.add(btnNo);
        panelBotones.add(btnFinalizar);

        add(panelBotones, BorderLayout.SOUTH);

        btnSi.addActionListener(e -> procesar(true));
        btnNo.addActionListener(e -> procesar(false));

        btnFinalizar.addActionListener(e -> {
            new InicioSistema().setVisible(true);
            dispose();
        });
    }

    private void procesar(boolean r) {
        respuesta = r;
        avanzar();
    }

    private void avanzar() {

        switch (paso) {

            // 🔹 PÁNICO
            case 1:
                if (respuesta) {
                    paso = 2;
                    lblPregunta.setText("¿Los ataques aparecen sin una causa clara?");
                } else {
                    paso = 5;
                    lblPregunta.setText("¿Evita situaciones sociales por miedo a ser juzgado?");
                }
                break;

            case 2:
                if (respuesta) {
                    paso = 3;
                    lblPregunta.setText("¿Existe miedo persistente a tener nuevos ataques?");
                } else {
                    diagnosticoFinal = "Ataques de pánico situacionales";
                    finalizar();
                }
                break;

            case 3:
                if (respuesta) {
                    diagnosticoFinal = "Trastorno de Pánico";
                } else {
                    diagnosticoFinal = "Crisis de ansiedad aisladas";
                }
                finalizar();
                break;

            // 🔹 ANSIEDAD SOCIAL
            case 5:
                if (respuesta) {
                    diagnosticoFinal = "Ansiedad Social";
                    finalizar();
                } else {
                    paso = 6;
                    lblPregunta.setText("¿Tiene miedos intensos a objetos o situaciones específicas?");
                }
                break;

            // 🔹 FOBIAS
            case 6:
                if (respuesta) {
                    diagnosticoFinal = "Fobia Específica";
                    finalizar();
                } else {
                    paso = 7;
                    lblPregunta.setText("¿Se siente preocupado la mayoría de los días por más de 6 meses?");
                }
                break;

            // 🔹 TAG
            case 7:
                if (respuesta) {
                    paso = 8;
                    lblPregunta.setText("¿Tiene dificultad para controlar esa preocupación?");
                } else {
                    diagnosticoFinal = "Sin trastorno de ansiedad";
                    finalizar();
                }
                break;

            case 8:
                if (respuesta) {
                    diagnosticoFinal = "Trastorno de Ansiedad Generalizada (TAG)";
                } else {
                    diagnosticoFinal = "Estrés leve";
                }
                finalizar();
                break;
        }
    }

    private void finalizar() {
        lblPregunta.setText("<html><center>✔ <b>Diagnóstico asignado:</b><br><br>"
                + diagnosticoFinal + "</center></html>");

        btnSi.setEnabled(false);
        btnNo.setEnabled(false);
        btnFinalizar.setVisible(true);
    }

    // 🔵 USADO POR RECOMENDACIONES
    public static String obtenerDiagnosticoFinal() {
        return diagnosticoFinal;
    }
}
