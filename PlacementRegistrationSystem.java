import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    private String usn;
    private String name;
    private String branch;
    private double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    public void display() {
        System.out.printf("USN: %-12s | Name: %-18s | Branch: %-6s | CGPA: %.2f%n",
                usn, name, branch, cgpa);
    }
}

public class PlacementRegistrationSystem {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== COLLEGE PLACEMENT REGISTRATION SYSTEM ===");
            System.out.println("1. Register a Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record by USN");
            System.out.println("4. Display All Registered Students (using Iterator)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().trim().toUpperCase();

                    if (studentMap.containsKey(usn)) {
                        System.out.println("ERROR: Student with USN " + usn + " is already registered!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();

                    System.out.print("Enter Branch (e.g., CSE, ISE, ECE): ");
                    String branch = sc.nextLine().trim().toUpperCase();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student newStudent = new Student(usn, name, branch, cgpa);
                    studentList.add(newStudent);
                    studentMap.put(usn, newStudent);
                    System.out.println("SUCCESS: Student " + name + " (" + usn + ") registered.");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUsn = sc.nextLine().trim().toUpperCase();

                    // Fast O(1) lookup using HashMap
                    Student found = studentMap.get(searchUsn);
                    if (found != null) {
                        System.out.println("Student Record Found:");
                        found.display();
                    } else {
                        System.out.println("NOT FOUND: No student registered with USN " + searchUsn + ".");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUsn = sc.nextLine().trim().toUpperCase();

                    // Remove from HashMap first
                    Student removedStudent = studentMap.remove(removeUsn);
                    if (removedStudent != null) {
                        // Also remove from ArrayList using Iterator for consistency
                        Iterator<Student> it = studentList.iterator();
                        while (it.hasNext()) {
                            if (it.next().getUsn().equalsIgnoreCase(removeUsn)) {
                                it.remove();
                                break;
                            }
                        }
                        System.out.println("SUCCESS: Record for USN " + removeUsn + " has been removed.");
                    } else {
                        System.out.println("NOT FOUND: No student registered with USN " + removeUsn + ".");
                    }
                    break;

                case 4:
                    System.out.println("\n--- All Registered Students ---");
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered yet.");
                    } else {
                        // Traversing ArrayList using Iterator
                        Iterator<Student> iterator = studentList.iterator();
                        while (iterator.hasNext()) {
                            Student s = iterator.next();
                            s.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Placement Registration System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 5.");
            }
        } while (choice != 5);

        sc.close();
    }
}
