package math_eq;

public class Log extends SingleArgFunction {
    public Log(Constant base, Node arg) {
        String symbol = "log_{" + base.toString() + '}';
        super(base, arg, symbol);
    }

    @Override
    Node inPointDiff(Variable var) {
        return new Power(new Prod(Math.log(base.evaluate()), arg), new Constant(-1));
    }

    @Override
    public double evaluate() {
        return Math.log(arg.evaluate()) / Math.log(base.evaluate());
    }
}
