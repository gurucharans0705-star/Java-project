import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {

    private static final String RESET  = "\u001B[0m";
    private static final String BOLD   = "\u001B[1m";
    private static final String CYAN   = "\u001B[36m";
    private static final String GREEN  = "\u001B[32m";
    private static final String RED    = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE   = "\u001B[34m";

    private static StudentManager manager = new StudentManager();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner();
        System.out.println(GREEN + "  Sample data loaded: 5 students added." + RESET);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            System.out.println();
            switch (choice) {
                case 1  -> addStudent();
                case 2  -> viewAllStudents();
                case 3  -> searchStudent();
                case 4  -> updateStudent();
                case 5  -> deleteStudent();
                case 6  -> viewStatistics();
                case 7  -> viewSorted();
                case 8  -> { exitMessage(); running = false; }
                default -> System.out.println(RED + "  Invalid choice. Please enter 1–8." + RESET);
            }
        }
        sc.close();
    }

    // ─── MENU ────────────────────────────────────────────────────────────────

    private static void printBanner() {
        System.out.println();
        System.out.println(CYAN + BOLD + "  ╔══════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + BOLD + "  ║      STUDENT MANAGEMENT SYSTEM           ║" + RESET);
        System.out.println(CYAN + BOLD + "  ║         Java Console Application         ║" + RESET);
        System.out.println(CYAN + BOLD + "  ╚══════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println(BOLD + "  ┌─────────────────────────────┐" + RESET);
        System.out.println(BOLD + "  │          MAIN MENU          │" + RESET);
        System.out.println(BOLD + "  ├─────────────────────────────┤" + RESET);
        System.out.println(BOLD + "  │  1. Add Student             │" + RESET);
        System.out.println(BOLD + "  │  2. View All Students       │" + RESET);
        System.out.println(BOLD + "  │  3. Search Student          │" + RESET);
        System.out.println(BOLD + "  │  4. Update Student          │" + RESET);
        System.out.println(BOLD + "  │  5. Delete Student          │" + RESET);
        System.out.println(BOLD + "  │  6. View Statistics         │" + RESET);
        System.out.println(BOLD + "  │  7. Sort Students           │" + RESET);
        System.out.println(BOLD + "  │  8. Exit                    │" + RESET);
        System.out.println(BOLD + "  └─────────────────────────────┘" + RESET);
    }

    // ─── OPERATIONS ──────────────────────────────────────────────────────────

    private static void addStudent() {
        System.out.println(BLUE + BOLD + "  [ ADD STUDENT ]" + RESET);
        System.out.print("  Enter Name  : ");
        String name = sc.nextLine().trim();

        double marks = readDouble("  Enter Marks (0–100): ");

        if (manager.addStudent(name, marks)) {
            System.out.println(GREEN + "  ✔ Student added successfully!" + RESET);
        } else {
            System.out.println(RED + "  ✖ Failed. Check name (non-empty) and marks (0–100)." + RESET);
        }
    }

    private static void viewAllStudents() {
        System.out.println(BLUE + BOLD + "  [ ALL STUDENTS ]" + RESET);
        List<Student> list = manager.getAllStudents();
        if (list.isEmpty()) {
            System.out.println(YELLOW + "  No student records found." + RESET);
            return;
        }
        printTableHeader();
        list.forEach(Student::display);
        printTableFooter(list.size());
    }

    private static void searchStudent() {
        System.out.println(BLUE + BOLD + "  [ SEARCH STUDENT ]" + RESET);
        System.out.println("  1. Search by ID");
        System.out.println("  2. Search by Name");
        int opt = readInt("  Choose option: ");

        if (opt == 1) {
            int id = readInt("  Enter Student ID: ");
            Student s = manager.searchById(id);
            if (s != null) {
                printTableHeader();
                s.display();
                printTableFooter(1);
            } else {
                System.out.println(RED + "  ✖ No student found with ID " + id + "." + RESET);
            }
        } else if (opt == 2) {
            System.out.print("  Enter Name (or partial): ");
            String name = sc.nextLine();
            List<Student> results = manager.searchByName(name);
            if (results.isEmpty()) {
                System.out.println(RED + "  ✖ No students found matching \"" + name + "\"." + RESET);
            } else {
                printTableHeader();
                results.forEach(Student::display);
                printTableFooter(results.size());
            }
        } else {
            System.out.println(RED + "  Invalid option." + RESET);
        }
    }

    private static void updateStudent() {
        System.out.println(BLUE + BOLD + "  [ UPDATE STUDENT ]" + RESET);
        int id = readInt("  Enter Student ID to update: ");
        Student existing = manager.searchById(id);
        if (existing == null) {
            System.out.println(RED + "  ✖ Student with ID " + id + " not found." + RESET);
            return;
        }
        System.out.println("  Current: " + existing);
        System.out.print("  New Name (press Enter to keep \"" + existing.getName() + "\"): ");
        String newName = sc.nextLine().trim();
        if (newName.isEmpty()) newName = existing.getName();

        System.out.print("  New Marks (−1 to keep " + existing.getMarks() + "): ");
        double newMarks;
        try {
            newMarks = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            newMarks = -1;
        }
        if (newMarks == -1) newMarks = existing.getMarks();

        if (manager.updateStudent(id, newName, newMarks)) {
            System.out.println(GREEN + "  ✔ Student updated successfully!" + RESET);
            printTableHeader();
            manager.searchById(id).display();
            printTableFooter(1);
        } else {
            System.out.println(RED + "  ✖ Update failed. Check marks range (0–100)." + RESET);
        }
    }

    private static void deleteStudent() {
        System.out.println(BLUE + BOLD + "  [ DELETE STUDENT ]" + RESET);
        int id = readInt("  Enter Student ID to delete: ");
        Student s = manager.searchById(id);
        if (s == null) {
            System.out.println(RED + "  ✖ Student with ID " + id + " not found." + RESET);
            return;
        }
        System.out.println("  About to delete: " + s);
        System.out.print("  Confirm? (y/n): ");
        String confirm = sc.nextLine().trim().toLowerCase();
        if (confirm.equals("y") || confirm.equals("yes")) {
            manager.deleteStudent(id);
            System.out.println(GREEN + "  ✔ Student deleted successfully!" + RESET);
        } else {
            System.out.println(YELLOW + "  Deletion cancelled." + RESET);
        }
    }

    private static void viewStatistics() {
        System.out.println(BLUE + BOLD + "  [ STATISTICS ]" + RESET);
        if (manager.getTotalStudents() == 0) {
            System.out.println(YELLOW + "  No data available." + RESET);
            return;
        }
        Student top    = manager.getTopStudent();
        Student lowest = manager.getLowestStudent();

        System.out.println(BOLD + "  ┌──────────────────────────────────────┐" + RESET);
        System.out.printf(BOLD  + "  │  Total Students  : %-18d│%n" + RESET, manager.getTotalStudents());
        System.out.printf(BOLD  + "  │  Class Average   : %-18.2f│%n" + RESET, manager.getAverage());
        System.out.printf(BOLD  + "  │  Passed (≥50)    : %-18d│%n" + RESET, manager.getPassCount());
        System.out.printf(BOLD  + "  │  Failed (<50)    : %-18d│%n" + RESET, manager.getFailCount());
        System.out.printf(GREEN + "  │  Top Student     : %-12s %5.2f │%n" + RESET,
                top.getName(), top.getMarks());
        System.out.printf(RED   + "  │  Lowest Student  : %-12s %5.2f │%n" + RESET,
                lowest.getName(), lowest.getMarks());
        System.out.println(BOLD + "  └──────────────────────────────────────┘" + RESET);
    }

    private static void viewSorted() {
        System.out.println(BLUE + BOLD + "  [ SORT STUDENTS ]" + RESET);
        System.out.println("  1. Sort by Name (A–Z)");
        System.out.println("  2. Sort by Marks (High–Low)");
        int opt = readInt("  Choose option: ");

        List<Student> sorted;
        String label;
        if (opt == 1) {
            sorted = manager.getSortedByName();
            label  = "Sorted by Name";
        } else if (opt == 2) {
            sorted = manager.getSortedByMarks();
            label  = "Sorted by Marks (Descending)";
        } else {
            System.out.println(RED + "  Invalid option." + RESET);
            return;
        }

        System.out.println(BOLD + "  " + label + RESET);
        printTableHeader();
        sorted.forEach(Student::display);
        printTableFooter(sorted.size());
    }

    private static void exitMessage() {
        System.out.println();
        System.out.println(CYAN + BOLD + "  Thank you for using Student Management System!" + RESET);
        System.out.println(CYAN + "  Goodbye!" + RESET);
        System.out.println();
    }

    // ─── TABLE HELPERS ────────────────────────────────────────────────────────

    private static void printTableHeader() {
        System.out.println(BOLD + "  ┌──────┬──────────────────────┬─────────┬───────┐" + RESET);
        System.out.println(BOLD + "  │ ID   │ Name                 │ Marks   │ Grade │" + RESET);
        System.out.println(BOLD + "  ├──────┼──────────────────────┼─────────┼───────┤" + RESET);
    }

    private static void printTableFooter(int count) {
        System.out.println(BOLD + "  └──────┴──────────────────────┴─────────┴───────┘" + RESET);
        System.out.println(YELLOW + "  " + count + " record(s) found." + RESET);
    }

    // ─── INPUT HELPERS ────────────────────────────────────────────────────────

    private static int readInt(String prompt) {
        while (true) {
            System.out.print("  " + prompt.trim() + " ");
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println(RED + "  Please enter a valid integer." + RESET);
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print("  " + prompt.trim() + " ");
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(RED + "  Please enter a valid number." + RESET);
            }
        }
    }
}
