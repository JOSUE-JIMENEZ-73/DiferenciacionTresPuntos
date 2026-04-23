package src;

import javax.swing.*;
import java.awt.*;

public class VentanaBase extends JFrame {

    private JTextField txtFuncion;
    private JTextField txtX;
    private JTextField txtH;
    private JButton btnCalcular;
    private JTextArea areaResultados;

    public VentanaBase() {
        setTitle("Diferenciación Numérica - 3 Puntos");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel de entradas
        JPanel panelNorte = new JPanel(new GridLayout(4, 2, 10, 10));
        panelNorte.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelNorte.add(new JLabel("Función f(x): (x^2, exp(x), ln(x))"));
        txtFuncion = new JTextField();
        panelNorte.add(txtFuncion);

        panelNorte.add(new JLabel("Valor de x:"));
        txtX = new JTextField();
        panelNorte.add(txtX);

        panelNorte.add(new JLabel("Valor de h:"));
        txtH = new JTextField();
        panelNorte.add(txtH);

        btnCalcular = new JButton("Calcular");
        panelNorte.add(new JLabel(""));
        panelNorte.add(btnCalcular);

        add(panelNorte, BorderLayout.NORTH);

        // Panel de resultados
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(areaResultados);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Resultados del Ejercicio"));

        add(scrollPane, BorderLayout.CENTER);
    }

    // Getters
    public String getFuncion() {
        return txtFuncion.getText();
    }

    public String getValorX() {
        return txtX.getText();
    }

    public String getValorH() {
        return txtH.getText();
    }

    public JButton getBtnCalcular() {
        return btnCalcular;
    }

    public void mostrarResultado(String texto) {
        areaResultados.setText(texto);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}