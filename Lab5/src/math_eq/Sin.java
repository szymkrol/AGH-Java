package math_eq;

public class Sin extends SingleArgFunction {
    public Sin(Node arg) {
        super(null, arg, "sin");
    }

    @Override
    Node inPointDiff(Variable var) {
        return new Cos(arg);
    }

    @Override
    public double evaluate() {
        return Math.sin(arg.evaluate());
    }
}
