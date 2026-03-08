package cvhtml;

import java.io.PrintStream;

public class ListItem {
    protected String content;

    public ListItem() {}

    public ListItem(String content) {
        this.content = content;
    }

    public ListItem setContent(String content) {
        this.content = content;
        return this;
    }

    void writeHTML(PrintStream out) {
        out.printf("<li>%s</li>", content);
    }
}
