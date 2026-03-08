import java.awt.geom.Line2D;

public class ColoredLine {
    Line2D line2D;
    Colors c;

    public ColoredLine(Line2D line2D, Colors c) {
        this.line2D = line2D;
        this.c = c;
    }

    public Line2D getLine2D() {
        return line2D;
    }

    public Colors getC() {
        return c;
    }
}
