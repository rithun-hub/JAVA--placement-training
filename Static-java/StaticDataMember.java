class Student {

    int id;
    String name;

    static String college = "HICET";

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name + " " + college);
    }
}

public class StaticDataMember {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rithun");
        Student s2 = new Student(102, "Arun");

        s1.display();
        s2.display();
    }
}