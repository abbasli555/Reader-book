package az.library.main;

import az.library.model.Book;
import az.library.model.Reader;
import az.library.service.LibraryService;

public class Main {
    static void main(String[] args) {


        LibraryService library = new LibraryService();

        Book book1 = new Book(1, "English", "Akbar", true);
        Book book2 = new Book(2, "math", "vaali", true);
        Book book3 = new Book(3, "Biology", "dadas", true);

        Reader reader = new Reader(1, "Ali");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.listAvailableBooks();

    }
}
