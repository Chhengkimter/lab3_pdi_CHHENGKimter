package Lab03;
import java.util.Scanner;
public class SimpleBankingSystem {
    public static void main(String[] args) {

        Scanner Gojo = new Scanner(System.in);

        //get N
        System.out.print("Enter the number of customer: ");
        int N = Gojo.nextInt();

        //array
        Customer[] customers = new Customer[N];

        //loop (dun forget get balance)
        for(int i=0; i<N; i++){
            System.out.println("Customer " + (i+1) + ": ");

            System.out.print("Account Number: ");
            int account = Gojo.nextInt();
            Gojo.nextLine();

            System.out.print("Name: ");
            String name = Gojo.nextLine();

            System.out.print("Balance: ");
            double balance = Gojo.nextDouble();
            Gojo.nextLine();

            customers[i] = new Customer(account, name, balance);
        }

        //display
        for(int i=0; i<N; i++){
            System.out.println("Customer " + (i+1) + ": ");
            customers[i].Process(Gojo);
        }

        for(int i=0; i<N; i++) {
            customers[i].Display();
        }

        Gojo.close();
    }
}
