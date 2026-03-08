package math_eq;

import java.util.ArrayList;
import java.util.List;

public class Sum extends AbelianGroupOperation {
    Sum() {
    }

    Sum(Node n) {
        this();
        addArg(n);
    }

    Sum(Node n1, Node n2) {
        this();
        addArg(n1);
        addArg(n2);

    }

    Sum add(Node n) {
        addArg(n);
        return this;
    }

    Sum add(double c) {
        addArg(new Constant(c));
        return this;
    }

    Sum add(double c, Node n) {
        Node mul = new Prod(c, n);
        addArg(mul);
        return this;
    }


    @Override
    double combine(double l, double r) {
        return l + r;
    }

    @Override
    double identityValue() {
        return 0.0;
    }

    @Override
    protected boolean isNeutral(double val) {
        return Math.abs(val) < 1e-8;
    }

    @Override
    protected MultiArgFunction createSameType() {
        return new Sum();
    }

    @Override
    String getSymbol() {
        return "+";
    }

    @Override
    String innerStringGenerator() {
        StringBuilder b = new StringBuilder();
        boolean is_negative = false;
        for (int i = 0; i < args.size(); i++) {
            if (is_negative) {
                b.append(args.get(i).negate().toString());
                args.get(i).negate();
            } else {
                b.append(args.get(i).toString());
            }
            if (i != args.size() - 1) {
                if (args.get(i + 1).isPositive) {
                    is_negative = false;
                    b.append(" + ");
                } else {
                    is_negative = true;
                    b.append(" - ");
                }
            }
        }
        return b.toString();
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
        for (Node n : args) {
            Node k = n.diff(var);
            if (!k.isZero()) {
                r.add(n.diff(var));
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
    public Sum simplify() {
        flatten();
        int const_count = 0;
        double const_sum = 0;
        List<Node> r = new ArrayList<>();
        for (Node arg : args) {
            if (arg instanceof Constant) {
                const_count++;
                const_sum += arg.evaluate();
            } else {
                r.add(arg);
            }
        }
        if (const_count > 1) {
            if (Math.abs(const_sum) > 1e-8) {
                r.add(new Constant(const_sum));
            }
        }
        if (r.isEmpty()) {
            return new Sum();
        }
        if (r.size() == 1) {
            return isPositive ? new Sum(r.getFirst()) : (Sum) new Sum(r.getFirst()).negate();
        }
        args = r;
        return this;
    }
}
