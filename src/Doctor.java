public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        if (isValidText(specialization)) {
            this.specialization = specialization.trim();
        } else {
            this.specialization = "Not assigned";
        }
        if (isValidMoney(salary)) {
            this.salary = salary;
        } else {
            this.salary = 0;
        }
    }

    private boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    private boolean isValidMoney(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public boolean setSpecialization(String specialization) {
        if (isValidText(specialization)) {
            this.specialization = specialization.trim();
            return true;
        }
        return false;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSalary(double salary) {
        if (isValidMoney(salary)) {
            this.salary = salary;
            return true;
        }
        return false;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor [" + id + "] " + getName() + ", age=" + getAge()
                + ", specialization='" + specialization + "', salary=" + salary);
    }

    @Override
    public String toString() {
        return "Doctor{" + formatIdTag() + ", name='" + getName() + "', age=" + getAge()
                + ", specialization='" + specialization + "', salary=" + salary + "}";
    }
}