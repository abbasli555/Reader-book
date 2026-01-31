package az.library.model;

public class Book {
    private int id;
    private String title;
    private String author;
    private boolean available;

    public Book(int id, String title, String author, boolean available){
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = available;
    }

    public boolean isAvailable(){
        return available;
    }

    public void borrow(){
        if (available){
            available = false;
        }
        else{
            System.out.println("kitab artiq goturulub");
        }
    }

    public void printInfo(){
        System.out.println("id: " + id);
        System.out.println("Basliq: " + title);
        System.out.println("muellif " + author);
        System.out.println("elcatanliq " + available);
    }




}
