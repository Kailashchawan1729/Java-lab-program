import java.io.*;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 id, T2 doctor) {
        patientID = id;
        doctorAssigned = doctor;
    }

    void displayRecord() {
        System.out.println("\nPatient ID: " + patientID );
        System.out.println("doctor :"+ doctorAssigned );
    }
}

public class HospitalSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> r1 = new PatientRecord<>();
        System.out.print("Enter Alphanumeric ID & Doctor: ");
        r1.addRecord(br.readLine(), br.readLine());

        PatientRecord<String, String> r2 = new PatientRecord<>();
        System.out.print("Enter Numeric ID (as String) & Doctor:");
        r2.addRecord(br.readLine(), br.readLine());

        System.out.println("\n--- Patient Records ---");
        r1.displayRecord();
        r2.displayRecord();
    }
}
