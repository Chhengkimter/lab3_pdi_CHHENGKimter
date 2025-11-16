package Lab03;
import java.util.Scanner;
public class Customer {

    int account;
    String name;
    double balance;

    //constructor
    public Customer(int account, String name, double balance) {
        this.account = account;
        this.name = name;
        this.balance = balance;
    }

    //methods 
    public void Process(Scanner Gojo) {
        
        System.out.println("Enter the amount you want to deposit: ");
  
        double AmountDeposit = Gojo.nextDouble();
        this.balance += AmountDeposit;
        System.out.println("Updated balance: " + this.balance);

        System.out.println("Enter the amount you want to withdraw: ");
        double AmountWithdraw = Gojo.nextDouble();
        
        if (AmountWithdraw > this.balance) {
            System.out.println("Insufficient balance!");
            return;
        } else {
            this.balance -= AmountWithdraw;
        }
        System.out.println("Updated balance: " + this.balance);

    }

    public void Display() {
        System.out.println("Customers updated account details:");
        System.out.println("Account Number: " + this.account);
        System.out.println("Name: " + this.name);
        System.out.println("Balance: " + this.balance);
        
    }
}
