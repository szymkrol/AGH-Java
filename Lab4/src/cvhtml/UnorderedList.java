package cvhtml;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class UnorderedList {
    protected List<ListItem> listOfItems = new ArrayList<>();

    public UnorderedList() {}

    public UnorderedList addItem(ListItem item) {
        listOfItems.add(item);
        return this;
    }

    void writeHTML(PrintStream out) {
        out.print("<ul>");
        for (ListItem item : listOfItems) {
            item.writeHTML(out);
        }
        out.print("</ul>");
    }
}
