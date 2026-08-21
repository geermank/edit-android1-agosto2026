package ar.com.educacionit.editclase1;

public class Book {

    private String title;
    private String author;
    private boolean favorite;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.favorite = false;
    }

    public Book(String title, String author, boolean favorite) {
        this.title = title;
        this.author = author;
        this.favorite = favorite;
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

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }
}
