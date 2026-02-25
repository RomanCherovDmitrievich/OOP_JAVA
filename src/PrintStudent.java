import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PrintStudent {
    private Map<Integer, Student> studentMap;
    
    public PrintStudent() {
        studentMap = new HashMap<>();
    }
    
    // Метод для добавления студента в коллекцию
    public void addStudent(Student student) {
        studentMap.put(student.getStudentId(), student);
    }
    
    // Метод для поиска студента по номеру студенческого
    public void printStudentInfo(int studentId) {
        Student student = studentMap.get(studentId);
        if (student != null) {
            System.out.println(student.toString());
        } else {
            System.out.println("Студент с номером студенческого " + studentId + " не найден.");
        }
    }
    
    // Метод для отображения всех студентов
    public void displayAllStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("Коллекция студентов пуста.");
        } else {
            System.out.println("Все студенты:");
            for (Student student : studentMap.values()) {
                System.out.println(student.toString());
            }
        }
    }
    
    public static void main(String[] args) {
        PrintStudent printStudent = new PrintStudent();
        
        // Добавляем студентов
        printStudent.addStudent(new Student("Mark", "Mywords", 1001, "mark@email.com", 95));
        printStudent.addStudent(new Student("Andrew", "Apic", 1002, "andrew@email.com", 45));
        printStudent.addStudent(new Student("Beth", "Tween", 1003, "beth@email.com", 78));
        
        // Демонстрация работы
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите номер студенческого для поиска информации:");
        int studentId = scanner.nextInt();
        printStudent.printStudentInfo(studentId);
        
        // Показать всех студентов
        //System.out.println("\nВсе студенты в коллекции:");
        //printStudent.displayAllStudents();
    }
}