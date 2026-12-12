package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;

import java.util.ArrayList;

public class Library {

    private ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public int getNextId() {
        int id = nextId;
        nextId++;
        return id;
    }

    public void add(LibraryItem item) {
        items.add(item);
    }

    public void remove(LibraryItem item) {
        items.remove(item);
    }

    public void update(Book book, String title, int year, String author, String genre) {
        new Book(book.getId(), title, year, author, genre);
        book.setTitle(title);
        book.setYear(year);
        book.setAuthor(author);
        book.setGenre(genre);
    }

    public ArrayList<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();
        String key = keyword.trim().toLowerCase();

        for (LibraryItem item : items) {
            boolean found = item.getTitle().toLowerCase().contains(key);

            if (item instanceof Book) {
                Book book = (Book) item;
                if (book.getAuthor().toLowerCase().contains(key)) {
                    found = true;
                }
            }

            if (found) {
                results.add(item);
            }
        }
        return results;
    }
}