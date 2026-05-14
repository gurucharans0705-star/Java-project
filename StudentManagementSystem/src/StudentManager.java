import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StudentManager {
    private ArrayList<Student> students;
    private int nextId;

    public StudentManager() {
        this.students = new ArrayList<>();
        this.nextId = 1;
        loadSampleData();
    }

    // Load initial sample data
    private void loadSampleData() {
        students.add(new Student(nextId++, "Alice Johnson", 92.5));
        students.add(new Student(nextId++, "Bob Smith", 78.0));
        students.add(new Student(nextId++, "Clara Mendes", 85.5));
        students.add(new Student(nextId++, "David Kumar", 61.0));
        students.add(new Student(nextId++, "Eva Williams", 45.0));
    }

    // ADD
    public boolean addStudent(String name, double marks) {
        if (name == null || name.trim().isEmpty()) return false;
        if (marks < 0 || marks > 100) return false;
        students.add(new Student(nextId++, name.trim(), marks));
        return true;
    }

    // VIEW ALL
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // SEARCH by ID
    public Student searchById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // SEARCH by Name (partial, case-insensitive)
    public List<Student> searchByName(String name) {
        String query = name.toLowerCase().trim();
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }

    // UPDATE
    public boolean updateStudent(int id, String newName, double newMarks) {
        Student s = searchById(id);
        if (s == null) return false;
        if (newName != null && !newName.trim().isEmpty()) s.setName(newName.trim());
        if (newMarks >= 0 && newMarks <= 100) s.setMarks(newMarks);
        return true;
    }

    // DELETE
    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    // STATISTICS
    public double getAverage() {
        if (students.isEmpty()) return 0;
        return students.stream().mapToDouble(Student::getMarks).average().orElse(0);
    }

    public Student getTopStudent() {
        return students.stream().max(Comparator.comparingDouble(Student::getMarks)).orElse(null);
    }

    public Student getLowestStudent() {
        return students.stream().min(Comparator.comparingDouble(Student::getMarks)).orElse(null);
    }

    public int getTotalStudents() {
        return students.size();
    }

    public long getPassCount() {
        return students.stream().filter(s -> s.getMarks() >= 50).count();
    }

    public long getFailCount() {
        return students.stream().filter(s -> s.getMarks() < 50).count();
    }

    // SORT
    public List<Student> getSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }

    public List<Student> getSortedByMarks() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getMarks).reversed())
                .collect(Collectors.toList());
    }
}
