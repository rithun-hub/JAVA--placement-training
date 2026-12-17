public class Student {

    int studentId;
    String name;

    static int totalStudents = 0;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("-------------------");
    }

    static void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rithun");
        Student s2 = new Student(102, "Arun");
        Student s3 = new Student(103, "Karthi");
        Student s4 = new Student(104, "Vijay");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.displayTotalStudents();
    }
}