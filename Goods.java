package Lab03;

public class Goods {

    int ID;
    String name;
    double quantity;
    double price;

    //constructor
    public Goods(int ID, String name, double quantity, double price) {
        this.ID = ID;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    //method
    public void Calculate() {
        double total = this.quantity * this.price;
        System.out.println("ID: " + this.ID);
        System.out.println("Name: " + this.name);
        System.out.println("Quantity: " + this.quantity);
        System.out.println("Price: " + this.price);
        System.out.println("Total: " + total);
    }
    
}
