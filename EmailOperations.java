import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept student's email address
        System.out.print("Enter the student's email address: ");
        String rawEmail = sc.nextLine();

        System.out.println("\n=== String Operations on Email ===");

        // 9. Remove leading or trailing spaces using trim()
        // (Done early so subsequent operations work cleanly, while still showing the original length first)
        System.out.println("1. Length of entered email (including spaces): " + rawEmail.length());
        String email = rawEmail.trim();
        System.out.println("9. Trimmed email address: \"" + email + "\"");
        System.out.println("   Length after trimming: " + email.length());

        // Find the position of '@' to extract username and domain safely
        int atIndex = email.indexOf('@');

        if (atIndex > 0 && atIndex < email.length() - 1) {
            // 2. Extract and display the username (before @)
            String username = email.substring(0, atIndex);
            System.out.println("2. Extracted Username: " + username);

            // 3. Extract and display the domain name (after @) and verify with "bmsce.ac.in"
            String domain = email.substring(atIndex + 1);
            System.out.println("3. Extracted Domain: " + domain);
            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("   Verification: Valid BMSCE institutional email.");
            } else {
                System.out.println("   Verification: Not a BMSCE institutional email.");
            }
        } else {
            System.out.println("2 & 3. Invalid email format (missing or misplaced '@' symbol).");
        }

        // 4. Convert complete email address to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("4. Lowercase email: " + lowerEmail);

        // 5. Check whether the email starts with a given prefix
        System.out.print("\nEnter a prefix to check (e.g., registration number): ");
        String prefix = sc.nextLine();
        if (lowerEmail.startsWith(prefix.toLowerCase())) {
            System.out.println("5. The email starts with \"" + prefix + "\".");
        } else {
            System.out.println("5. The email does NOT start with \"" + prefix + "\".");
        }

        // 6. Check whether the email ends with the valid domain "bmsce.ac.in"
        boolean endsWithDomain = lowerEmail.endsWith("bmsce.ac.in");
        System.out.println("6. Ends with \"bmsce.ac.in\"? : " + endsWithDomain);

        // 7. Replace "bmsce.ac.in" with "cse.bmsce.ac.in"
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. Updated email after domain replacement: " + updatedEmail);

        // 8. Check whether the email contains a specific character or sequence
        System.out.print("\nEnter a character or sequence to search (e.g., cse, 2025): ");
        String sequence = sc.nextLine();
        if (lowerEmail.contains(sequence.toLowerCase())) {
            System.out.println("8. The email contains \"" + sequence + "\".");
        } else {
            System.out.println("8. The email does NOT contain \"" + sequence + "\".");
        }

        // 10. Compare two email addresses ignoring case differences
        System.out.print("\nEnter a second email address to compare: ");
        String secondEmail = sc.nextLine().trim();
        if (email.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("10. The two email addresses are different.");
        }

        sc.close();
    }
}
