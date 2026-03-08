package math_eq;

import java.util.ArrayList;
import java.util.List;

public class Prod extends AbelianGroupOperation {
    Prod() {
    }

    Prod(Node n1) {
        this();
        addArg(n1);
    }

    Prod(double c) {
        this(new Constant(c));
    }

    Prod(Node n1, Node n2) {
        this(n1);
        addArg(n2);
    }

    Prod(double c, Node n) {
        this(new Constant(c), n);
    }

    Prod mul(double c) {
        addArg(new Constant(c));
        return this;
    }

    Prod mul(Node n) {
        addArg(n);
        return this;
    }

    @Override
    public Node diff(Variable var) {
        if (getArgsCount() == 0) {
            return new Constant(0);
        }
        if (getArgsCount() == 1) {
            return isPositive ? args.getFirst().diff(var) : args.getFirst().diff(var).negate();
        }
        Sum r = new Sum();
        if (!isPositive) {
            r.negate();
        }
        for (int i = 0; i < args.size(); i++) {
            boolean is_zero = false;
            Prod m = new Prod();
            for (int j = 0; j < args.size(); j++) {
                Node f = args.get(j);
                if (j == i) {
                    Node ft = f.diff(var);
                    if (ft.isZero()) {
                        is_zero = true;
                        break;
                    }
                    m.mul(ft);
                } else {
                    m.mul(f);
                }
            }
            if (!is_zero) {
                r.add(m);
            }
        }
        if (r.getArgsCount() > 1) {
            return r;
        }
        if (r.getArgsCount() == 1) {
            return r.args.getFirst();
        }
        return new Constant(0);
    }

    @Override
    public Prod simplify() {
        flatten();
        int const_count = 0;
        double const_prod = 1;
        List<Node> r = new ArrayList<>();
        for (Node arg : args) {
            if (arg instanceof Constant) {
                const_count++;
                const_prod *= arg.evaluate();
            } else {
                r.add(arg);
            }
        }
        if (const_count > 1) {
            if (const_prod > 1e-8) {
                r.add(new Constant(const_prod));
            }
        }
        if (r.isEmpty()) {
            return new Prod();
        }
        if (r.size() == 1) {
            return isPositive ? new Prod(r.getFirst()) : (Prod) new Prod(r.getFirst()).negate();
        }
        args = r;
        return this;
    }

    @Override
    double combine(double l, double r) {
        return l * r;
    }

    @Override
    double identityValue() {
        return 1.0;
    }

    @Override
    protected boolean isNeutral(double val) {
        return Math.abs(val - 1.0) < 1e-8;
    }

    @Override
    protected MultiArgFunction createSameType() {
        return new Prod();
    }

    @Override
    String getSymbol() {
        return "*";
    }
}
