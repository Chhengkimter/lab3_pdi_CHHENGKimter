package Lab03;
import java.util.Scanner;

public class TempuratureConversion {
    public static void main(String[] args) {
        Scanner Gojo = new Scanner(System.in);

        //get number of cities
        System.out.print("Enter the number of city: ");
        int N = Gojo.nextInt();
        Gojo.nextLine();
        
        Tempurature[] cities = new Tempurature[N];

        //loop arrays cities
        for(int i=0; i<N; i++) {
            System.out.println("City " + (i+1) + ": ");

            System.out.println("Enter the name of the city: ");
            String name = Gojo.nextLine();
            
            System.out.println("Enter the temperature in Celsius: ");
            double celsius = Gojo.nextDouble();

            Gojo.nextLine();
            
            cities[i] = new Tempurature(name, celsius);
        }

        //display
        System.out.println("All cities: tempurature detials:");
        for(int i=0; i<N; i++) {
            System.out.println("City " + (i+1) + ": ");
            cities[i].Convert();
        }

        Gojo.close();
    }
}
