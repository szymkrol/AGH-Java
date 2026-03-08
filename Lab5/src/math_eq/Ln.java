package math_eq;

public class Ln extends Log {
    public Ln(Node arg) {
        super(new Constant(Math.E), arg);
        sym = "ln";
    }

    @Override
    Node inPointDiff(Variable var) {
        return new Power(arg, new Constant(-1));
    }

    @Override
    public double evaluate() {
        return Math.log(arg.evaluate());
    }
}
