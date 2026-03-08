package math_eq;

public class Cos extends SingleArgFunction {
    public Cos(Node arg) {
        super(null, arg, "cos");
    }

    @Override
    Node inPointDiff(Variable var) {
        return new Sin(arg).negate();
    }

    @Override
    public double evaluate() {
        return Math.cos(arg.evaluate());
    }
}
