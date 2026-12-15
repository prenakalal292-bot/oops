import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// Generic class with two type parameters: T1 for Patient ID, T2 for Doctor Assigned
class PatientRecord<T1, T2> {
    // Inner helper class to pair each Patient ID with their Assigned Doctor
    private static class RecordEntry<K, V> {
        K patientID;
        V doctorAssigned;

        RecordEntry(K patientID, V doctorAssigned) {
            this.patientID = patientID;
            this.doctorAssigned = doctorAssigned;
        }
    }

    private List<RecordEntry<T1, T2>> records;

    public PatientRecord() {
        this.records = new ArrayList<>();
    }

    // Generic method to store patient details
    public void addRecord(T1 patientID, T2 doctorAssigned) {
        records.add(new RecordEntry<>(patientID, doctorAssigned));
    }

    // Method to display all stored records in this instance
    public void displayRecord() {
        if (records.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        for (RecordEntry<T1, T2> entry : records) {
            System.out.println("Patient ID      : " + entry.patientID);
            System.out.println("Doctor Assigned : " + entry.doctorAssigned);
            System.out.println("---------------------------------------");
        }
    }
}

public class HospitalRecordSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 1. Generic object for Alphanumeric Patient ID and Doctor Name
        PatientRecord<String, String> alphanumericRecords = new PatientRecord<>();

        // 2. Generic object for Numeric Patient ID (entered as String) and Doctor Name
        PatientRecord<String, String> numericStringRecords = new PatientRecord<>();

        System.out.println("=== Enter Alphanumeric Patient Records ===");
        System.out.print("How many alphanumeric patient records do you want to add? ");
        int n1 = Integer.parseInt(br.readLine().trim());

        for (int i = 0; i < n1; i++) {
            System.out.println("\nRecord " + (i + 1) + ":");
            System.out.print("Enter Alphanumeric Patient ID (e.g., PAT101A): ");
            String alphaId = br.readLine().trim();

            System.out.print("Enter Doctor Assigned: ");
            String doctorName = br.readLine().trim();

            alphanumericRecords.addRecord(alphaId, doctorName);
        }

        System.out.println("\n=== Enter Numeric Patient Records (as String) ===");
        System.out.print("How many numeric patient records do you want to add? ");
        int n2 = Integer.parseInt(br.readLine().trim());

        for (int i = 0; i < n2; i++) {
            System.out.println("\nRecord " + (i + 1) + ":");
            System.out.print("Enter Numeric Patient ID (e.g., 202501): ");
            String numericId = br.readLine().trim();

            System.out.print("Enter Doctor Assigned: ");
            String doctorName = br.readLine().trim();

            numericStringRecords.addRecord(numericId, doctorName);
        }

        // Display all stored records
        System.out.println("\n=======================================");
        System.out.println("   ALPHANUMERIC PATIENT ID RECORDS     ");
        System.out.println("=======================================");
        alphanumericRecords.displayRecord();

        System.out.println("\n=======================================");
        System.out.println("  NUMERIC (STRING) PATIENT ID RECORDS  ");
        System.out.println("=======================================");
        numericStringRecords.displayRecord();

        br.close();
    }
}
