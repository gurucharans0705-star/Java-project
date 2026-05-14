public class Student {
    private int id;
    private String name;
    private double marks;
    private String grade;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    private String calculateGrade(double marks) {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 50) return "D";
        else return "F";
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }
    public String getGrade() { return grade; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setMarks(double marks) {
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    public void display() {
        System.out.printf("| %-4d | %-20s | %-7.2f | %-5s |%n", id, name, marks, grade);
    }

    @Override
    public String toString() {
        return String.format("Student[ID=%d, Name=%s, Marks=%.2f, Grade=%s]", id, name, marks, grade);
    }
}
