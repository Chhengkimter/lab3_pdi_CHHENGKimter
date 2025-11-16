package Lab03;

import java.util.ArrayList;
import java.util.List;

public class StudentTest {
public static void main(String[] args) {
    
    Student student1 = new Student("Both", 2857725, "SE");
    Student student2 = new Student("Kimter", 2024007, "SE");
    Student student3 = new Student("Oudom", 894772, "SE");
    Student student4 = new Student("Roth", 894772, "SE");
    Student student5 = new Student("Rith", 894772, "SE");

    List<Student> Students = new ArrayList<Student>();
    Students.add(student1);
    Students.add(student2);
    Students.add(student3);
    Students.add(student4);
    Students.add(student5);

    for(Student s : Students){
        s.print();
    }
    
}
}