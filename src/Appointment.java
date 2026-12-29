public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayAppointment() {
        System.out.println("Appointment Details -> " + details);
        System.out.print("  Patient: ");
        if (patient != null) {
            patient.displayInfo();
        } else {
            System.out.println("Not assigned");
        }
        System.out.print("  Doctor: ");
        if (doctor != null) {
            doctor.displayInfo();
        } else {
            System.out.println("Not assigned");
        }
    }
}