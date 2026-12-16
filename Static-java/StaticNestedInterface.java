class Vehicle {

    interface Engine {

        void start();

    }
}

class Car implements Vehicle.Engine {

    public void start() {

        System.out.println("Car Engine Started");

    }
}

public class StaticNestedInterface {

    public static void main(String[] args) {

        Car obj = new Car();

        obj.start();

    }
}