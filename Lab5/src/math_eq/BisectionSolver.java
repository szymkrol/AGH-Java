package math_eq;

public class BisectionSolver {
    public static double solve(Node exp, Variable x, double a, double b) {
        if (a > b) {
            double tmp = a;
            a = b;
            b = tmp;
        }
        x.setValue(a);
        double val_a = exp.evaluate();
        x.setValue(b);
        double val_b = exp.evaluate();
        if (val_a * val_b > 0) {
            throw new RuntimeException("Values at endpoints should have different signs");
        }
        while (true) {
            x.setValue((a + b) / 2);
            double val_mid = exp.evaluate();
            if (Math.abs(a - b) < 1e-8) {
                return (a + b) / 2;
            }
            if (val_mid < 0) {
                if (val_a < 0) {
                    a = (a + b) / 2;
                } else {
                    b = (a + b) / 2;
                }
            } else {
                if (val_a > 0) {
                    a = (a + b) / 2;
                } else {
                    b = (a + b) / 2;
                }
            }
        }
    }
}
