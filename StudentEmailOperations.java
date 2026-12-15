import java.util.Scanner;

public class StudentEmailOperations {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String validDomain = "bmsce.ac.in";

        System.out.print("Enter student's email address: ");
        String email = s.nextLine();

        System.out.print("Enter the prefix to check(start with): ");
        String prefix = s.nextLine();

        System.out.print("Enter a character or sequence to search for: ");
        String sequence = s.nextLine();

        System.out.print("Enter another email address to compare: ");
        String secondEmail = s.nextLine();

        // 1. Length
        System.out.println("\nLength: " + email.length());

        // 2 and 3. Username and domain
      String[] parts = email.split("@", 2);

       if (parts.length == 2 && !parts[0].isEmpty() && !parts[1].isEmpty()) {
          System.out.println("Username: " + parts[0]);
           System.out.println("Domain: " + parts[1]);
          System.out.println("Belongs to BMSCE: "
            + (parts[1].equalsIgnoreCase(validDomain) ? "Yes" : "No"));
          } else {
              System.out.println("Invalid email format");
             }

        // 4. Lowercase
        //String lowerEmail = email.toLowerCase();
        System.out.println("Lowercase email: " + email.toLowerCase());

        // 5. Prefix check
        System.out.println("Starts with " + prefix + ": "
                + (email.startsWith(prefix) ? "Yes" : "No"));

        // 6. Domain suffix check
        System.out.println("Ends with " + validDomain + ": "
                + (email.endsWith(validDomain) ? "Yes" : "No"));

        // 7. Replace domain
        String updatedEmail = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated email: " + updatedEmail);

        // 8. Search for a character or sequence
        System.out.println("Contains " + sequence + ": "
                + (email.contains(sequence) ? "Yes" : "No"));

        // 9. Trim leading and trailing spaces
        //String trimmedEmail = email.trim();
        System.out.println("Trimmed email: " + email.trim());

        // 10. Compare emails, ignoring case
        System.out.println("Emails are identical (ignoring case): "
                + (email.equalsIgnoreCase(secondEmail) ? "Yes" : "No"));

       s.close();
    }
}