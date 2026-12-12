package com.library.model;

public class Magazine extends LibraryItem {

    private int issueNumber;

    public Magazine(int id, String title, int year, int issueNumber) {
        super(id, title, year);
        setIssueNumber(issueNumber);
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber < 1) {
            throw new IllegalArgumentException("Issue number must be 1 or more.");
        }
        this.issueNumber = issueNumber;
    }

    @Override
    public String getDetails() {
        String text = "Type: Magazine\n"
                + "Title: " + getTitle() + "\n"
                + "Issue number: " + issueNumber + "\n"
                + "Year: " + getYear() + "\n"
                + "Status: " + getStatus();
        if (isBorrowed()) {
            text = text + " (by " + getBorrowedBy() + ")";
        }
        return text;
    }

    @Override
    public String toString() {
        return getTitle() + " issue " + issueNumber + " (" + getYear() + ")";
    }
}