package Lab03;
import java.util.Scanner;

public class InventoryManagementSystem {
    public static void main(String[] args) {
        
        Scanner Gojo = new Scanner(System.in);

        //get N
        System.out.print("Enter the number of items: ");
        int N = Gojo.nextInt();

        //arrray
        Goods[] items = new Goods[N];
        
        //loop
        for(int i=0; i<N; i++){
            System.out.println("Item " + (i+1) + ": ");
            System.out.print("ID: ");
            int ID = Gojo.nextInt();
            Gojo.nextLine();

            System.out.print("Name: ");
            String name = Gojo.nextLine();

            System.out.print("Quantity: ");
            double quantity = Gojo.nextDouble();
            Gojo.nextLine();

            System.out.print("Price per item: ");
            double price = Gojo.nextDouble();
            Gojo.nextLine();

            items[i] = new Goods(ID, name, quantity, price);
        }

        //display
        System.out.println("All items detail: ");
        for(int i=0; i<N; i++){
            System.out.println("Item " + (i+1) + ": ");
            items[i].Calculate();
        }

        Gojo.close();
    }
}
