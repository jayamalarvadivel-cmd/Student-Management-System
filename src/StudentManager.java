
import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {

        for (Student s : students) {
            if (s.id == student.id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
            System.out.println("----------------");
        }
    }

    // Search Student
    public void searchStudent(int id) {

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student Found!");
                s.displayStudent();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Update Student
    public void updateStudent(int id, String name,
                              String department, String email) {

        for (Student s : students) {
            if (s.id == id) {
                s.name = name;
                s.department = department;
                s.email = email;

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Delete Student
    public void deleteStudent(int id) {

        for (Student s : students) {
            if (s.id == id) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }
}
