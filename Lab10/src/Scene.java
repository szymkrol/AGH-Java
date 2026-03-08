import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class Scene {
    List<ColoredLine> lines = new ArrayList<>();

    synchronized void addLine(double x1, double y1, double x2, double y2, Colors c) {
        lines.add(new ColoredLine(new Line2D.Double(x1, y1, x2, y2), c));
    }

    synchronized Rectangle2D getBounds() {
        Rectangle2D bounds = new Rectangle();
        for (ColoredLine line : lines) {
            bounds = bounds.createUnion(line.getLine2D().getBounds());
        }
        return bounds;
    }


    /**
     * Wypełnia lines i colors wykonując polecenia dla żółwia
     *
     * @param commands          - rozwinięte słowo
     * @param step              - wielkość kroku do przodu
     * @param angleIncrement    - wielkość o którą zmienia się kat dla znaków + oraz -
     * @param allLettersForward - czy wszystkie litery powodują przesunięcie żółwia, czy tylko F
     */
    void render(String commands, double step, double angleIncrement, boolean allLettersForward, Map<Character, String> colorsMap) {
        double x = 0; // połozenie żółwia
        double y = 0; // połozenie żółwia
        double angle = 0; // kąt w radianach
        Stack<double[]> stack = new Stack<>(); // stos przechowujący tablice  {x,y,angle}
        lines.clear();
        double initX = 0, initY = 0;
        for (char c : commands.toCharArray()) {
            switch (c) {
                case '+':
                    angle += Math.toRadians(angleIncrement);
                    break;
                case '-':
                    angle -= Math.toRadians(angleIncrement);
                    break;
                case '[':
                    stack.add(new double[]{x, y, angle});
                    break;
                case ']':
                    double[] arr = stack.pop();
                    x = arr[0];
                    y = arr[1];
                    initX = x;
                    initY = y;
                    angle = arr[2];
                    break;
                default:
                    if ((allLettersForward && Character.isAlphabetic(c)) || c == 'F') {
                        x += step * Math.cos(angle);
                        y += step * Math.sin(angle);
                        try {
                            addLine(initX, initY, x, y, Colors.valueOf(colorsMap.get(c)));
                        } catch (NullPointerException _) {
                            addLine(initX, initY, x, y, Colors.WHITE);
                        }
                        initX = x;
                        initY = y;
                    }
                    break;
            }

        }
    }
}