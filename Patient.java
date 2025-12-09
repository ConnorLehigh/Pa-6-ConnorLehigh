import java.time.LocalDateTime;
import java.time.Duration;

public class Patient implements Comparable<Patient> {
    public static final String[] EMERGENCY_SEVERITY_LEVELS = { "CRITICAL", "URGENT", "STANDARD", "NON_URGENT" };

    private String id;
    private String name;
    private int age;
    private String severity;
    private String symptoms;
    private LocalDateTime arrivalTime;
    private boolean treated;

    public Patient(String id, String name, int age, String severity, String symptoms) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.severity = severity;
        this.symptoms = symptoms;
        this.arrivalTime = LocalDateTime.now();
        this.treated = false;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSeverity() {
        return severity;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public boolean isTreated() {
        return treated;
    }

    public void setTreated(boolean treated) {
        this.treated = treated;
    }

    @Override
    public int compareTo(Patient other) {
        int thisSeverityIndex = getSeverityIndex(this.severity);
        int otherSeverityIndex = getSeverityIndex(other.severity);

        if (thisSeverityIndex != otherSeverityIndex) {
            return thisSeverityIndex - otherSeverityIndex;
        }
        return this.arrivalTime.compareTo(other.arrivalTime);
    }

    private int getSeverityIndex(String severity) {
        for (int i = 0; i < EMERGENCY_SEVERITY_LEVELS.length; i++) {
            if (EMERGENCY_SEVERITY_LEVELS[i].equals(severity)) {
                return i;
            }
        }
        return EMERGENCY_SEVERITY_LEVELS.length;
    }

    public long getWaitingTime() {
        return Duration.between(arrivalTime, LocalDateTime.now()).getSeconds();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Patient patient = (Patient) o;
        return id.equals(patient.id);
    }

    @Override
    public String toString() {
        return String.format("Patient[ID=%s, Name=%s, Age=%d, Severity=%s, Symptoms=%s, Treated=%s]",
                id, name, age, severity, symptoms, treated);
    }
}