package cvhtml;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

import static org.junit.jupiter.api.Assertions.*;

class UnorderedListTest {

    @Test
    void writeHTMLEmpty() {
        String content = "";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        UnorderedList p = new UnorderedList();
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<ul></ul>", result);
    }

    @Test
    void writeHTMLE() {
        String content = "dasjdasldda __ !#421 @jsdhaskjd";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        UnorderedList p = new UnorderedList();
        p.addItem(new ListItem(content));
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<ul><li>" + content + "</li></ul>", result);
    }
}