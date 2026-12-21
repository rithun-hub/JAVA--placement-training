abstract class Employee {

    final int employeeId;
    String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract void calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
    }
}

class TeachingStaff extends Employee {

    TeachingStaff(int id, String name) {
        super(id, name);
    }

    void calculateSalary() {
        System.out.println("Teaching Staff Salary: Rs. 50000");
    }
}

class AdministrativeStaff extends Employee {

    AdministrativeStaff(int id, String name) {
        super(id, name);
    }

    void calculateSalary() {
        System.out.println("Administrative Staff Salary: Rs. 30000");
    }
}

public class University {

    public static void main(String[] args) {

        TeachingStaff t = new TeachingStaff(101, "Rithun");
        AdministrativeStaff a = new AdministrativeStaff(102, "Arun");

        t.displayDetails();
        t.calculateSalary();

        System.out.println();

        a.displayDetails();
        a.calculateSalary();
    }
}