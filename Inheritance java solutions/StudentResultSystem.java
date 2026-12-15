class Person {

    String name;
    int age;

    // Person constructor
    Person(String name, int age) {

        this.name = name;
        this.age = age;

        System.out.println("Person constructor called");
    }

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}


// Child class of Person
class Student extends Person {

    int rollNumber;
    String department;

    // Student constructor
    Student(String name, int age, int rollNumber, String department) {

        super(name, age);

        this.rollNumber = rollNumber;
        this.department = department;

        System.out.println("Student constructor called");
    }

    void display() {

        super.display();

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}


// Child class of Student
class GraduateStudent extends Student {

    double cgpa;
    String thesisTitle;

    // GraduateStudent constructor
    GraduateStudent(String name, int age, int rollNumber,
                    String department, double cgpa,
                    String thesisTitle) {

        super(name, age, rollNumber, department);

        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;

        System.out.println("GraduateStudent constructor called");
    }

    // Calculate result
    String calculateResult() {

        if (cgpa >= 8.5) {

            return "Distinction";
        }
        else if (cgpa >= 7) {

            return "First Class";
        }
        else {

            return "Pass";
        }
    }

    // Display all details
    void display() {

        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + calculateResult());
    }
}


// Main class
public class StudentResultSystem {

    public static void main(String[] args) {

        // First Graduate Student
        GraduateStudent g1 = new GraduateStudent(
            "Arun", 23, 101, "Information Technology",
            9.2, "Artificial Intelligence"
        );

        System.out.println("\n===== STUDENT 1 DETAILS =====");
        g1.display();


        // Second Graduate Student
        GraduateStudent g2 = new GraduateStudent(
            "Kumar", 24, 102, "Computer Science",
            7.8, "Cloud Computing"
        );

        System.out.println("\n===== STUDENT 2 DETAILS =====");
        g2.display();


        // Third Graduate Student
        GraduateStudent g3 = new GraduateStudent(
            "Rahul", 25, 103, "Electronics",
            6.5, "Embedded Systems"
        );

        System.out.println("\n===== STUDENT 3 DETAILS =====");
        g3.display();

    }
}