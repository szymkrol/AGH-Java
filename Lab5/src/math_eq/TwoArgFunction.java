package math_eq;

abstract public class TwoArgFunction extends Function {
    Node arg_l, arg_r;

    public TwoArgFunction(Node arg_l, Node arg_r) {
        this.arg_l = arg_l;
        this.arg_r = arg_r;
    }
}
