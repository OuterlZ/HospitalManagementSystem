public class Doctor extends Person {

    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);

        if (specialization != null && !specialization.trim().isEmpty()) {
            this.specialization = specialization;
        } else {
            this.specialization = "Not assigned";
        }

        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        } else {
            this.salary = 0;
        }
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String specialization) {
        if (specialization != null && !specialization.trim().isEmpty()) {
            this.specialization = specialization;
            return true;
        }
        return false;
    }

    public boolean setSalary(double salary) {
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
            return true;
        }
        return false;
    }

    public String getDoctorCode() {
        return "DOC-" + id;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }

    @Override
    public String toString() {
        return "Doctor{id=" + getId()
                + ", name='" + getName()
                + "', age=" + getAge()
                + ", specialization='" + specialization
                + "', salary=" + salary + "}";
    }
}