package src;

import java.text.DecimalFormat;

public class Algoritmos {

    public static String calcularDiferenciacion3Puntos(String funcionStr, double x, double h) throws Exception {
        EvaluadorExpresiones evaluador = new EvaluadorExpresiones(funcionStr);

        // Calcular valores
        double fx0 = evaluador.evaluar(x);
        double fx0_mas_h = evaluador.evaluar(x + h);
        double fx0_mas_2h = evaluador.evaluar(x + 2 * h);
        double fx0_menos_h = evaluador.evaluar(x - h);
        double fx0_menos_2h = evaluador.evaluar(x - 2 * h);

        double denominador = 2 * h;

        // Cálculos
        double difDerecha = (-3 * fx0 + 4 * fx0_mas_h - fx0_mas_2h) / denominador;
        double difIzquierda = (3 * fx0 - 4 * fx0_menos_h + fx0_menos_2h) / denominador;
        double difCentral = (fx0_mas_h - fx0_menos_h) / denominador;

        DecimalFormat df = new DecimalFormat("#.####");

        StringBuilder resultado = new StringBuilder();

        resultado.append("Función f(x) = ").append(funcionStr).append("\n");
        resultado.append("x = ").append(df.format(x)).append("\n");
        resultado.append("h = ").append(df.format(h)).append("\n\n");

        resultado.append("Diferenciación por la Derecha\n");
        resultado.append("f'(x0) ≈ (-3(").append(df.format(fx0)).append(") + 4(")
                .append(df.format(fx0_mas_h)).append(") - ")
                .append(df.format(fx0_mas_2h)).append(") / ")
                .append(df.format(denominador)).append(" = ")
                .append(df.format(difDerecha)).append("\n\n");

        resultado.append("Diferenciación por la izquierda\n");
        resultado.append("f'(x0) ≈ (3(").append(df.format(fx0)).append(") - 4(")
                .append(df.format(fx0_menos_h)).append(") + (")
                .append(df.format(fx0_menos_2h)).append(")) / ")
                .append(df.format(denominador)).append(" = ")
                .append(df.format(difIzquierda)).append("\n\n");

        resultado.append("Diferenciación central\n");
        resultado.append("f'(x0) ≈ (").append(df.format(fx0_mas_h)).append(" - ")
                .append(df.format(fx0_menos_h)).append(") / ")
                .append(df.format(denominador)).append(" = ")
                .append(df.format(difCentral)).append("\n");

        return resultado.toString();
    }
}