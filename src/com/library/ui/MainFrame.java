package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private Library library = new Library();

    private JTextField titleField = new JTextField(15);
    private JTextField authorField = new JTextField(15);
    private JTextField yearField = new JTextField(15);
    private String[] genres = {"Fiction", "Non-Fiction", "Science", "History", "Fantasy", "Mystery", "Other"};
    private JComboBox<String> genreBox = new JComboBox<>(genres);

    private DefaultTableModel tableModel;
    private JTable table;

    private ArrayList<LibraryItem> shownItems = new ArrayList<>();

    public MainFrame() {
        setTitle("Personal Library Manager");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createTopPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);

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

        return formPanel;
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

        return new JScrollPane(table);
    }

    private void refreshTable() {
        shownItems = library.getAll();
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
}