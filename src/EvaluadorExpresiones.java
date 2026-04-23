package src;

import org.mariuszgromada.math.mxparser.*;

public class EvaluadorExpresiones {

    private Expression expresion;
    private Argument x;

    public EvaluadorExpresiones(String expresionTexto) {
        x = new Argument("x = 0");
        expresion = new Expression(normalizar(expresionTexto), x);
    }

    public double evaluar(double valorX) throws Exception {
        x.setArgumentValue(valorX);

        if (!expresion.checkSyntax()) {
            throw new Exception("Error de sintaxis: " + expresion.getErrorMessage());
        }

        double resultado = expresion.calculate();

        if (Double.isNaN(resultado) || Double.isInfinite(resultado)) {
            throw new Exception("Resultado inválido (NaN o infinito) en x = " + valorX);
        }

        return resultado;
    }

    private String normalizar(String expr) {
        expr = expr.trim().toLowerCase();
        expr = expr.replaceAll("e\\^x", "exp(x)");
        expr = expr.replaceAll("e\\^\\(x\\)", "exp(x)");
        return expr;
    }

    public String getExpresion() {
        return expresion.getExpressionString();
    }
}