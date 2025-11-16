package Lab03;

public class Book {
    int ID;
    String title;
    String author;
    double price;
    
    //constructor
    public Book(int ID, String title, String author, double price){
        this.ID = ID;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    //methods
    public void displayBookInfo() {
        System.out.println("ID: " + this.ID);
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Price: " + this.price);
    }
}
