public class Employee {

    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int totalEmployees = 0;

    Employee(String name, double salary) {

        this.employeeId = nextId++;
        this.name = name;
        this.salary = salary;

        totalEmployees++;
    }

    void display() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }

    static void displayTotalEmployees() {

        System.out.println("Total Employees: " + totalEmployees);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Rithun", 25000);
        Employee e2 = new Employee("Arun", 30000);
        Employee e3 = new Employee("Karthi", 35000);
        Employee e4 = new Employee("Vijay", 40000);
        Employee e5 = new Employee("Ajay", 45000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayTotalEmployees();
    }
}