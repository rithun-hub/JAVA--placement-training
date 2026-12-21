abstract class RobotModule {

    final int moduleId;

    RobotModule(int id) {
        moduleId = id;
    }

    void initialize() {
        System.out.println("Module Initialized: " + moduleId);
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Navigation Module: Moving Robot");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Object Detection: Detecting Objects");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Obstacle Avoidance: Avoiding Obstacles");
    }
}

public class RobotSystem {

    public static void main(String[] args) {

        Navigation n = new Navigation(101);
        ObjectDetection o = new ObjectDetection(102);
        ObstacleAvoidance a = new ObstacleAvoidance(103);

        n.initialize();
        n.executeOperation();

        System.out.println();

        o.initialize();
        o.executeOperation();

        System.out.println();

        a.initialize();
        a.executeOperation();
    }
}