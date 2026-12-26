public class Student {
    int id;
    String name;
    String department;
    String email;

    public Student(int id, String name,
                   String department, String email) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Student ID must be positive"
            );
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name cannot be empty"
            );
        }

        if (department == null ||
            department.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Department cannot be empty"
            );
        }

        if (email == null ||
            !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                "Invalid email address"
            );
        }

        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
    }

    public void displayStudent() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
        System.out.println("----------------------");
    }
}
