package cvhtml;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

import static org.junit.jupiter.api.Assertions.*;

class ListItemTest {

    @Test
    void writeHTMLEmpty() {
        String content = "";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        ListItem p = new ListItem(content);
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<li>" + content + "</li>", result);
    }

    @Test
    void writeHTML() {
        String content = "qwsdfvbnjk4567$%^&*(( *&; sda";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        ListItem p = new ListItem(content);
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<li>" + content + "</li>", result);
    }
}