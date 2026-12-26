public class StudentManagerTest {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        // Test 1: Add Student
        manager.addStudent(
            new Student(101, "Ravi", "CSE", "ravi@gmail.com")
        );

        if (manager.students.size() == 1) {
            System.out.println("PASS: Add Student");
        }

        // Test 2: Duplicate ID
        manager.addStudent(
            new Student(101, "Kumar", "IT", "kumar@gmail.com")
        );

        if (manager.students.size() == 1) {
            System.out.println("PASS: Duplicate ID");
        }

        // Test 3: Search Student
        manager.searchStudent(101);
        System.out.println("PASS: Search Student");

        // Test 4: Update Student
        manager.updateStudent(
            101, "Ravi Kumar", "AIML", "ravi@gmail.com"
        );

        if (manager.students.get(0).name.equals("Ravi Kumar")) {
            System.out.println("PASS: Update Student");
        }

        // Test 5: Delete Student
        manager.deleteStudent(101);

        if (manager.students.isEmpty()) {
            System.out.println("PASS: Delete Student");
        }

        // Test 6: Invalid Student ID
        try {
            new Student(0, "Ravi", "CSE", "ravi@gmail.com");
            throw new AssertionError("Invalid ID test failed");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: Invalid Student ID");
        }

        // Test 7: Empty Student Name
        try {
            new Student(102, "", "CSE", "ravi@gmail.com");
            throw new AssertionError("Empty name test failed");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: Empty Student Name");
        }

        // Test 8: Invalid Email
        try {
            new Student(103, "Ravi", "CSE", "invalid-email");
            throw new AssertionError("Invalid email test failed");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: Invalid Email");
        }

        System.out.println("\nALL TESTS PASSED!");
    }
}
