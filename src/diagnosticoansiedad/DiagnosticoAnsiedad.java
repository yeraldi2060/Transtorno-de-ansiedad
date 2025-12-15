package diagnosticoansiedad;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Stack;
import main.InicioSistema;

public class DiagnosticoAnsiedad extends JFrame {

    private JLabel preguntaLabel;
    private JButton btnSi, btnNo, btnVolver, btnGuardar, btnVerResultados;
    private int paso = 1;
    private Stack<Integer> historial = new Stack<>();

    private String diagnosticoFinal = "";

    public DiagnosticoAnsiedad() {
        setTitle("TRASTORNOS DE ANSIEDAD");
        setSize(750, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        preguntaLabel = new JLabel("¿Presenta el paciente SINTOMAS DE PANICO?", SwingConstants.CENTER);
        preguntaLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(preguntaLabel, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        btnSi = new JButton("Sí");
        btnNo = new JButton("No");
        btnVolver = new JButton("Volver");
        btnGuardar = new JButton("Guardar en SQL");
        btnVerResultados = new JButton("Ver resultado");

        btnGuardar.setVisible(false);
        btnVerResultados.setVisible(false);

        panelBotones.add(btnSi);
        panelBotones.add(btnNo);
        panelBotones.add(btnVolver);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnVerResultados);

        add(panelBotones, BorderLayout.SOUTH);

        btnVolver.setEnabled(false);

        btnSi.addActionListener(e -> procesar(true));
        btnNo.addActionListener(e -> procesar(false));
        btnVolver.addActionListener(e -> volver());
        btnGuardar.addActionListener(e -> guardarDiagnostico());
        btnVerResultados.addActionListener(e -> mostrarResultadoCompleto());
    }

    private boolean ultimaRespuesta;

    private void procesar(boolean respuesta) {
        ultimaRespuesta = respuesta;
        historial.push(paso);
        avanzar();
        btnVolver.setEnabled(true);
    }

    private void avanzar() {

        switch (paso) {

            case 1:
                if (!ultimaRespuesta) {
                    paso = 10;
                    preguntaLabel.setText("¿El paciente ha experimentado un Trauma Especifico?");
                } else {
                    paso = 2;
                    preguntaLabel.setText("¿Los ataques de pánico son LIMITADOS A SITUACIONES?");
                }
                break;

            case 2:
                if (ultimaRespuesta) {
                    paso = 3;
                    preguntaLabel.setText("¿Existe EVITACION FOBICA de situaciones, objetos o sucesos?");
                } else {
                    paso = 7;
                    preguntaLabel.setText("¿Los ataques de panico son FLOTANTES libremente?");
                }
                break;

            case 3:
                if (!ultimaRespuesta) {
                    diagnostico("TRANSTORNO DE PANICO");
                }
                paso = 4;
                preguntaLabel.setText("¿El paciente EVITA SITUACIONES en las que puede ser DIFICIL ESCAPAR U OBTENER AYUDA?");
                break;

            case 4:
                if (ultimaRespuesta) {
                    diagnostico("TRASTORNO DE PANICO CON AGORAFOBIA");
                }
                paso = 5;
                preguntaLabel.setText("¿La EVITACION FOBICA es de una SITUACION U OBJETO ESPECIFICO?");
                break;

            case 5:
                if (ultimaRespuesta) {
                    diagnostico("FOBIA ESPECIFICA");
                }
                paso = 6;
                preguntaLabel.setText("¿La EVITACION FOBICA es de una SITUACION PUBLICA donde puede ser evaluado negativamente?");
                break;

            case 6:
                if (ultimaRespuesta) {
                    diagnostico("FOBIA SOCIAL");
                }
                paso = 7;
                preguntaLabel.setText("¿Los ataques de panico son FLOTANTES libremente?");
                break;

            case 7:
                if (ultimaRespuesta) {
                    diagnostico("TRANSTORNO DE PANICO");
                }
                paso = 10;
                preguntaLabel.setText("¿El paciente ha experimentado un Trauma Especifico?");
                break;

            case 10:
                if (!ultimaRespuesta) {
                    paso = 20;
                    preguntaLabel.setText("¿Presenta PENSAMIENTOS ANSIOSOS RECURRENTES?");
                } else {
                    paso = 11;
                    preguntaLabel.setText("Reciente <3 meses");
                }
                break;

            case 11:
                if (ultimaRespuesta) {
                    diagnostico("REACCION DE ESTRES AGUDO");
                }
                paso = 12;
                preguntaLabel.setText("Entre 3 y 6 meses");
                break;

            case 12:
                if (ultimaRespuesta) {
                    diagnostico("TRANSTORNO POR ESTRES POST-TRAUMATICO");
                }
                paso = 20;
                preguntaLabel.setText("¿Presenta PENSAMIENTOS ANSIOSOS RECURRENTES?");
                break;

            case 20:
                if (!ultimaRespuesta) {
                    diagnostico("Sin trastorno definido");
                } else {
                    paso = 21;
                    preguntaLabel.setText("¿Estos pensamientos se describen mejor EXCESIVA PREOCUPACION o APREHENSION?");
                }
                break;

            case 21:
                if (ultimaRespuesta) {
                    paso = 22;
                    preguntaLabel.setText("Mas de 6 MESES de duracion");
                } else {
                    paso = 23;
                    preguntaLabel.setText("¿Estos pensamientos o impulsos son INTRUSIVOS Y ANGUSTIOSOS?");
                }
                break;

            case 22:
                if (ultimaRespuesta) {
                    diagnostico("TRASTORNO DE ANSIEDAD GENERALIZADA");
                } else {
                    diagnostico("TRASTORNO DE ADAPTACION");
                }
                paso = 23;
                preguntaLabel.setText("¿Estos pensamientos o impulsos son INTRUSIVOS Y ANGUSTIOSOS?");
                break;

            case 23:
                if (ultimaRespuesta) {
                    diagnostico("TRASTORNO OBSESIVO-COMPULSIVO");
                }
                paso = 24;
                preguntaLabel.setText("¿Se acompañan de CONDUCTAS COMPULSIVAS?");
                break;

            case 24:
                if (ultimaRespuesta) {
                    diagnostico("TRASTORNO OBSESIVO-COMPULSIVO");
                }
                paso = 25;
                preguntaLabel.setText("¿Los pensamientos son ILUSORIOS o DELIRANTES?");
                break;

            case 25:
                if (ultimaRespuesta) {
                    diagnostico("VALORAR SINTOMAS PSICOTICOS");
                } else {
                    diagnostico("Sin trastorno claro");
                }
                finalizar();
                break;
        }
    }

    private void diagnostico(String diag) {
        diagnosticoFinal = diag;
        JOptionPane.showMessageDialog(this, "Diagnóstico: " + diag);
    }

    private void finalizar() {
        preguntaLabel.setText("✔ Evaluación completa");
        btnSi.setEnabled(false);
        btnNo.setEnabled(false);
        btnGuardar.setVisible(true);
        btnVerResultados.setVisible(true);
    }

    private void volver() {
        if (!historial.isEmpty()) {
            paso = historial.pop();
            preguntaLabel.setText(getPreguntaPorPaso(paso));
        }
    }

    private String getPreguntaPorPaso(int p) {
        switch (p) {
            case 1: return "¿Presenta el paciente SINTOMAS DE PANICO?";
            case 2: return "¿Los ataques de pánico son LIMITADOS A SITUACIONES?";
            case 3: return "¿Existe EVITACION FOBICA de situaciones, objetos o sucesos?";
            case 4: return "¿El paciente EVITA SITUACIONES donde es DIFICIL ESCAPAR?";
            case 5: return "¿EVITACION de una SITUACION U OBJETO ESPECIFICO?";
            case 6: return "¿EVITACION en SITUACIONES PUBLICAS?";
            case 7: return "¿Ataques FLOTANTES?";
            case 10: return "¿Trauma Especifico?";
            case 11: return "Reciente <3 meses";
            case 12: return "Entre 3 y 6 meses";
            case 20: return "¿Pensamientos ansiosos recurrentes?";
            case 21: return "¿Preocupacion excesiva?";
            case 22: return "Mas de 6 meses";
            case 23: return "¿Pensamientos intrusivos?";
            case 24: return "¿Conductas compulsivas?";
            case 25: return "¿Pensamientos delirantes?";
        }
        return "";
    }

    private void guardarDiagnostico() {
        String sql = "INSERT INTO diagnostico_completo "
                + "(nombre, edad, sexo, sintomas, observaciones, diagnostico_final) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, FormularioSintomas.gNombre);
            ps.setInt(2, FormularioSintomas.gEdad);
            ps.setString(3, FormularioSintomas.gSexo);
            ps.setString(4, FormularioSintomas.gSintomas);
            ps.setString(5, FormularioSintomas.gObservaciones);
            ps.setString(6, diagnosticoFinal);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "✔ Diagnóstico guardado con éxito");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error SQL:\n" + e.getMessage());
        }
    }

    private void mostrarResultadoCompleto() {

        JOptionPane.showMessageDialog(
                this,
                "Diagnóstico final:\n" + diagnosticoFinal,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );

        new InicioSistema().setVisible(true);
        dispose();
    }
}
