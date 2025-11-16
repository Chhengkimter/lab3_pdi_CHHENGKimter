package Lab03;

public class Employee {

    String name;
    int ID;
    double BaseSalary;

    //contructor 
    public Employee(int ID, String name, double BaseSalary) {
        this.ID = ID;
        this.name = name;
        this.BaseSalary = BaseSalary;
    }

    //methods
    public void Calculate() {
        double Gross = BaseSalary + (BaseSalary * 0.2) + (BaseSalary * 0.1);
        System.out.println("Employee ID: " + ID);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + BaseSalary);
        System.out.println("Gross Salary: " + Gross);
    }

}
