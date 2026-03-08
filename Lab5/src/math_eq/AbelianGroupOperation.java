package math_eq;

import java.util.ArrayList;
import java.util.List;

abstract public class AbelianGroupOperation extends MultiArgFunction {
    public AbelianGroupOperation() {
    }

    public AbelianGroupOperation flatten() {
        List<Node> newArgs = new ArrayList<>();

        for (Node arg : args) {
            if (arg.getClass() == this.getClass()) {
                AbelianGroupOperation sub = ((AbelianGroupOperation) arg).flattenCopy();
                newArgs.addAll(sub.args);
            } else {
                newArgs.add(arg);
            }
        }

        this.args = newArgs;
        return this;
    }

    AbelianGroupOperation flattenCopy() {
        AbelianGroupOperation copy = (AbelianGroupOperation) createSameType();
        for (Node arg : args) {
            if (arg.getClass() == this.getClass()) {
                AbelianGroupOperation sub = ((AbelianGroupOperation) arg).flattenCopy();
                copy.args.addAll(sub.args);
            } else {
                copy.args.add(arg);
            }
        }
        return copy;
    }

    public AbelianGroupOperation simplify() {
        flatten();

        double combined = identityValue();
        List<Node> r = new ArrayList<>();

        for (Node arg : args) {
            Node simplified = arg.simplify();
            if (simplified instanceof Constant) {
                combined = combine(combined, simplified.evaluate());
            } else {
                r.add(simplified);
            }
        }

        if (!isNeutral(combined)) {
            r.add(new Constant(combined));
        }

        if (r.isEmpty()) {
            return (AbelianGroupOperation) createSameType().addArg(new Constant(0.0));
        }

        if (r.size() == 1) {
            Node single = r.getFirst();
            if (single.getClass() == this.getClass()) {
                return isPositive ? (AbelianGroupOperation) single : (AbelianGroupOperation) single.negate();
            } else {
                return isPositive ? (AbelianGroupOperation) createSameType().addArg(single) : (AbelianGroupOperation) createSameType().addArg(single).negate();
            }
        }

        this.args = r;
        return this;
    }
}