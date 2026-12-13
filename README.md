# Personal Library Manager

- Name: Clark Joseph D. Pasumala
- Section: CSIT227 G7
- Project: OOP 1 Final Project: Personal Library Manager (Java Swing)

Personal Library Manager is a small desktop app for keeping a list of your books and magazines. You can add, edit, search, and remove items, and mark them as lent out or returned so you can quickly see what you have and who is holding it.

![Application Screenshot](docs/screenshot.png)

## Key Features

- **Adding books:** Fill in the title, author, and year, choose a genre from the drop-down menu, and press "Add Book" to display the book in the table immediately.
- **Editing and deleting:** Select a row and press "Edit" to load its details back into the form, update them, and press "Save Edit." Pressing "Delete" shows a confirmation dialog first so nothing is removed by accident.
- **Searching:** Type part of a title or author and press "Search" to filter matching results. "Clear" resets the search box and restores the full list.
- **Borrowing and returning:** "Borrow" asks who is taking the item and marks it as Borrowed, while "Return" marks it as Available again.
- **Validation and details:** If the title or author is empty, or the year is not a number between 1450 and the current year, the app shows an error message and keeps running. Double-clicking a row opens a dialog displaying the full details of that item.

## OOP Architecture

- **Abstraction and Inheritance:** `LibraryItem` is an abstract class containing the fields every item needs: `id`, `title`, `year`, and borrow status. It also declares an abstract `getDetails()` method. `Book` extends it with an author and genre, while `Magazine` extends it with an issue number.
- **Encapsulation:** Every field is `private`, and values only change through constructors and setters. The setters validate input—for example, `setTitle()` rejects an empty title and `setYear()` rejects a year outside 1450 to the current year by throwing an `IllegalArgumentException`.
- **Interface and Polymorphism:** `Borrowable` defines `borrow()`, `returnItem()`, and `isBorrowed()`, and `LibraryItem` implements it. `Book` and `Magazine` each override `getDetails()`. When a row is double-clicked, `MainFrame` calls `getDetails()` on a `LibraryItem`, and Java selects the right implementation for that book or magazine.
- **Separation of Concerns:** The `Library` class holds the `ArrayList<LibraryItem>` and provides `add`, `remove`, `update`, `getAll`, and `search`. `MainFrame` only draws the window and calls those methods, so it never stores its own copy of the data.

![UML Class Diagram](docs/uml.png)

## How to Run

1. Open the `LibraryManager` project in IntelliJ IDEA (JDK 17 or newer).
2. Run `src/com/library/Main.java` to launch the window.

## Reflection

Most of my planning went into `LibraryItem`. Books and magazines both have an ID, title, year, and borrow status, so I wrote those once in the
parent class instead of twice, letting `Book` and `Magazine` add only their own specific fields. Making `Borrowable` an interface helped me
think clearly about what borrowing behavior needs to do. At first I did not fully grasp polymorphism, but it clicked when I double-clicked a row
and the right details appeared for a book or magazine even though the window only knew it had a `LibraryItem`.

Keeping the data separate from the window was the next big idea. `Library` manages the list, while `MainFrame` only displays it and reacts to
clicks. Validation rules for a valid title or year live inside the setters, and the window catches errors to display them in a `JOptionPane`, including catching `NumberFormatException` when the year is not a number. The hardest part for me was managing the table. I looked up
tutorials on YouTube and Google and asked AI for guidance when troubleshooting. After a search, table rows no longer matched the full list, so
selecting a row could pick the wrong item; I fixed this by keeping a separate list of the currently displayed items in the same order as the rows.
The edit button was also tricky because I had to ensure invalid input never overwrote the existing book.

I built the project in small steps: first the model classes, then `Library`, then the window, and finally one button at a time. I tested each step with
valid and invalid input (empty fields, letters in the year, no row selected) before moving on, and made a Git commit after each milestone. The  
UML diagram helped verify that my classes matched my plan, and the screenshot shows the finished app running. Next time, I would plan the
classes on paper before typing any code, because doing so made everything afterward much easier.