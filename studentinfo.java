import java.util.ArrayList;
import java.util.List;

class Student {
    private int id;
    private String name;
    private String department;
    private double marks;

    public Student(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void display() {
        System.out.println(id + " | " + name + " | " + department + " | " + marks);
    }
}

class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void displayAll() {
        for (Student s : students) {
            s.display();
        }
    }

    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.display();
                return;
            }
        }
        System.out.println("Student not found");
    }
}

public class StudentApp {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(1, "Arun", "CSE", 85));
        manager.addStudent(new Student(2, "Priya", "ECE", 90));
        manager.addStudent(new Student(3, "Kiran", "IT", 88));

        manager.displayAll();

        System.out.println("Search Result:");
        manager.searchStudent(2);
    }
}