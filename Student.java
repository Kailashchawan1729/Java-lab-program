class Student {
    String usn;
    String name;

    void acceptDetails(String studentUsn, String studentName) {
        usn = studentUsn;
        name = studentName;
    }

    void displayDetails() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.acceptDetails("1BM24CS001", "Anu");
        s2.acceptDetails("1BM24CS002", "Ravi");

        s1.displayDetails();
        System.out.println();

        s2.displayDetails();
    }
}