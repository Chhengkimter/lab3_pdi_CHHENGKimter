package Lab03;
import java.util.Scanner;

public class EmployeeSalaryManagement {
    public static void main(String[] args) {
        Scanner Gojo = new Scanner(System.in);

        //get N
        System.out.print("Enter the number of employee: ");
        int N = Gojo.nextInt();

        //array
        Employee[] employees = new Employee[N];

        //get employee detial(loop)
        for(int i=0; i<N; i++){
            System.out.println("Employee " + (i+1) + ": ");
            
            System.out.print("ID: ");
            int ID = Gojo.nextInt();
            Gojo.nextLine();

            System.out.print("Name: ");
            String name = Gojo.nextLine();

            System.out.print("Salary: ");
            double BaseSalary = Gojo.nextDouble();
            Gojo.nextLine();

            employees[i] = new Employee(ID, name, BaseSalary);
        }

        //display
        System.out.println("All employees detials: ");
        for(int i=0; i<N; i++){
            System.out.println("Employee " + (i+1) + ": ");
            employees[i].Calculate();
        }

        Gojo.close();
    }
    
}
