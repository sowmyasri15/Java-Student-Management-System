import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Contains the business logic for managing student records. */
public class StudentService {
    private final List<Student> students;
    private final FileHandler fileHandler;

    public StudentService(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.students = new ArrayList<>(fileHandler.loadStudents());
    }

    public boolean addStudent(Student student) {
        if (!isValidStudent(student) || findById(student.getId()) != null) return false;
        students.add(student);
        if (!fileHandler.saveStudents(students)) {
            students.remove(student);
            return false;
        }
        return true;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) return student;
        }
        return null;
    }

    public boolean updateStudent(int id, String name, String course, String email, double marks) {
        Student student = findById(id);
        if (student == null || name == null || name.trim().isEmpty()
                || course == null || course.trim().isEmpty()
                || !isValidEmail(email) || marks < 0 || marks > 100) return false;

        String oldName = student.getName();
        String oldCourse = student.getCourse();
        String oldEmail = student.getEmail();
        double oldMarks = student.getMarks();

        student.setName(name.trim());
        student.setCourse(course.trim());
        student.setEmail(email.trim());
        student.setMarks(marks);
        if (!fileHandler.saveStudents(students)) {
            student.setName(oldName);
            student.setCourse(oldCourse);
            student.setEmail(oldEmail);
            student.setMarks(oldMarks);
            return false;
        }
        return true;
    }

    public boolean deleteStudent(int id) {
        Student student = findById(id);
        if (student == null) return false;
        students.remove(student);
        if (!fileHandler.saveStudents(students)) {
            students.add(student);
            return false;
        }
        return true;
    }

    public int getTotalStudents() {
        return students.size();
    }

    public double getAverageMarks() {
        if (students.isEmpty()) return 0.0;
        double total = 0.0;
        for (Student student : students) total += student.getMarks();
        return total / students.size();
    }

    public Student getHighestMarkStudent() {
        return students.stream().max(Comparator.comparingDouble(Student::getMarks)).orElse(null);
    }

    public Student getLowestMarkStudent() {
        return students.stream().min(Comparator.comparingDouble(Student::getMarks)).orElse(null);
    }

    private boolean isValidStudent(Student student) {
        return student != null && student.getId() > 0
                && student.getName() != null && !student.getName().trim().isEmpty()
                && student.getCourse() != null && !student.getCourse().trim().isEmpty()
                && isValidEmail(student.getEmail())
                && student.getMarks() >= 0 && student.getMarks() <= 100;
    }

    private boolean isValidEmail(String email) {
        return email != null
                && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
}
