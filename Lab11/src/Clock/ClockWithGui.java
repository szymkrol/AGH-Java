package Clock;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.time.LocalTime;

import static java.awt.BasicStroke.CAP_ROUND;
import static java.awt.BasicStroke.JOIN_MITER;

public class ClockWithGui extends JPanel {
    ClockWithGui() {
        super();
        ClockThread thread = new ClockThread();
        thread.start();
        setOpaque(false);  // Żeby zniknął ślad starego rysunku
    }
    LocalTime time = LocalTime.now();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Clock");
        frame.setContentPane(new ClockWithGui());
        frame.setSize(700, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setVisible(true);
    }

    public void paintComponent(Graphics g){
        Graphics2D g2d=(Graphics2D)g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.translate(getWidth()/2,getHeight()/2);
        g2d.setStroke(new BasicStroke(3, CAP_ROUND,JOIN_MITER));

        for(int i=1;i<13;i++){
            AffineTransform at = new AffineTransform();
            at.rotate(2*Math.PI/12*i);
            Point2D src = new Point2D.Float(0,-120);
            Point2D trg = new Point2D.Float();
            at.transform(src,trg);
            g2d.drawString(Integer.toString(i),(int)trg.getX(),(int)trg.getY());
        }
        double hour = time.getHour()%12;
        double minute = time.getMinute();
        double second = time.getSecond();
        g2d.setStroke(new BasicStroke(5, CAP_ROUND, JOIN_MITER));
        g2d.drawOval(-128, -135, 260, 260);
        g2d.fillOval(-5, -5, 10, 10);
        AffineTransform saveAT = g2d.getTransform();
        g2d.rotate((hour+minute/60)*Math.PI/6);
        g2d.drawLine(0,0,0,-80);
        g2d.setTransform(saveAT);
        g2d.rotate(minute*Math.PI/30);
        g2d.setStroke(new BasicStroke(3, CAP_ROUND, JOIN_MITER));
        g2d.drawLine(0,0,0,-100);
        g2d.setTransform(saveAT);
        g2d.rotate(second*Math.PI/30);
        g2d.setColor(new Color(255, 0, 0));
        g2d.drawLine(0,0,0,-100);
        g2d.setTransform(saveAT);
    }

    class ClockThread extends Thread{
        @Override
        public void run() {
            for(;;){
                time = LocalTime.now();
                System.out.printf("%02d:%02d:%02d\n",time.getHour(),time.getMinute(),time.getSecond());

                try {
                    sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                repaint();
            }
        }

    }

}
