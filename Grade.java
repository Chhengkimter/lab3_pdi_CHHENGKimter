package Lab03;

public class Grade {

    //variable
    int ID;
    String name;
    double score1, score2, score3, score4, score5;

    //constructor
    public Grade(int ID, String name, double score1, double score2, double score3, double score4, double score5) {
        this.ID = ID;
        this.name = name;
        this.score1 = score1;
        this.score2 = score2;
        this.score3 = score3;
        this.score4 = score4;
        this.score5 = score5;
    }

    //method
    public void Calculate(){
        double total = this.score1 + this.score2 + this.score3 + this.score4 + this.score5;
        double average = total / 5.0;
        System.out.println("ID: " + this.ID);
        System.out.println("Name: " + this.name);
        System.out.println("Score 1: " + this.score1);
        System.out.println("Score 2: " + this.score2);
        System.out.println("Score 3: " + this.score3);
        System.out.println("Score 4: " + this.score4);
        System.out.println("Score 5: " + this.score5);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);

        if(average<0.0 || average>100.0){
            System.out.println("Invalid input!");
        } else {
            if(average >= 90.0) System.out.println("Grade: A");
            else if(average >= 75.0) System.out.println("Grade: B");
            else if(average >= 50.0) System.out.println("Grade: C");
            else System.out.println("Grade: F");
        }

    }
    
}
