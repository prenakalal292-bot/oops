import java.util.Scanner;

// Enumeration for Result Status
enum Result {
    PASS,
    FAIL,
    ABSENT
}

class Student {
    private String usn;
    private String name;
    private Integer marks; // Wrapper object used to store marks
    private Result status; // Enum member for Result Status

    public Student(String usn, String name) {
        this.usn = usn;
        this.name = name;
    }

    // Accepts primitive int and demonstrates AUTOBOXING into Integer wrapper
    public void setMarks(int rawMarks) {
        this.marks = rawMarks; // Autoboxing: primitive int -> Integer object
        calculateResult();
    }

    // Demonstrates UNBOXING while evaluating criteria
    private void calculateResult() {
        // Unboxing: Integer object -> primitive int for comparison
        int unboxedMarks = this.marks;

        if (unboxedMarks == -1) {
            this.status = Result.ABSENT;
        } else if (unboxedMarks >= 40) {
            this.status = Result.PASS;
        } else {
            this.status = Result.FAIL;
        }
    }

    // Displays student details and result
    public void displayResult() {
        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);

        // Unboxing occurs automatically in comparisons and expressions
        if (marks == -1) {
            System.out.println("Marks         : N/A (Absent)");
        } else {
            // Demonstrating unboxing in arithmetic/display
            int obtained = marks;
            System.out.println("Marks         : " + obtained + " / 100");
        }

        System.out.println("Result Status : " + status);
        System.out.println("---------------------------------------");
    }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Enter Details for Student " + (i + 1) + " ---");
            System.out.print("Enter USN: ");
            String usn = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            students[i] = new Student(usn, name);

            System.out.print("Enter Marks (0-100, or -1 if Absent): ");
            int inputMarks = sc.nextInt();
            sc.nextLine(); // Consume newline

            // Passing primitive int; autoboxed inside setMarks()
            students[i].setMarks(inputMarks);
        }

        System.out.println("\n=======================================");
        System.out.println("      ONLINE EXAMINATION RESULTS       ");
        System.out.println("=======================================");
        for (Student s : students) {
            s.displayResult();
        }

        sc.close();
    }
}
