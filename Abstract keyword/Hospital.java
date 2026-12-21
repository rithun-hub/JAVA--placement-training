abstract class Patient {

    final int patientId;
    String name;

    Patient(int id, String name) {
        patientId = id;
        this.name = name;
    }

    abstract void calculateTreatmentCharge();

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }
}

class Inpatient extends Patient {

    Inpatient(int id, String name) {
        super(id, name);
    }

    void calculateTreatmentCharge() {
        System.out.println("Inpatient Charge: Rs. 10000");
    }
}

class Outpatient extends Patient {

    Outpatient(int id, String name) {
        super(id, name);
    }

    void calculateTreatmentCharge() {
        System.out.println("Outpatient Charge: Rs. 1000");
    }
}

public class Hospital {

    public static void main(String[] args) {

        Inpatient i = new Inpatient(101, "Rithun");
        Outpatient o = new Outpatient(102, "Arun");

        i.displayDetails();
        i.calculateTreatmentCharge();

        System.out.println();

        o.displayDetails();
        o.calculateTreatmentCharge();
    }
}