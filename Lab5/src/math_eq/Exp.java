package math_eq;

public class Exp extends Exponential {
    public Exp(Node arg) {
        super(new Constant(Math.E), arg);
        sym = "exp";
    }

    @Override
    Node inPointDiff(Variable var) {
        Node n = new Exp(arg);
        return isPositive ? n : n.negate();
    }
}
