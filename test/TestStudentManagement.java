import java.nio.file.Files;
import java.nio.file.Path;

/** Simple no-dependency smoke test for project features. */
public class TestStudentManagement {
    private static int passed;
    private static int failed;

    public static void main(String[] args) throws Exception {
        Path testFile = Path.of("test", "test-students.csv");
        Files.deleteIfExists(testFile);

        FileHandler fileHandler = new FileHandler(testFile.toString());
        fileHandler.ensureFileExists();
        StudentService service = new StudentService(fileHandler);

        check("Empty records are handled", service.getAllStudents().isEmpty());

        Student first = new Student(1, "Test User", "CSE", "test@example.com", 80);
        check("Student is added", service.addStudent(first));
        check("Duplicate ID is rejected", !service.addStudent(new Student(1, "Other", "CSE", "other@example.com", 70)));
        check("Existing student is found", service.findById(1) != null);
        check("Nonexistent student is not found", service.findById(999) == null);
        check("All students can be viewed", service.getAllStudents().size() == 1);

        check("Valid update succeeds", service.updateStudent(1, "Updated Name", "IT", "updated@example.com", 95));
        check("Updated name is saved", "Updated Name".equals(service.findById(1).getName()));
        check("Invalid marks are rejected", !service.updateStudent(1, "Name", "CSE", "name@example.com", 101));
        check("Invalid email is rejected", !service.addStudent(new Student(2, "Bad Email", "CSE", "invalid-email", 75)));

        StudentService reloaded = new StudentService(new FileHandler(testFile.toString()));
        check("Record persists after restart", reloaded.findById(1) != null);
        check("Grade A+ is calculated", reloaded.findById(1).calculateGrade().equals("A+"));
        check("Statistics calculate average", reloaded.getAverageMarks() == 95.0);

        check("Student is deleted", reloaded.deleteStudent(1));
        check("Deleted student is absent", reloaded.findById(1) == null);

        Files.deleteIfExists(testFile);
        Files.deleteIfExists(Path.of("test", "test-students.csv.tmp"));

        System.out.println("\nTest summary: " + passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }

    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }
}
