package cvhtml;

import java.io.PrintStream;

public class Paragraph {
    protected String content;

    public Paragraph() {}

    public Paragraph(String content) {
        this.content = content;
    }

    public Paragraph setContent(String content) {
        this.content = content;
        return this;
    }

    void writeHTML(PrintStream out) {
        out.printf("<p>%s</p>", content);
    }
}
