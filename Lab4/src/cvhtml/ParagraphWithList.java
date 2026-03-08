package cvhtml;

import java.io.PrintStream;

public class ParagraphWithList extends Paragraph {
    protected UnorderedList paragraphList = new UnorderedList();

    public ParagraphWithList() {
        super();
    }

    public ParagraphWithList(String content) {
        super(content);
    }

    public ParagraphWithList(UnorderedList paragraphList) {
        super();
        this.paragraphList = paragraphList;
    }

    public ParagraphWithList(String content, UnorderedList paragraphList) {
        super(content);
        this.paragraphList = paragraphList;
    }

    public ParagraphWithList setContent(String content) {
        this.content = content;
        return this;
    }

    public ParagraphWithList addItemToList(ListItem item) {
        paragraphList.addItem(item);
        return this;
    }

    public ParagraphWithList addListItem(String content) {
        return addItemToList(new ListItem(content));
    }

    void writeHTML (PrintStream out) {
        super.writeHTML(out);
        paragraphList.writeHTML(out);
    }
}
