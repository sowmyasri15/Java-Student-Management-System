import java.util.List;
import java.util.Scanner;

/** Handles console menus, input prompts, and user interaction. */
public class StudentManagementSystem {
    private final Scanner scanner;
    private final StudentService service;

    public StudentManagementSystem() {
        scanner = new Scanner(System.in);
        FileHandler fileHandler = new FileHandler("data/students.csv");
        service = new StudentService(fileHandler);
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInteger("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> showAcademicPerformance();
                case 7 -> showStatistics();
                case 8 -> {
                    System.out.println("Thank you for using Student Management System.");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter a number from 1 to 8.");
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n========================================");
        System.out.println("      STUDENT MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Academic Performance");
        System.out.println("7. Student Statistics");
        System.out.println("8. Exit");
        System.out.println("========================================");
    }

    private void addStudent() {
        int id = readPositiveInteger("Enter student ID: ");
        if (service.findById(id) != null) {
            System.out.println("Error: A student with this ID already exists.");
            return;
        }

        String name = readRequiredText("Enter name: ", "Name cannot be empty.");
        String course = readRequiredText("Enter course: ", "Course cannot be empty.");
        String email = readValidEmail();
        double marks = readMarks();

        Student student = new Student(id, name, course, email, marks);
        if (service.addStudent(student)) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Error: Student could not be added or saved.");
        }
    }

    private void viewAllStudents() {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        printStudentTable(students);
    }

    private void searchStudent() {
        int id = readPositiveInteger("Enter student ID to search: ");
        Student student = service.findById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
        } else {
            printStudent(student);
        }
    }

    private void updateStudent() {
        int id = readPositiveInteger("Enter student ID to update: ");
        Student existing = service.findById(id);
        if (existing == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }

        System.out.println("Current record: " + existing);
        String name = readRequiredText("Enter new name: ", "Name cannot be empty.");
        String course = readRequiredText("Enter new course: ", "Course cannot be empty.");
        String email = readValidEmail();
        double marks = readMarks();

        if (service.updateStudent(id, name, course, email, marks)) {
            System.out.println("Student details updated successfully.");
        } else {
            System.out.println("Error: Student details could not be updated or saved.");
        }
    }

    private void deleteStudent() {
        int id = readPositiveInteger("Enter student ID to delete: ");
        Student student = service.findById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }

        printStudent(student);
        String confirmation = readRequiredText("Are you sure? (yes/no): ", "Confirmation cannot be empty.");
        if (!confirmation.equalsIgnoreCase("yes") && !confirmation.equalsIgnoreCase("y")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        if (service.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Error: Student could not be deleted or saved.");
        }
    }

    private void showAcademicPerformance() {
        int id = readPositiveInteger("Enter student ID: ");
        Student student = service.findById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }

        System.out.println("\nAcademic Performance");
        System.out.println("--------------------");
        System.out.println("Student: " + student.getName());
        System.out.printf("Percentage: %.2f%%%n", student.getMarks());
        System.out.println("Grade: " + student.calculateGrade());
        printGradingScale();
    }

    private void printGradingScale() {
        System.out.println("\nGrading scale:");
        System.out.println("90-100: A+ | 80-89.99: A | 70-79.99: B");
        System.out.println("60-69.99: C | 50-59.99: D | 0-49.99: F");
    }

    private void showStatistics() {
        if (service.getTotalStudents() == 0) {
            System.out.println("No student records available. Add students to calculate statistics.");
            return;
        }

        Student highest = service.getHighestMarkStudent();
        Student lowest = service.getLowestMarkStudent();

        System.out.println("\nStudent Statistics");
        System.out.println("------------------");
        System.out.println("Total students: " + service.getTotalStudents());
        System.out.printf("Average marks: %.2f%n", service.getAverageMarks());
        System.out.printf("Highest marks: %.2f (ID: %d, Name: %s)%n",
                highest.getMarks(), highest.getId(), highest.getName());
        System.out.printf("Lowest marks: %.2f (ID: %d, Name: %s)%n",
                lowest.getMarks(), lowest.getId(), lowest.getName());
    }

    private int readPositiveInteger(String prompt) {
        while (true) {
            int value = readInteger(prompt);
            if (value > 0) return value;
            System.out.println("Invalid input. Enter a positive whole number.");
        }
    }

    private int readInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Enter a valid whole number.");
            }
        }
    }

    private double readMarks() {
        while (true) {
            System.out.print("Enter marks (0-100): ");
            String input = scanner.nextLine().trim();
            try {
                double marks = Double.parseDouble(input);
                if (marks >= 0 && marks <= 100) return marks;
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Enter a valid numeric value.");
            }
        }
    }

    private String readRequiredText(String prompt, String errorMessage) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println(errorMessage);
        }
    }

    private String readValidEmail() {
        while (true) {
            String email = readRequiredText("Enter email: ", "Email cannot be empty.");
            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }
            System.out.println("Invalid email format. Example: student@example.com");
        }
    }

    private void printStudent(Student student) {
        System.out.println("\nStudent Details");
        System.out.println("--------------");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Course: " + student.getCourse());
        System.out.println("Email: " + student.getEmail());
        System.out.printf("Marks: %.2f%n", student.getMarks());
        System.out.println("Grade: " + student.calculateGrade());
    }

    private void printStudentTable(List<Student> students) {
        System.out.printf("%-8s %-20s %-20s %-28s %-8s%n",
                "ID", "Name", "Course", "Email", "Marks");
        System.out.println("------------------------------------------------------------------------------------------");
        for (Student student : students) {
            System.out.printf("%-8d %-20.20s %-20.20s %-28.28s %-8.2f%n",
                    student.getId(), student.getName(), student.getCourse(),
                    student.getEmail(), student.getMarks());
        }
    }
}
