package cvhtml;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.typeadapters.RuntimeTypeAdapterFactory;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class Document {
    protected String title;
    protected Photo photo = new Photo();
    protected List<Section> sections = new ArrayList<>();
    
    public static Document fromJson(String jsonString) {
        RuntimeTypeAdapterFactory<Paragraph> adapter =
                RuntimeTypeAdapterFactory
                        .of(Paragraph.class)
                        .registerSubtype(Paragraph.class)
                        .registerSubtype(ParagraphWithList.class);
        Gson gson = new GsonBuilder().registerTypeAdapterFactory(adapter).create();
        return gson.fromJson(jsonString, Document.class);
    }
    
    public Document() {}

    public Document(String title) {
        this.title = title;
    }

    public Document setTitle(String title) {
        this.title = title;
        return this;
    }

    public Document setPhoto(String photoUrl){
        photo = new Photo(photoUrl);
        return this;
    }

    public Section addSection(String sectionTitle) {
        Section s = new Section(sectionTitle);
        sections.add(s);
        return s;
    }

    public Document addSection(Section s) {
        sections.add(s);
        return this;
    }

    public void writeHTML(PrintStream out) {
        out.print("<!DOCTYPE html>");
        out.print("<html><head><meta charset=\"utf-8\"><title>CV</title></head><body>");
        out.printf("<h1>%s</h1>", title);
        photo.writeHTML(out);
        for(Section s : sections) {
            s.writeHTML(out);
        }
        out.print("</body></html>");
    }

    public String toJson() {
        RuntimeTypeAdapterFactory<Paragraph> adapter = 
                RuntimeTypeAdapterFactory
                        .of(Paragraph.class)
                        .registerSubtype(Paragraph.class)
                        .registerSubtype(ParagraphWithList.class);
        Gson gson = new GsonBuilder().registerTypeAdapterFactory(adapter).setPrettyPrinting().create();
        return gson.toJson(this);
    }
}
