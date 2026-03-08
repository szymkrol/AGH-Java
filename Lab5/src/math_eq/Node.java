package math_eq;

abstract public class Node {
    boolean isPositive;

    Node() {
        this.isPositive = true;
    }

    Node(boolean isPositive) {
        this.isPositive = isPositive;
    }

    public abstract double evaluate();

    public abstract String toString();

    public abstract Node diff(Variable var);

    public abstract int getArgsCount();

    public boolean isZero() {
        return false;
    }

    public int getSign() {
        return isPositive ? 1 : -1;
    }

    public Node negate() {
        isPositive = !isPositive;
        return this;
    }

    public Node simplify() {
        return this;
    }
}
