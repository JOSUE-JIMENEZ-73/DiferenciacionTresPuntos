package src;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GestionEventos implements ActionListener {

    private VentanaBase ventana;

    public GestionEventos(VentanaBase ventana) {
        this.ventana = ventana;
        this.ventana.getBtnCalcular().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == ventana.getBtnCalcular()) {
            calcularDiferenciacion();
        }
    }

    private void calcularDiferenciacion() {
        try {
            String funcion = ventana.getFuncion();
            if (funcion.trim().isEmpty()) {
                throw new Exception("La función no puede estar vacía.");
            }

            double x = Double.parseDouble(ventana.getValorX());
            double h = Double.parseDouble(ventana.getValorH());

            if (h == 0) {
                throw new Exception("El valor de 'h' no puede ser cero.");
            }

            String resultado = Algoritmos.calcularDiferenciacion3Puntos(funcion, x, h);

            ventana.mostrarResultado(resultado);

        } catch (NumberFormatException ex) {
            ventana.mostrarError("Por favor ingresa valores numéricos válidos para 'x' y 'h'.");
        } catch (Exception ex) {
            ventana.mostrarError(ex.getMessage());
        }
    }
}