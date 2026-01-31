package az.library.service;

import az.library.model.Book;

public class LibraryService {
    private Book[] books = new Book[5] ;
    static int totalBooks = 0;

    public void addBook(Book book){
        if (totalBooks < 3 ){
            books[totalBooks++] = book;
        }
    }

    public void listAvailableBooks(){
        for (int i = 0; i < totalBooks; i++){
            if (books[i].isAvailable()){
                books[i].printInfo();
            }
        }
    }
}
