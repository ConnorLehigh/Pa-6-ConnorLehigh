import java.util.*;

public class EmergencyRoom {
    private PriorityQueue<Patient> triageQueue;
    private ArrayList<MedicalRecord> medicalRecords;
    private LinkedList<Patient> treatmentRoomQueue;
    private Queue<Prescription> prescriptionQueue;
    private Stack<String> operationHistory;
    private ArrayList<Patient> patientDB;

    /**
     * O(1)
     */
    public EmergencyRoom() {
        triageQueue = new PriorityQueue<>();
        medicalRecords = new ArrayList<>();
        treatmentRoomQueue = new LinkedList<>();
        prescriptionQueue = new LinkedList<>();
        operationHistory = new Stack<>();
        patientDB = new ArrayList<>();
    }

    /**
     * O(n)
     */
    public void admitPatient(Patient p) {
        triageQueue.add(p);

        int insertIndex = Collections.binarySearch(patientDB, p, Comparator.comparing(Patient::getId));
        if (insertIndex < 0) {
            insertIndex = -insertIndex - 1;
        }
        patientDB.add(insertIndex, p);

        operationHistory.push("Admitted patient: " + p.getId());
        System.out.println("Patient admitted: " + p.getId());
    }

    /**
     * O(log n)
     */
    public Patient treatNextPatient() {
        if (triageQueue.isEmpty()) {
            return null;
        }

        Patient p = triageQueue.poll();

        int index = Collections.binarySearch(patientDB, p, Comparator.comparing(Patient::getId));
        if (index >= 0) {
            treatmentRoomQueue.add(p);
            operationHistory.push("Treating patient: " + p.getId());
            return p;
        }

        return null;
    }

    /**
     * O(n)
     */
    public void completePatientTreatment(String patientID) {
        Patient patient = null;
        for (Patient p : treatmentRoomQueue) {
            if (p.getId().equals(patientID)) {
                patient = p;
                break;
            }
        }

        if (patient != null) {
            treatmentRoomQueue.remove(patient);
            patient.setTreated(true);
            operationHistory.push("Completed treatment for patient: " + patientID);
            System.out.println("Treatment completed for patient: " + patientID);
        }
    }

    /**
     * O(1)
     */
    public void addMedicalRecord(MedicalRecord mr) {
        medicalRecords.add(mr);
        operationHistory.push("Added medical record: " + mr.getId());
        System.out.println("Medical record added: " + mr.getId());
    }

    /**
     * O(1)
     */
    public void issuePrescription(Prescription p) {
        prescriptionQueue.add(p);
        operationHistory.push("Issued prescription: " + p.getId());
        System.out.println("Prescription issued: " + p.getId());
    }

    /**
     * O(1)
     */
    public Prescription fillNextPrescription() {
        if (prescriptionQueue.isEmpty()) {
            return null;
        }

        Prescription p = prescriptionQueue.poll();
        p.setFilled(true);
        operationHistory.push("Filled prescription: " + p.getId());
        return p;
    }

    /**
     * O(n)
     */
    public List<Patient> getTriageWaitingList() {
        return new ArrayList<>(triageQueue);
    }

    /**
     * O(n)
     */
    public List<Patient> getPatientsInTreatment() {
        return new ArrayList<>(treatmentRoomQueue);
    }

    /**
     * O(1)
     */
    public int getPendingPrescriptionsCount() {
        return prescriptionQueue.size();
    }

    /**
     * O(1)
     */
    public boolean undoLastOperation() {
        if (operationHistory.isEmpty()) {
            return false;
        }

        String operation = operationHistory.pop();
        System.out.println("Undone operation: " + operation);
        return true;
    }

    /**
     * O(n)
     */
    public List<String> getOperationHistory() {
        return new ArrayList<>(operationHistory);
    }

    /**
     * O(n)
     */
    public List<Pair<String, Double>> getAverageWaitingTimeBySeverity() {
        Map<String, List<Long>> waitingTimes = new HashMap<>();

        for (String severity : Patient.EMERGENCY_SEVERITY_LEVELS) {
            waitingTimes.put(severity, new ArrayList<>());
        }

        for (Patient p : triageQueue) {
            waitingTimes.get(p.getSeverity()).add(p.getWaitingTime());
        }

        List<Pair<String, Double>> result = new ArrayList<>();
        for (String severity : Patient.EMERGENCY_SEVERITY_LEVELS) {
            List<Long> times = waitingTimes.get(severity);
            double average = 0.0;
            if (!times.isEmpty()) {
                long sum = 0;
                for (long time : times) {
                    sum += time;
                }
                average = (double) sum / times.size();
            }
            result.add(new Pair<>(severity, average));
        }

        return result;
    }

    /**
     * O(n)
     */
    public List<Pair<String, Integer>> getPatientCountBySeverity() {
        Map<String, Integer> counts = new HashMap<>();

        for (String severity : Patient.EMERGENCY_SEVERITY_LEVELS) {
            counts.put(severity, 0);
        }

        for (Patient p : patientDB) {
            counts.put(p.getSeverity(), counts.get(p.getSeverity()) + 1);
        }

        List<Pair<String, Integer>> result = new ArrayList<>();
        for (String severity : Patient.EMERGENCY_SEVERITY_LEVELS) {
            result.add(new Pair<>(severity, counts.get(severity)));
        }

        return result;
    }

    /**
     * O(1)
     */
    public double getTreatmentRoomUtilization(int rooms) {
        if (rooms == 0) {
            return 0.0;
        }
        return (double) treatmentRoomQueue.size() / rooms * 100.0;
    }
}