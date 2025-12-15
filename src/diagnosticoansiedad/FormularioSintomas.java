package diagnosticoansiedad;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FormularioSintomas extends JFrame {

    // -------------------- VARIABLES GLOBALES --------------------
    public static String gNombre = "";
    public static int gEdad = 0;
    public static String gSexo = "";
    public static String gSintomas = "";
    public static String gObservaciones = "";

    // -------------------- COMPONENTES --------------------
    private JTextField txtNombre;
    private JTextField txtEdad;
    private JComboBox<String> cmbSexo;
    private JTextArea txtObservaciones;
    private JCheckBox chkNervioso, chkCansancio, chkInsomnio, chkConcentracion, chkTension;
    private JButton btnContinuar;

    public FormularioSintomas() {

        setTitle("Registro de Síntomas de Ansiedad");
        setSize(620, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 250, 255));

        // ---------- TÍTULO ----------
        JLabel lblTitulo = new JLabel("Registro de Síntomas de Ansiedad", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setBounds(70, 20, 450, 30);
        add(lblTitulo);

        // ---------- CAMPOS ----------
        JLabel lblNombre = new JLabel("Nombre del paciente:");
        lblNombre.setBounds(70, 70, 150, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(250, 70, 250, 25);
        add(txtNombre);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(70, 110, 100, 25);
        add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(250, 110, 60, 25);
        add(txtEdad);

        JLabel lblSexo = new JLabel("Sexo:");
        lblSexo.setBounds(70, 150, 100, 25);
        add(lblSexo);

        cmbSexo = new JComboBox<>(new String[]{"Masculino", "Femenino", "Otro"});
        cmbSexo.setBounds(250, 150, 150, 25);
        add(cmbSexo);

        JLabel lblSintomas = new JLabel("Seleccione los síntomas que presenta:");
        lblSintomas.setBounds(70, 190, 300, 25);
        add(lblSintomas);

        chkNervioso = new JCheckBox("Nerviosismo o inquietud");
        chkNervioso.setBounds(90, 220, 250, 25);
        add(chkNervioso);

        chkCansancio = new JCheckBox("Cansancio o fatiga frecuente");
        chkCansancio.setBounds(90, 250, 250, 25);
        add(chkCansancio);

        chkInsomnio = new JCheckBox("Dificultad para dormir");
        chkInsomnio.setBounds(90, 280, 250, 25);
        add(chkInsomnio);

        chkConcentracion = new JCheckBox("Problemas de concentración");
        chkConcentracion.setBounds(90, 310, 250, 25);
        add(chkConcentracion);

        chkTension = new JCheckBox("Tensión muscular");
        chkTension.setBounds(90, 340, 250, 25);
        add(chkTension);

        JLabel lblObs = new JLabel("Observaciones:");
        lblObs.setBounds(70, 380, 150, 25);
        add(lblObs);

        txtObservaciones = new JTextArea();
        txtObservaciones.setBounds(250, 380, 250, 60);
        txtObservaciones.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(txtObservaciones);

        // ---------- BOTONES ----------
        JButton btnResumen = new JButton("Mostrar resumen");
        btnResumen.setBounds(50, 470, 160, 35);
        add(btnResumen);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(230, 470, 100, 35);
        add(btnLimpiar);

        // ---- BOTÓN CONTINUAR (REUBICADO) ----
        btnContinuar = new JButton("Continuar →");
        btnContinuar.setBounds(350, 470, 150, 35);
        btnContinuar.setBackground(new Color(100, 149, 237));
        btnContinuar.setForeground(Color.WHITE);
        btnContinuar.setVisible(false);
        add(btnContinuar);

        // ---------- LIMPIAR ----------
        btnLimpiar.addActionListener(e -> {
            txtNombre.setText("");
            txtEdad.setText("");
            cmbSexo.setSelectedIndex(0);
            txtObservaciones.setText("");
            chkNervioso.setSelected(false);
            chkCansancio.setSelected(false);
            chkInsomnio.setSelected(false);
            chkConcentracion.setSelected(false);
            chkTension.setSelected(false);
            btnContinuar.setVisible(false);
        });

        // ---------- RESUMEN ----------
        btnResumen.addActionListener(e -> mostrarResumen());

        // ---------- CONTINUAR ----------
        btnContinuar.addActionListener(e -> continuarA_GAD7());
    }

    // ============================= MÉTODOS =============================

    private void mostrarResumen() {
        String nombre = txtNombre.getText().trim();
        String edad = txtEdad.getText().trim();

        if (nombre.isEmpty() || edad.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Falta nombre o edad.",
                    "Campos obligatorios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        btnContinuar.setVisible(true);

        String sintomas = obtenerSintomas();

        String resumen = """
                📋 RESUMEN DEL REGISTRO

                Nombre: %s
                Edad: %s
                Sexo: %s

                Síntomas:
                %s

                Observaciones:
                %s
                """.formatted(nombre, edad, cmbSexo.getSelectedItem(), sintomas, txtObservaciones.getText());

        JOptionPane.showMessageDialog(this, resumen);
    }

    private void continuarA_GAD7() {
        gNombre = txtNombre.getText().trim();
        gEdad = Integer.parseInt(txtEdad.getText().trim());
        gSexo = cmbSexo.getSelectedItem().toString();
        gSintomas = obtenerSintomas();
        gObservaciones = txtObservaciones.getText().trim();

        dispose();
        new DiagnosticoAnsiedad().setVisible(true);
    }

    // ------------ MÉTODO PARA OBTENER SÍNTOMAS ------------
    private String obtenerSintomas() {
        StringBuilder s = new StringBuilder();
        if (chkNervioso.isSelected()) s.append("Nerviosismo, ");
        if (chkCansancio.isSelected()) s.append("Cansancio, ");
        if (chkInsomnio.isSelected()) s.append("Insomnio, ");
        if (chkConcentracion.isSelected()) s.append("Baja concentración, ");
        if (chkTension.isSelected()) s.append("Tensión muscular, ");

        String result = s.toString().trim();
        if (result.endsWith(",")) result = result.substring(0, result.length() - 1);

        return result.isEmpty() ? "Sin síntomas" : result;
    }

    public static void main(String[] args) {
        new FormularioSintomas().setVisible(true);
    }
}
