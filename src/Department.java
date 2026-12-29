public class Department {

    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            this.name = "Unnamed Department";
        }

        if (doctors != null) {
            this.doctors = doctors.clone();
        } else {
            this.doctors = new Doctor[0];
        }
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors.clone();
    }

    public void displayInfo() {
        System.out.println("\nDepartment: " + name);

        for (Doctor doctor : doctors) {
            if (doctor != null) {
                doctor.displayInfo();
                System.out.println("----------------");
            }
        }
    }

    @Override
    public String toString() {
        return "Department{name='" + name
                + "', doctors=" + doctors.length + "}";
    }
}