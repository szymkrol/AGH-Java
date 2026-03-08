package math_eq;

abstract public class SingleArgFunction extends Function {
    Constant base;
    Node arg;
    String sym;

    public SingleArgFunction(Constant base, Node arg, String symbol) {
        this.arg = arg;
        this.base = base;
        this.sym = symbol;
    }

    abstract Node inPointDiff(Variable var);

    @Override
    public Node diff(Variable var) {
        if (isPositive) {
            return new Prod(arg.diff(var), inPointDiff(var)).simplify();
        } else {
            return new Prod(arg.diff(var), inPointDiff(var)).simplify().negate();
        }
    }

    @Override
    public int getArgsCount() {
        return 1;
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if (!isPositive) {
            b.append('-');
        }
        b.append(sym);
        b.append("(");
        b.append(arg.toString());
        b.append(')');
        return b.toString();
    }
}
