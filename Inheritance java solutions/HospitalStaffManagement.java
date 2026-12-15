class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculateSalary() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Salary: Rs." + calculateSalary());
    }
}

class Doctor extends Staff {
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           double consultationFee, int patientsSeen) {

        super(id, name, salary);
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    @Override
    double calculateSalary() {
        return salary + (consultationFee * patientsSeen);
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;
    double nightAllowance;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber, double nightAllowance) {

        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
        this.nightAllowance = nightAllowance;
    }

    @Override
    double calculateSalary() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + nightAllowance;
        }

        return salary;
    }
}

class Technician extends Staff {
    String labName;
    double certificationBonus;

    Technician(int id, String name, double salary,
               String labName, double certificationBonus) {

        super(id, name, salary);
        this.labName = labName;
        this.certificationBonus = certificationBonus;
    }

    @Override
    double calculateSalary() {
        return salary + certificationBonus;
    }
}

public class HospitalStaffManagement {
    public static void main(String[] args) {

        Staff[] staffMembers = {
            new Doctor(101, "Arun", 50000, 500, 20),
            new Nurse(102, "Priya", 30000, "Night", 5, 5000),
            new Technician(103, "Kumar", 35000, "Blood Lab", 3000)
        };

        System.out.println("HOSPITAL PAYROLL REPORT");
        System.out.println("-----------------------");

        for (Staff s : staffMembers) {
            s.display();
            System.out.println("-----------------------");
        }
    }
}