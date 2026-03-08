package math_eq;

public class Exponential extends SingleArgFunction {
    public Exponential(Constant base, Node arg) {
        String symbol = base.isPositive ? base.toString() + '^' : '(' + base.toString() + ")^";
        super(base, arg, symbol);
    }

    @Override
    Node inPointDiff(Variable var) {
        return new Prod(Math.log(base.evaluate()), new Exponential(base, arg));
    }

    @Override
    public double evaluate() {
        return Math.pow(base.evaluate(), arg.evaluate());
    }
}
