package math_eq;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Constant extends Node {
    protected double val;

    public Constant() {
        super(true);
        this.val = 0;
    }

    public Constant(double val) {
        super(val >= 0);
        if (val < 0) {
            this.val = -val;
        } else {
            this.val = val;
        }
    }

    @Override
    public double evaluate() {
        return isPositive ? val : -val;
    }

    @Override
    public String toString() {
        String sgn = isPositive ? "" : "-";
        DecimalFormat format = new DecimalFormat("0.#####", new DecimalFormatSymbols(Locale.US));
        return sgn + format.format(val);
    }

    @Override
    public Node diff(Variable var) {
        return new Constant(0);
    }

    @Override
    public int getArgsCount() {
        return 0;
    }

    @Override
    public boolean isZero() {
        return Math.abs(val) < 1e-8;
    }
}
