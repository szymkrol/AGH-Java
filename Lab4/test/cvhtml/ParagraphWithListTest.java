package cvhtml;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

import static org.junit.jupiter.api.Assertions.*;

class ParagraphWithListTest {

    @Test
    void writeHTMLEmpty() {
        String content = "";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        ParagraphWithList p = new ParagraphWithList(content);
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<p></p><ul></ul>", result);
    }

    @Test
    void writeHTMLEmptyList() {
        String content = "dasjdasldda __ !#421 @jsdhaskjd";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        ParagraphWithList p = new ParagraphWithList(content);
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<p>" + content + "</p><ul></ul>", result);
    }

    @Test
    void writeHTMLEmptyContent() {
        String content = "dasjdasldda __ !#421 @jsdhaskjd";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        ParagraphWithList p = new ParagraphWithList("");
        p.addListItem(content);
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<p></p><ul><li>" + content + "</li></ul>", result);
    }

    @Test
    void writeHTML() {
        String content = "dasjdasldda __ !#421 @jsdhaskjd";
        String item1 = "dasda";
        String item2 = "dsadasdwpmkn d;";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        ParagraphWithList p = new ParagraphWithList(content);
        p.addListItem(item1);
        p.addItemToList(new ListItem(item2));
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<p>" + content + "</p><ul><li>" + item1 + "</li><li>" + item2 + "</li></ul>", result);
    }


}