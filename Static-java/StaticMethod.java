class Calculator {

    static int a = 10;
    static int b = 20;

    static void add() {

        System.out.println("Addition: " + (a + b));

    }

    static void multiply() {

        System.out.println("Multiplication: " + (a * b));

    }
}

public class StaticMethod {

    public static void main(String[] args) {

        Calculator.add();
        Calculator.multiply();

    }
}