import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks;       // Wrapper object
    Result resultStatus;

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;

        this.marks = marks; // Autoboxing: int → Integer
        int score = this.marks; // Unboxing: Integer → int

        if (score == -1) {
            resultStatus = Result.ABSENT;
        } else if (score >= 40) {
            resultStatus = Result.PASS;
        } else {
            resultStatus = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\nUSN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + resultStatus);
    }
}

public class OnlineExamination {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = input.nextLine();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter marks (-1 if absent): ");
        int marks = input.nextInt();

        Student s = new Student(usn, name, marks);
        s.display();

        input.close();
    }
}