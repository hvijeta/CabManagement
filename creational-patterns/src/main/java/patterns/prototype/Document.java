package patterns.prototype;

/**
 * PROTOTYPE — "Photocopy an existing document."
 *
 * Problem:  Creating from scratch is expensive or complex; you have a good template.
 * Trick:    Clone an existing object and tweak the copy.
 *
 * Memory hook: Ctrl+C, Ctrl+V — copy a sheep, paste another sheep.
 */
public class Document implements Cloneable {
    private String title;
    private String content;
    private String author;

    public Document(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
    }

    // Shallow copy — fine for simple fields (String is immutable anyway)
    @Override
    public Document clone() {
        try {
            return (Document) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Cloneable is implemented", e);
        }
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Document{title='" + title + "', content='" + content + "', author='" + author + "'}";
    }
}
