package cvhtml;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

import static org.junit.jupiter.api.Assertions.*;

class ParagraphTest {

    @Test
    void writeHTMLEmptyContent() {
        String content = "";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        Paragraph p = new Paragraph(content);
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<p></p>", result);
    }

    @Test
    void writeHTMLWithContent() {
        String content = "sth!dsadas _@dsa  ";
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        Paragraph p = new Paragraph(content);
        p.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<p>" + content + "</p>", result);
    }
}