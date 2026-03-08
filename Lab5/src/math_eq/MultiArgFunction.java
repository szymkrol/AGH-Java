package math_eq;

import java.util.ArrayList;
import java.util.List;

abstract public class MultiArgFunction extends Function {
    protected List<Node> args;

    public MultiArgFunction() {
        this.args = new ArrayList<>();
    }

    abstract double combine(double l, double r);

    abstract double identityValue();

    protected abstract boolean isNeutral(double val);

    protected abstract MultiArgFunction createSameType();

    abstract String getSymbol();

    protected MultiArgFunction addArg(Node n) {
        args.add(n);
        return this;
    }

    @Override
    public double evaluate() {
        double val = identityValue();
        for (Node n : args) {
            val = combine(val, n.evaluate());
        }
        return val;
    }

    @Override
    public int getArgsCount() {
        return args.size();
    }

    String innerStringGenerator() {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < args.size(); i++) {
            b.append(args.get(i).toString());
            if (i != args.size() - 1) {
                b.append(" ").append(getSymbol()).append(" ");
            }
        }
        return b.toString();
    }

    @Override
    public String toString() {
        if (args.isEmpty()) {
            return "";
        }

        if (args.size() == 1) {
            if (isPositive) {
                return args.getFirst().toString();
            }
            args.getFirst().negate();
            String s = args.getFirst().toString();
            args.getFirst().negate();
            return s;
        }

        StringBuilder b = new StringBuilder();
        if (isPositive) {
            b.append("(");
        } else {
            b.append("-(");
        }
        b.append(innerStringGenerator());
        b.append(")");
        return b.toString();
    }
}
