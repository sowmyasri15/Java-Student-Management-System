import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/** Loads and saves Student records using CSV file storage. */
public class FileHandler {
    private final Path filePath;

    public FileHandler(String fileName) {
        filePath = Paths.get(fileName);
    }

    public Path getFilePath() {
        return filePath;
    }

    /** Creates an empty CSV file safely if the file or parent directory is missing. */
    public void ensureFileExists() {
        try {
            Path parent = filePath.getParent();
            if (parent != null) Files.createDirectories(parent);
            if (!Files.exists(filePath)) {
                try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {
                    writer.write("id,name,course,email,marks");
                    writer.newLine();
                }
            }
        } catch (IOException exception) {
            System.out.println("Warning: Could not create data file: " + exception.getMessage());
        }
    }

    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        ensureFileExists();

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            boolean firstLine = true;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (firstLine) {
                    firstLine = false;
                    if (line.equalsIgnoreCase("id,name,course,email,marks")) continue;
                }
                if (line.trim().isEmpty()) continue;

                List<String> fields = parseCsvLine(line);
                if (fields.size() != 5) {
                    printInvalidLine(lineNumber);
                    continue;
                }

                try {
                    int id = Integer.parseInt(fields.get(0).trim());
                    String name = fields.get(1).trim();
                    String course = fields.get(2).trim();
                    String email = fields.get(3).trim();
                    double marks = Double.parseDouble(fields.get(4).trim());

                    if (id <= 0 || name.isEmpty() || course.isEmpty()
                            || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                            || marks < 0 || marks > 100) {
                        printInvalidLine(lineNumber);
                        continue;
                    }
                    students.add(new Student(id, name, course, email, marks));
                } catch (NumberFormatException exception) {
                    printInvalidLine(lineNumber);
                }
            }
        } catch (IOException exception) {
            System.out.println("Warning: Could not read data file: " + exception.getMessage());
        }
        return students;
    }

    public boolean saveStudents(List<Student> students) {
        ensureFileExists();
        Path tempFile = filePath.resolveSibling(filePath.getFileName() + ".tmp");

        try (BufferedWriter writer = Files.newBufferedWriter(tempFile, StandardCharsets.UTF_8)) {
            writer.write("id,name,course,email,marks");
            writer.newLine();
            for (Student student : students) {
                writer.write(String.join(",",
                        Integer.toString(student.getId()),
                        escapeCsv(student.getName()),
                        escapeCsv(student.getCourse()),
                        escapeCsv(student.getEmail()),
                        formatMarks(student.getMarks())));
                writer.newLine();
            }
        } catch (IOException exception) {
            System.out.println("Error: Could not prepare data file: " + exception.getMessage());
            return false;
        }

        try {
            Files.move(tempFile, filePath, StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
            return true;
        } catch (IOException firstException) {
            try {
                Files.move(tempFile, filePath, StandardCopyOption.REPLACE_EXISTING);
                return true;
            } catch (IOException secondException) {
                System.out.println("Error: Could not save data file: " + secondException.getMessage());
                return false;
            }
        }
    }

    private void printInvalidLine(int lineNumber) {
        System.out.println("Warning: Skipped invalid CSV record at line " + lineNumber + ".");
    }

    private String escapeCsv(String value) {
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    private String formatMarks(double marks) {
        return String.format(java.util.Locale.ROOT, "%.2f", marks);
    }

    /** Supports quoted CSV fields and escaped double quotes. */
    private List<String> parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;

        for (int i = 0; i < line.length(); i++) {
            char character = line.charAt(i);
            if (character == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (character == ',' && !quoted) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(character);
            }
        }
        fields.add(field.toString());
        return fields;
    }
}
