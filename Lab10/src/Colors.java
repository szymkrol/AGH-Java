import java.awt.*;

public enum Colors {
    RED("RED", new Color(255, 0, 0)),
    GREEN("GREEN", new Color(0, 255, 0)),
    BLUE("BLUE", new Color(0, 0, 255)),
    BLACK("BLACK", new Color(0, 0, 0)),
    WHITE("WHITE", new Color(255, 255, 255)),
    YELLOW("YELLOW", new Color(253, 249, 0)),
    PURPLE("PURPLE", new Color(208, 0, 255)),
    CYAN("CYAN", new Color(0x00FFC7));

    private final String text;
    private final Color c;

    Colors(String text, Color c) {
        this.text = text;
        this.c = c;
    }

    static Colors forString(String s) {
        return valueOf(s);
    }

    public String toString() {
        return text;
    }

    public Color getColor() {
        return c;
    }
}
