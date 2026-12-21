abstract class Employee {

    String name;
    final String policyCode;

    Employee(String name, String code) {
        this.name = name;
        policyCode = code;
    }

    void recordAttendance() {
        System.out.println(name + " Attendance Recorded");
    }

    abstract void calculateSalaryDeduction();

    void generateReport() {
        System.out.println("Employee: " + name);
        System.out.println("Policy Code: " + policyCode);
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String name, String code) {
        super(name, code);
    }

    void calculateSalaryDeduction() {
        System.out.println("Permanent Employee Deduction: Rs. 500");
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String name, String code) {
        super(name, code);
    }

    void calculateSalaryDeduction() {
        System.out.println("Contract Employee Deduction: Rs. 1000");
    }
}

public class Attendance {

    public static void main(String[] args) {

        PermanentEmployee p = new PermanentEmployee("Rithun", "P101");
        ContractEmployee c = new ContractEmployee("Arun", "C102");

        p.recordAttendance();
        p.generateReport();
        p.calculateSalaryDeduction();

        System.out.println();

        c.recordAttendance();
        c.generateReport();
        c.calculateSalaryDeduction();
    }
}