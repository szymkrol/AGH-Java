package math_eq;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    static void main() {
        buildAndPrint();
//        buildAndEvaluate();
        test();
        fractions();
        Variable x = new Variable("x");
        Node exp = new Sum()
                .add(1, new Power(x, new Constant(3)))
                .add(-2, x);
        System.out.print(BisectionSolver.solve(exp, x, -1, 1));
//        defineCircle();
    }

    static void buildAndPrint() {
        Variable x = new Variable("x");
        Node exp = new Sum()
                .add(2.1, new Power(x, new Constant(3)))
                .add(new Power(new Sum().add(x).add(5).negate(), new Constant(2)).negate())
                .add(-2, x)
                .add(-7)
                .add(-1)
                .add(new Sum(new Constant(1), new Constant(10)).add(x))
                .simplify();
        System.out.println(exp.toString());
    }

    static void buildAndEvaluate() {
        Variable x = new Variable("x");
        Node exp = new Sum()
                .add(new Power(x, new Constant(3)))
                .add(-2, new Power(x, new Constant(2)))
                .add(-1, x)
                .add(2);
        for (double v = -5; v < 5; v += 0.1) {
            x.setValue(v);
            System.out.printf(Locale.US, "f(%f)=%f\n", v, exp.evaluate());
        }
    }

    static void test() {
        Variable x = new Variable("x");
        Node exp = new Sum()
                .add(new Prod(new Sum(x, new Constant(5)), new Constant(3)))
                .add(new Constant(5));
        System.out.println(exp.toString());

    }

    static void fractions() {
        Variable y = new Variable("y");
        Node exp = new Prod()
                .mul(new Sum().add(y).add(5))
                .mul(new Power(new Sum(new Constant(5), new Power(y, new Constant(2))).negate(), new Constant(-1)).negate());
        System.out.println(exp.toString());

    }

    static void defineCircle() {
        Variable x = new Variable("x");
        Variable y = new Variable("y");
        Node circle = new Sum()
                .add(new Power(x, new Constant(2)))
                .add(new Power(y, new Constant(2)))
                .add(8, x)
                .add(4, y)
                .add(16);
        System.out.println(circle.toString());
        List<Pair> pairs = new ArrayList<>();

        while (pairs.size() < 100) {
            double xv = 20 * (Math.random() - .5);
            double yv = 20 * (Math.random() - .5);
            x.setValue(xv);
            y.setValue(yv);
            double fv = circle.evaluate();
            if (fv <= 0) {
                pairs.add(new Pair(xv, yv));
            }
        }
        for (Pair p : pairs) {
            System.out.printf("(%f, %f)\n", p.l, p.r);
        }
    }

}
