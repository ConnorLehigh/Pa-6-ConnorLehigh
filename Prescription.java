import java.time.LocalDateTime;

public class Prescription {
    private String id;
    private String patientID;
    private String medication;
    private String dosage;
    private LocalDateTime issuedTime;
    private boolean filled;

    public Prescription(String id, String patientID, String medication, String dosage) {
        this.id = id;
        this.patientID = patientID;
        this.medication = medication;
        this.dosage = dosage;
        this.issuedTime = LocalDateTime.now();
        this.filled = false;
    }

    public String getId() {
        return id;
    }

    public String getPatientID() {
        return patientID;
    }

    public String getMedication() {
        return medication;
    }

    public String getDosage() {
        return dosage;
    }

    public LocalDateTime getIssuedTime() {
        return issuedTime;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    @Override
    public String toString() {
        return String.format("Prescription[ID=%s, PatientID=%s, Medication=%s, Dosage=%s, Filled=%s]",
                id, patientID, medication, dosage, filled);
    }
}