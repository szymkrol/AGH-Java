import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    static void main() throws IOException {
//        drawer("christmas-tree.json");
        saveLSystemAsImage("sierpinski-triangles.json", "SierpinskiTriangles.png", 1920, 1080);
    }

    static void sierpinski() throws IOException {
        LSystem ls = new LSystem();
        ls.setName("Sierpinski's triangles");
        ls.setAxiom("F-G-G");
        ls.addRule('F', "F-G+F+G-F");
        ls.addRule('G', "GG");
        ls.setStepLength(6);
        ls.setAngleIncrement(120);
        ls.setIterations(5);
        ls.setAllLetterForward(true);
        ls.addColorForLetter('F', Colors.BLUE);
        ls.addColorForLetter('G', Colors.WHITE);

        String js = ls.toJson();
        new PrintStream("sierpinski-triangles.json", StandardCharsets.UTF_8).append(js);
    }

    static void sierpinskiCarpet() throws IOException {
        LSystem ls = new LSystem();
        ls.setName("Sierpinski's carpet");
        ls.setAxiom("F");
        ls.addRule('F', "FFF[+FFF+FFF+FFF]");
        ls.setStepLength(6);
        ls.setAngleIncrement(90);
        ls.setIterations(5);
        ls.addColorForLetter('F', Colors.WHITE);

        String js = ls.toJson();
        new PrintStream("sierpinski-carpet.json", StandardCharsets.UTF_8).append(js);
    }

    static void kochSnowflake() throws IOException {
        LSystem ls = new LSystem();
        ls.setName("Koch's snowflake");
        ls.setAxiom("F++F++F");
        ls.addRule('F', "F-F++F-F");
        ls.setStepLength(6);
        ls.setAngleIncrement(60);
        ls.setIterations(5);
        ls.addColorForLetter('F', Colors.WHITE);

        String js = ls.toJson();
        new PrintStream("koch-snowflake.json", StandardCharsets.UTF_8).append(js);
    }

    static void colorfulKochSnowflake() throws IOException {
        LSystem ls = new LSystem();
        ls.setName("Koch's snowflake");
        ls.setAxiom("F++G++F");
        ls.addRule('F', "F-G++G-F");
        ls.addRule('G', "G-F++F-G");
        ls.setStepLength(6);
        ls.setAngleIncrement(60);
        ls.setIterations(4);
        ls.addColorForLetter('F', Colors.CYAN);
        ls.addColorForLetter('G', Colors.BLUE);

        String js = ls.toJson();
        new PrintStream("colorful-koch-snowflake.json", StandardCharsets.UTF_8).append(js);
    }

    static void aBush() throws IOException {
        LSystem ls = new LSystem();
        ls.setName("A Bush");
        ls.setAxiom("X");
        ls.addRule('F', "FF");
        ls.addRule('X', "F[+X]F[-X]+X");
        ls.setStepLength(6);
        ls.setAngleIncrement(180 / 9);
        ls.setIterations(8);
        ls.addColorForLetter('F', Colors.GREEN);
        ls.addColorForLetter('X', Colors.RED);

        String js = ls.toJson();
        new PrintStream("a-bush.json", StandardCharsets.UTF_8).append(js);
    }

    static void christmasTree() throws IOException {
        LSystem ls = new LSystem();
        ls.setName("Christmas Tree");
        ls.setAxiom("W+N--G+W--WHK--WHM");
        ls.addRule('K', "++L--WHHK--WHHM--L--");
        ls.addRule('M', "");
        ls.addRule('W', "WH");
        ls.addRule('N', "C");
        ls.addRule('C', "FZ-A+");
        ls.addRule('A', "B");
        ls.addRule('B', "BFZ");
        ls.addRule('G', "F");
        ls.addRule('F', "FZ");
        ls.setStepLength(6);
        ls.setAngleIncrement(60);
        ls.setIterations(5);  // Działa dla przynajmniej 3 iteracji
        ls.addColorForLetter('G', Colors.RED);
        ls.addColorForLetter('F', Colors.RED);
        ls.addColorForLetter('H', Colors.GREEN);
        ls.addColorForLetter('M', Colors.GREEN);
        ls.addColorForLetter('L', Colors.YELLOW);
        ls.addColorForLetter('K', Colors.GREEN);
        ls.addColorForLetter('W', Colors.GREEN);
        ls.addColorForLetter('Z', Colors.RED);
        ls.addColorForLetter('B', Colors.RED);

        String js = ls.toJson();
        new PrintStream("christmas-tree.json", StandardCharsets.UTF_8).append(js);
    }


    static void drawer(String filePath) throws IOException {
        LSystem ls = LSystem.fromJson(Files.readString(Paths.get(filePath)));
        DrawPanel panel = new DrawPanel(ls);

        JFrame frame = new JFrame(ls.getName());
        frame.setContentPane(panel);
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setResizable(true);
        frame.setVisible(true);
        panel.paintComponent(frame.getGraphics());
    }

    public static void saveLSystemAsImage(String sourceFilePath, String destFilePath, int width, int height) throws IOException {
        LSystem ls = LSystem.fromJson(Files.readString(Paths.get(sourceFilePath)));
        DrawPanel drawPanel = new DrawPanel(ls);
        BufferedImage image = drawPanel.createBitmap(width, height);
        File outputFile = new File(destFilePath);
        ImageIO.write(image, "PNG", outputFile);
    }
}
