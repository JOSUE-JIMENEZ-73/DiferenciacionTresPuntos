package src;

public class Main {
    public static void main(String[] args) {
        VentanaBase ventana = new VentanaBase();
        new GestionEventos(ventana);
        ventana.setVisible(true);
    }
}