package com.library.model;

import java.time.Year;

public abstract class LibraryItem implements Borrowable {

    private int id;
    private String title;
    private int year;
    private boolean borrowed;
    private String borrowedBy;

    public LibraryItem(int id, String title, int year) {
        this.id = id;
        setTitle(title);
        setYear(year);
        this.borrowed = false;
        this.borrowedBy = "";
    }

    public abstract String getDetails();

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        int currentYear = Year.now().getValue();
        if (year < 1450 || year > currentYear) {
            throw new IllegalArgumentException("Year must be between 1450 and " + currentYear + ".");
        }
        this.year = year;
    }

    public String getBorrowedBy() {
        return borrowedBy;
    }

    @Override
    public void borrow(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        this.borrowed = true;
        this.borrowedBy = name.trim();
    }

    @Override
    public void returnItem() {
        this.borrowed = false;
        this.borrowedBy = "";
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }

    public String getStatus() {
        if (borrowed) {
            return "Borrowed";
        }
        return "Available";
    }

    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}