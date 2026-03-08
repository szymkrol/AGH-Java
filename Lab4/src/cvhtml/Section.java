package cvhtml;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class Section {
    protected String title;
    protected List<Paragraph> paragraphs = new ArrayList<>();

    public Section() {}

    public Section(String title) {
        this.title = title;
    }

    public Section setTitle(String title) {
        this.title = title;
        return this;
    }

    public Section addParagraph(String paragraphText) {
        paragraphs.add(new Paragraph(paragraphText));
        return this;
    }

    public Section addParagraph(Paragraph p) {
        paragraphs.add(p);
        return this;
    }

    void writeHTML(PrintStream out) {
        out.printf("<h2>%s</h2>", title);
        for (Paragraph p : paragraphs) {
            p.writeHTML(out);
        }
    }
}
