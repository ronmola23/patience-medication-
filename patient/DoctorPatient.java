//package patient;

public class DoctorPatient extends Patient {
    private String assignedDoctor;

    public DoctorPatient(String name, int age, String medicalHistory, String assignedDoctor) {
        super(name, age, medicalHistory);
        this.assignedDoctor = assignedDoctor;
    }

    public String getAssignedDoctor() {
        return assignedDoctor;
    }

    @Override
    public String toString() {
        return super.toString() + ", assignedDoctor='" + assignedDoctor + "'";
    }
}
