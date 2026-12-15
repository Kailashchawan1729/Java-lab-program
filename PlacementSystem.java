import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn; this.name = name; this.branch = branch; this.cgpa = cgpa;
    }

    public String toString() {
        return usn + " | " + name + " | " + branch + " | " + cgpa;
    }
}

public class PlacementSystem {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\n1.Register 2.Search 3.Remove 4.Display 5.Exit: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 5) break;

            switch (ch) {
                case 1 -> {
                    System.out.print("USN, Name, Branch, CGPA: ");
                    String usn = sc.next(), name = sc.next(), branch = sc.next();
                    double cgpa = sc.nextDouble();
                    Student s = new Student(usn, name, branch, cgpa);
                    list.add(s);
                    map.put(usn, s);
                    System.out.println("Registered.");
                }
                case 2 -> {
                    System.out.print("USN: ");
                    Student s = map.get(sc.next());
                    System.out.println(s != null ? s : "Student not found.");
                }
                case 3 -> {
                    System.out.print("USN: ");
                    Student s = map.remove(sc.next());
                    if (s != null) {
                        list.remove(s);
                        System.out.println("Removed.");
                    } else System.out.println("Student not found.");
                }
                case 4 -> {
                    Iterator<Student> it = list.iterator();
                    while (it.hasNext()) System.out.println(it.next());
                }
            }
        }
    }
}
