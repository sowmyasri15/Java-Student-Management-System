import java.util.Objects;

/** Represents one student's academic record. */
public class Student {
    private int id;
    private String name;
    private String course;
    private String email;
    private double marks;

    public Student(int id, String name, String course, String email, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.email = email;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getEmail() { return email; }
    public double getMarks() { return marks; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setEmail(String email) { this.email = email; }
    public void setMarks(double marks) { this.marks = marks; }

    public String calculateGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Student)) return false;
        Student student = (Student) other;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Course: %s | Email: %s | Marks: %.2f",
                id, name, course, email, marks);
    }
}
