package math_eq;

public class Variable extends Node {
    protected String name;
    protected Double value;

    public Variable(String name) {
        this.name = name;
    }

    public Variable(String name, Double value) {
        this(name);
        this.value = value;
    }

    public Double getValue() {
        return value;
    }

    public Variable setValue(Double value) {
        this.value = value;
        return this;
    }

    public String getName() {
        return name;
    }

    @Override
    public double evaluate() {
        return isPositive ? value : -value;
    }

    @Override
    public String toString() {
        String sgn = isPositive ? "" : "-";
        return sgn + name;
    }

    @Override
    public Node diff(Variable var) {
        if (var.name.equals(name)) {
            return new Constant(isPositive ? 1 : -1);
        } else {
            return new Constant(0);
        }
    }

    @Override
    public int getArgsCount() {
        return 0;
    }
}
