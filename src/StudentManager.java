import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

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

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                s.displayStudent();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public void updateStudent(int id, String name,
                              String department, String email) {
        for (Student s : students) {
            if (s.id == id) {
                Student updated =
                    new Student(id, name, department, email);

                s.name = updated.name;
                s.department = updated.department;
                s.email = updated.email;

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public void deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.id == id);

        if (removed) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}
