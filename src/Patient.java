public class Patient extends Person implements Billable {

    private String diagnosis;
    private double outstandingBalance;
    boolean hasBalance() {
        return outstandingBalance > 0;
    }

    public Patient() {
        super();
        diagnosis = "Not assigned";
        outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);

        if (diagnosis != null && !diagnosis.trim().isEmpty()) {
            this.diagnosis = diagnosis;
        } else {
            this.diagnosis = "Not assigned";
        }

        if (Double.isFinite(outstandingBalance) && outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (diagnosis != null && !diagnosis.trim().isEmpty()) {
            this.diagnosis = diagnosis;
            return true;
        }
        return false;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }

        double newBalance = outstandingBalance + amount;

        if (!Double.isFinite(newBalance)) {
            return false;
        }

        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }

        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Outstanding Balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient{id=" + getId()
                + ", name='" + getName()
                + "', age=" + getAge()
                + ", diagnosis='" + diagnosis
                + "', balance=" + outstandingBalance + "}";
    }
}