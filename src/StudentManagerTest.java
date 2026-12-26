
public class StudentManagerTest {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        // Test 1: Add Student
        Student student = new Student(
            101, "Arun", "CSE", "arun@gmail.com"
        );

        manager.addStudent(student);

        if (manager.students.size() == 1) {
            System.out.println("PASS: Add Student");
        } else {
            throw new AssertionError("Add Student failed");
        }

        // Test 2: Prevent Duplicate ID
        Student duplicate = new Student(
            101, "Kumar", "IT", "kumar@gmail.com"
        );

        manager.addStudent(duplicate);

        if (manager.students.size() == 1) {
            System.out.println("PASS: Duplicate ID validation");
        } else {
            throw new AssertionError("Duplicate ID test failed");
        }

        // Test 3: Search Student
        manager.searchStudent(101);

        if (manager.students.get(0).id == 101) {
            System.out.println("PASS: Search Student");
        } else {
            throw new AssertionError("Search Student failed");
        }

        // Test 4: Update Student
        manager.updateStudent(
            101, "Arun Kumar", "AIML", "arunkumar@gmail.com"
        );

        if (manager.students.get(0).name.equals("Arun Kumar")) {
            System.out.println("PASS: Update Student");
        } else {
            throw new AssertionError("Update Student failed");
        }

        // Test 5: Delete Student
        manager.deleteStudent(101);

        if (manager.students.isEmpty()) {
            System.out.println("PASS: Delete Student");
        } else {
            throw new AssertionError("Delete Student failed");
        }

        System.out.println("\nALL TESTS PASSED!");
    }
}
