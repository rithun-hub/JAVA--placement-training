class Institution {

    String name;
    String location;

    // Constructor
    Institution(String name, String location) {

        this.name = name;
        this.location = location;

        System.out.println("Institution object created");
    }

    void cleanup() {

        System.out.println("Institution cleaned up");
    }
}


// Child class
class College extends Institution {

    String affiliatedUniversity;
    int numberOfDepartments;

    // Constructor
    College(String name, String location,
            String affiliatedUniversity,
            int numberOfDepartments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;

        System.out.println("College object created");
    }

    void cleanup() {

        System.out.println("College cleaned up");

        super.cleanup();
    }
}


// Child class
class Department extends College {

    String departmentName;
    String hod;

    // Constructor
    Department(String name, String location,
               String affiliatedUniversity,
               int numberOfDepartments,
               String departmentName,
               String hod) {

        super(name, location, affiliatedUniversity,
              numberOfDepartments);

        this.departmentName = departmentName;
        this.hod = hod;

        System.out.println("Department object created");
    }

    void display() {

        System.out.println("\n--- Department Details ---");

        System.out.println("Institution: " + name);
        System.out.println("Location: " + location);

        System.out.println("Affiliated University: "
                           + affiliatedUniversity);

        System.out.println("Number of Departments: "
                           + numberOfDepartments);

        System.out.println("Department Name: " + departmentName);
        System.out.println("HOD: " + hod);
    }

    void cleanup() {

        System.out.println("Department cleaned up");

        super.cleanup();
    }
}


// Main class
public class UniversityHierarchy {

    public static void main(String[] args) {

        Department d1 = new Department(
            "ABC Institution",
            "Coimbatore",
            "Anna University",
            8,
            "Information Technology",
            "Dr. Kumar"
        );

        d1.display();

        System.out.println("\n--- Cleanup Process ---");

        d1.cleanup();

        // Release the reference
        d1 = null;
    }
}