package Lab03;

import java.util.Scanner;

public class StudentGradesCalculation {
    public static void main(String[] args) {
        
        Scanner Gojo = new Scanner(System.in);
        
        //get N
        System.out.print("Enter the number of student: ");
        int N = Gojo.nextInt();

        //arrays
        Grade[] students = new Grade[N];

        //loop
        for(int i=0; i<N; i++){
            System.out.println("Student " + (i+1) + ": ");            

            System.out.print("ID: ");
            int ID = Gojo.nextInt();
            Gojo.nextLine();

            System.out.print("Name: ");
            String name = Gojo.nextLine();

            System.out.print("Score1: ");
            double score1 = Gojo.nextDouble();
            Gojo.nextLine();

            System.out.print("Score2: ");
            double score2 = Gojo.nextDouble();
            Gojo.nextLine();

            System.out.print("Score3: ");
            double score3 = Gojo.nextDouble();
            Gojo.nextLine();

            System.out.print("Score4: ");
            double score4 = Gojo.nextDouble();
            Gojo.nextLine(  );

            System.out.print("Score5: ");
            double score5 = Gojo.nextDouble();
            Gojo.nextLine();

            students[i] = new Grade(ID, name, score1, score2, score3, score4, score5);

        }

        //display
        for(int i=0; i<N; i++){
            System.out.println("Student " + (i+1) + ": ");
            students[i].Calculate();            
        }

        Gojo.close();
    }
}
