public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (name != null && !name.isBlank()) {
            this.name = name.trim();
        } else {
            this.name = "General";
        }
        this.doctors = doctors != null ? doctors : new Doctor[0];
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public void displayDepartmentInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                System.out.print("  - ");
                doctor.displayInfo();
            }
        }
    }
}