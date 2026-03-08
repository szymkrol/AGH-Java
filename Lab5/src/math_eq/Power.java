package math_eq;

public class Power extends SingleArgFunction {
    public Power(Node arg, Constant power) {
        super(power, arg, "^");
    }

    @Override
    Node inPointDiff(Variable var) {
        if (base.evaluate() == 0) {
            return new Constant(0);
        }
        if (base.evaluate() == 1) {
            return new Constant(1);
        }
        return new Prod(base, new Power(arg, new Constant(base.evaluate() - 1)));
    }

    @Override
    public double evaluate() {
        return Math.pow(arg.evaluate(), base.evaluate());
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if (!isPositive) b.append("-");
        boolean useBracket = !arg.isPositive;
        if (useBracket) b.append("(");
        b.append(arg);
        if (useBracket) b.append(")");
        b.append("^");
        b.append(base);
        return b.toString();
    }
}
