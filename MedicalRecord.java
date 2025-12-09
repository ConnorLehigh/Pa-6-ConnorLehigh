import java.time.LocalDateTime;

public class MedicalRecord {
    private String id;
    private String patientID;
    private LocalDateTime recordDateTime;
    private String diagnosis;
    private String treatment;
    private String prescribedMedication;
    private String doctorName;

    public MedicalRecord(String id, String patientID, LocalDateTime recordDateTime,
            String diagnosis, String treatment, String prescribedMedication,
            String doctorName) {
        this.id = id;
        this.patientID = patientID;
        this.recordDateTime = recordDateTime;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.prescribedMedication = prescribedMedication;
        this.doctorName = doctorName;
    }

    public String getId() {
        return id;
    }

    public String getPatientID() {
        return patientID;
    }

    public LocalDateTime getRecordDateTime() {
        return recordDateTime;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getPrescribedMedication() {
        return prescribedMedication;
    }

    public String getDoctorName() {
        return doctorName;
    }

    @Override
    public String toString() {
        return String.format("MedicalRecord[ID=%s, PatientID=%s, DateTime=%s, Diagnosis=%s]",
                id, patientID, recordDateTime, diagnosis);
    }
}