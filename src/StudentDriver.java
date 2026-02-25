import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Collection;

public class StudentDriver {
    public static void main(String[] args) {
        ArrayList<Student> studentNames = new ArrayList();
        addStudents(studentNames);
        displayStudents(studentNames);
        //Collections.sort(studentNames);
        displayStudents(studentNames);
    }//end method main
    
    static void displayStudents(ArrayList<Student> studentNames) {
        for(Student student: studentNames)
        System.out.println(student);
        //endfor
    }//end method displayStudents

    static void addStudents(ArrayList<Student> studentNames) {
        //Add the following student objects
        studentNames.add(new Student("Mark", "Mywords", 1001, "mark@email.com", 95));
        studentNames.add(new Student("Andrew", "Apic", 1002, "andrew@email.com", 45));
        studentNames.add(new Student("Beth", "Tween", 1003, "beth@email.com", 78));
    }//end method addStudentss
}