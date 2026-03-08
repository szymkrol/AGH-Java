import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import static java.awt.BasicStroke.CAP_ROUND;
import static java.awt.BasicStroke.JOIN_MITER;

public class DrawPanel extends JPanel {
    Scene scene = new Scene();
    LSystem ls;

    public DrawPanel(LSystem ls) {
        this.ls = ls;

        setBackground(Color.BLACK);
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setStroke(new BasicStroke(1, CAP_ROUND, JOIN_MITER));
        if (scene.lines.isEmpty()) {
            String commands = ls.rewrite();
            scene.render(commands, ls.getStepLength(), ls.getAngleIncrement(), ls.isAllLetterForward(), ls.getColors());
            System.out.printf("Wygenerowaneo %d linii", scene.lines.size());
        }

        // Wycentruj i wyskaluj obraz
        // Przenieś układ współrzędnych na środek panelu
        g2.translate(getWidth() / 2.0, getHeight() / 2.0);

        // Rotacja - dopasowanie do przykładów
        g2.rotate(-Math.PI / 2);

        // Ustal granice sceny
        Rectangle2D bounds = scene.getBounds();

        // Skalowanie – dopasowanie sceny do panelu z marginesem
        // Zamieniona wysokość i szerokość ze wzgledu na obrót
        int margin = 20;
        double scaleX = (getHeight() - 2.0 * margin) / bounds.getWidth();
        double scaleY = (getWidth() - 2.0 * margin) / bounds.getHeight();
        double scale = Math.min(scaleX, scaleY);

        g2.scale(scale, -scale);

        // Przesunięcie środka sceny do (0, 0)
        double cx = bounds.getCenterX();
        double cy = bounds.getCenterY();
        g2.translate(-cx, -cy);

        // Rysowanie
        for (int i = 0; i < scene.lines.size(); i++) {
            ColoredLine coloredLine = scene.lines.get(i);
            g2.setColor(coloredLine.getC().getColor());
            g2.draw(coloredLine.getLine2D());
        }
    }

    public BufferedImage createBitmap(int width, int height) {
        this.setSize(width, height);

        BufferedImage bi = new BufferedImage(
                width,
                height,
                BufferedImage.TYPE_INT_ARGB
        );
        Graphics2D g2 = bi.createGraphics();

        this.paintComponent(g2);
        g2.dispose();
        return bi;
    }
}