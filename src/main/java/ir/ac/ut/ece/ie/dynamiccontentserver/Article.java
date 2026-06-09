package ir.ac.ut.ece.ie.dynamiccontentserver;

import java.time.LocalDateTime;
import java.util.List;

public class Article {

    private String title;
    private String abstractText;
    private String content;
    private LocalDateTime uploadTime;
    private List<String> references;

    public Article(String title, String abstractText, String content, List<String> references) {
        this.title = title;
        this.abstractText = abstractText;
        this.content = content;
        this.references = references;
        this.uploadTime = LocalDateTime.now();
    }

    public String getTitle() { return title; }

    public String getAbstractText() { return abstractText; }

    public String getContent() { return content; }

    public LocalDateTime getUploadTime() { return uploadTime; }

    public List<String> getReferences() { return references; }

    public int getReferenceCount() { return references.size(); }
}
