package az.library.model;

public class Reader {
    private int id;
    private String name;
    private Book[] borrowedBooks = new Book[3];
    public int count = 0;

    public Reader(int id, String name){
        this.id = id;
        this.name = name;
    }

    public void borrowBook(Book book) {
        if (count == 3) {
            System.out.println("maksimum 3 kitab goturme olar");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("kitabi goturmek olmaz");
        }
        book.borrow();
        borrowedBooks[count++] = book;
    }
    public void printBorrowedBooks(){
        for (int i = 0; i < count; i++){
            borrowedBooks[i].printInfo();
        }
    }
}
