package model;

public class Book {

    private int id;
    private String title;
    private String author;
    private int publishYear;
    private String category;
    private boolean available;

    // ✅ thêm trường mô tả sách
    private String description;

    public Book() {
    }

    public Book(int id, String title, String author, int publishYear,
                String category, boolean available, String description) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
        this.category = category;
        this.available = available;
        this.description = description;
    }


    public Book(int id, String title, String author, int publishYear,
                String category, boolean available) {
        this(id, title, author, publishYear, category, available, null);
    }


    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublishYear() {
        return publishYear;
    }
    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
