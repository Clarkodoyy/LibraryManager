package com.library.model;

public class Book extends LibraryItem {

    private String author;
    private String genre;

    public Book(int id, String title, int year, String author, String genre) {
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be empty.");
        }
        this.genre = genre;
    }

    @Override
    public String getDetails() {
        String text = "Type: Book\n"
                + "Title: " + getTitle() + "\n"
                + "Author: " + author + "\n"
                + "Year: " + getYear() + "\n"
                + "Genre: " + genre + "\n"
                + "Status: " + getStatus();
        if (isBorrowed()) {
            text = text + " (by " + getBorrowedBy() + ")";
        }
        return text;
    }

    @Override
    public String toString() {
        return getTitle() + " by " + author + " (" + getYear() + ")";
    }
}