package Lab03;
import java.util.Scanner; 

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner Gojo = new Scanner(System.in);

        //Get number of books
        System.out.print("Enter the number of books: ");
        int N = Gojo.nextInt();
      
        //Create an array of books
        Book[] Library = new Book[N];
        double totalPrice = 0;

        //Get book details
        for (int i = 0; i < N; i++) {
            System.out.println("Book " + (i + 1) + ":");
            
            System.out.print("ID: ");
            int ID = Gojo.nextInt();
            Gojo.nextLine(); 

            System.out.print("Title: ");
            String title = Gojo.nextLine();

            System.out.print("Author: ");
            String author = Gojo.nextLine();

            System.out.print("Price: ");
            double price = Gojo.nextDouble();
            Gojo.nextLine(); 

            Library[i] = new Book(ID, title, author, price);
            totalPrice += price;
        }

        //Display details of books
        System.out.println("Details of books:");
        for (int i = 0; i < N; i++) {
            Library[i].displayBookInfo();
        }

        //average price
        double averagePrice = totalPrice / N;
        System.out.println("Average price of books: " + averagePrice);
          
        Gojo.close();

    }
}
