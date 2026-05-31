package bg.tu_varna.sit.f24621727.task1.zad1;

public class Book {
    private Long id;
    private String title;
    private String author;
    private Genre genre;
    private String cover;
    private boolean available;
    private String description;

    public Book(String title, String author, Genre genre, String cover, boolean available, String description) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.cover = cover;
        this.available = available;
        this.description = description;
    }

    public Book(Long id,String title, String author, Genre genre, String cover, boolean available, String description) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.cover = cover;
        this.available = available;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public Genre getGenre() {
        return genre;
    }
    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public String getCover() {
        return cover;
    }
    public void setCover(String cover) {
        this.cover = cover;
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

    @Override
    public String toString() {
        return  title + author;
    }
}