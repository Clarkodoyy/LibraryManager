package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private Library library = new Library();

    private JTextField titleField = new JTextField(15);
    private JTextField authorField = new JTextField(15);
    private JTextField yearField = new JTextField(15);
    private String[] genres = {"Fiction", "Non-Fiction", "Science", "History", "Fantasy", "Mystery", "Other"};
    private JComboBox<String> genreBox = new JComboBox<>(genres);

    private JTextField searchField = new JTextField(15);

    private DefaultTableModel tableModel;
    private JTable table;

    private ArrayList<LibraryItem> shownItems = new ArrayList<>();

    private Book editingBook = null;

    public MainFrame() {
        setTitle("Personal Library Manager");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createTopPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        refreshTable();
    }

    private JPanel createTopPanel() {
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);
        formPanel.add(new JLabel("Year:"));
        formPanel.add(yearField);
        formPanel.add(new JLabel("Genre:"));
        formPanel.add(genreBox);

        JPanel searchPanel = new JPanel(new FlowLayout());
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        searchPanel.add(new JLabel("Search title or author:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        searchButton.addActionListener(e -> refreshTable());
        clearButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
        return topPanel;
    }

    private JScrollPane createTablePanel() {
        String[] columns = {"Title", "Author", "Year", "Genre", "Status"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setAutoCreateRowSorter(true);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    LibraryItem item = getSelectedItem();
                    if (item != null) {
                        JOptionPane.showMessageDialog(MainFrame.this, item.getDetails(),
                                "Item Details", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        return new JScrollPane(table);
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Book");
        JButton addMagazineButton = new JButton("Add Magazine");
        JButton editButton = new JButton("Edit Selected");
        JButton saveButton = new JButton("Save Changes");
        JButton deleteButton = new JButton("Delete");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");

        buttonPanel.add(addButton);
        buttonPanel.add(addMagazineButton);
        buttonPanel.add(editButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);

        addButton.addActionListener(e -> addBook());
        addMagazineButton.addActionListener(e -> addMagazine());
        editButton.addActionListener(e -> startEdit());
        saveButton.addActionListener(e -> saveEdit());
        deleteButton.addActionListener(e -> deleteItem());
        borrowButton.addActionListener(e -> borrowItem());
        returnButton.addActionListener(e -> returnItem());

        return buttonPanel;
    }

    private void refreshTable() {
        shownItems = library.search(searchField.getText());
        tableModel.setRowCount(0);

        for (LibraryItem item : shownItems) {
            if (item instanceof Book) {
                Book book = (Book) item;
                tableModel.addRow(new Object[]{book.getTitle(), book.getAuthor(),
                        book.getYear(), book.getGenre(), book.getStatus()});
            } else {
                tableModel.addRow(new Object[]{item.getTitle(), "-",
                        item.getYear(), "Magazine", item.getStatus()});
            }
        }
    }

    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int modelRow = table.convertRowIndexToModel(row);
        return shownItems.get(modelRow);
    }

    private void clearForm() {
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
        editingBook = null;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void addBook() {
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            Book book = new Book(library.getNextId(), titleField.getText(), year,
                    authorField.getText(), (String) genreBox.getSelectedItem());
            library.add(book);
            refreshTable();
            clearForm();
        } catch (NumberFormatException ex) {
            showError("Year must be a whole number (for example 1999).");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void addMagazine() {
        String issueText = JOptionPane.showInputDialog(this, "Issue number:");
        if (issueText == null) {
            return;
        }
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            int issueNumber = Integer.parseInt(issueText.trim());
            Magazine magazine = new Magazine(library.getNextId(), titleField.getText(), year, issueNumber);
            library.add(magazine);
            refreshTable();
            clearForm();
        } catch (NumberFormatException ex) {
            showError("Year and issue number must be whole numbers.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void startEdit() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!(item instanceof Book)) {
            showError("Only books can be edited.");
            return;
        }
        editingBook = (Book) item;
        titleField.setText(editingBook.getTitle());
        authorField.setText(editingBook.getAuthor());
        yearField.setText(String.valueOf(editingBook.getYear()));
        genreBox.setSelectedItem(editingBook.getGenre());
    }

    private void saveEdit() {
        if (editingBook == null) {
            JOptionPane.showMessageDialog(this, "Select a book first.",
                    "Nothing to Save", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            library.update(editingBook, titleField.getText(), year,
                    authorField.getText(), (String) genreBox.getSelectedItem());
            refreshTable();
            clearForm();
        } catch (NumberFormatException ex) {
            showError("Year must be a whole number (for example 1999).");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void deleteItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Delete \"" + item.getTitle() + "\"?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            library.remove(item);
            if (item == editingBook) {
                clearForm();
            }
            refreshTable();
        }
    }

    private void borrowItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (item.isBorrowed()) {
            showError("This item is already borrowed.");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Borrower's name:");
        if (name == null) {
            return;
        }
        try {
            item.borrow(name);
            refreshTable();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void returnItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!item.isBorrowed()) {
            showError("This item is not borrowed.");
            return;
        }
        item.returnItem();
        refreshTable();
    }
}