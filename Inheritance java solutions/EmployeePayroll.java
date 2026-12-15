class Employee {

    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
        System.out.println("Employee default constructor called");
    }

    // Parameterized constructor
    Employee(int id, String name, double basicSalary) {

        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {

        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {

    double bonusPercentage;
    int teamSize;

    // Default constructor
    Manager() {

        super();

        System.out.println("Manager default constructor called");
    }

    // Parameterized constructor
    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {

        super(id, name, basicSalary);

        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    double calculateSalary() {

        double bonus = basicSalary * bonusPercentage / 100;

        return basicSalary + bonus;
    }

    void display() {

        super.display();

        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class EmployeePayroll {

    public static void main(String[] args) {

        // Manager with complete details
        Manager m1 = new Manager(101, "Arun", 50000, 20, 10);

        System.out.println("\n--- Manager 1 Details ---");
        m1.display();

        // Manager without details
        Manager m2 = new Manager();

        System.out.println("\n--- Manager 2 Details ---");
        m2.display();
    }
}
