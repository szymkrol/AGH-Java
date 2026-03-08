package cvhtml;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.Assert.*;

class DocumentTest {
    int countSeqByRegexFind(String input, String seq) {
        Matcher matcher = Pattern.compile(Pattern.quote(seq)).matcher(input);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    @org.junit.jupiter.api.Test
    void writeHTML() {
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        Document cv = new Document("Jana Kowalski - CV");
        cv.setPhoto("https://upload.wikimedia.org/wikipedia/commons/thumb/7/71/Calico_tabby_cat_-_Savannah.jpg/1200px-Calico_tabby_cat_-_Savannah.jpg");
        cv.addSection("Wykształcenie")
                .addParagraph("2000-2005 Przedszkole im. Królewny Snieżki w ...")
                .addParagraph("2006-2012 SP7 im Ronalda Regana w ...")
                .addParagraph(
                        new ParagraphWithList().setContent("Kursy")
                                .addListItem("Języka Angielskiego")
                                .addListItem("Języka Hiszpańskiego")
                                .addListItem("Szydełkowania")
                );
        cv.addSection("Umiejętności")
                .addParagraph(
                        new ParagraphWithList().setContent("Znane technologie")
                                .addListItem("C")
                                .addListItem("C++")
                                .addListItem("Java")
                );
        cv.writeHTML(ps);
        String result = null;
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals(countSeqByRegexFind(result, "<.+>"), countSeqByRegexFind(result, "</,+>"));
        assertTrue(result.contains("<html>"));
        assertTrue(result.contains("</body>"));
    }

    @org.junit.jupiter.api.Test
    void jsons() {
        Document cv = new Document("Jana Kowalski - CV");
        cv.setPhoto("https://upload.wikimedia.org/wikipedia/commons/thumb/7/71/Calico_tabby_cat_-_Savannah.jpg/1200px-Calico_tabby_cat_-_Savannah.jpg");
        cv.addSection("Wykształcenie")
                .addParagraph("2000-2005 Przedszkole im. Królewny Snieżki w ...")
                .addParagraph("2006-2012 SP7 im Ronalda Regana w ...")
                .addParagraph(
                        new ParagraphWithList().setContent("Kursy")
                                .addListItem("Języka Angielskiego")
                                .addListItem("Języka Hiszpańskiego")
                                .addListItem("Szydełkowania")
                );
        cv.addSection("Umiejętności")
                .addParagraph(
                        new ParagraphWithList().setContent("Znane technologie")
                                .addListItem("C")
                                .addListItem("C++")
                                .addListItem("Java")
                );
        Document newCv = Document.fromJson(cv.toJson());

        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        cv.writeHTML(ps);
        String result1 = null, result2 = null;
        try {
            result1 = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        os.reset();
        newCv.writeHTML(ps);
        try {
            result2 = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals(result1, result2);
    }

    @org.junit.jupiter.api.Test
    void jsonsListParagraph() {
        Document cv = new Document("T");
        cv.addSection("S1")
                .addParagraph("P1")
                .addParagraph(
                        new ParagraphWithList().setContent("P2")
                                .addListItem("E1")
                                .addListItem("E2")
                );
        Document newCv = Document.fromJson(cv.toJson());
        String json1 = cv.toJson();
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(os);
        String result = null;
        newCv.writeHTML(ps);
        String json2 = newCv.toJson();
        try {
            result = os.toString("ISO-8859-2");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        assertEquals("<!DOCTYPE html><html><head><meta charset=\"utf-8\"><title>CV</title></head><body><h1>T</h1><img src=\"null\" alt=\"Smiley face\" height=\"42\" width=\"42\"/>\n" +
                "<h2>S1</h2><p>P1</p><p>P2</p><ul><li>E1</li><li>E2</li></ul></body></html>", result);
        assertEquals(json1, json2);
    }


}