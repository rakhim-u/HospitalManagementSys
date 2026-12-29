public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        if (isValidText(diagnosis)) {
            this.diagnosis = diagnosis.trim();
        } else {
            this.diagnosis = "Not assigned";
        }
        if (isValidMoney(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0;
        }
    }

    private boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    private boolean isValidMoney(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }

    private boolean isValidPositiveAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (isValidText(diagnosis)) {
            this.diagnosis = diagnosis.trim();
            return true;
        }
        return false;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositiveAmount(amount)) {
            return false;
        }
        double updated = this.outstandingBalance + amount;
        if (!Double.isFinite(updated)) {
            return false;
        }
        this.outstandingBalance = updated;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidPositiveAmount(amount) || amount > this.outstandingBalance) {
            return false;
        }
        this.outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient [" + id + "] " + getName() + ", age=" + getAge()
                + ", diagnosis='" + diagnosis + "', balance=" + outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient{" + formatIdTag() + ", name='" + getName() + "', age=" + getAge()
                + ", diagnosis='" + diagnosis + "', outstandingBalance=" + outstandingBalance + "}";
    }
}