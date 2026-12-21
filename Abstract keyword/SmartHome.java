abstract class Device {

    final int deviceId;

    Device(int id) {
        deviceId = id;
    }

    void switchOff() {
        System.out.println("Device Switched OFF");
    }

    abstract void performOnAction();
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    void performOnAction() {
        System.out.println("Light Switched ON");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    void performOnAction() {
        System.out.println("Fan Switched ON");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    void performOnAction() {
        System.out.println("Air Conditioner Switched ON");
    }
}

public class SmartHome {

    public static void main(String[] args) {

        Light l = new Light(101);
        Fan f = new Fan(102);
        AirConditioner a = new AirConditioner(103);

        l.performOnAction();
        l.switchOff();

        f.performOnAction();
        f.switchOff();

        a.performOnAction();
        a.switchOff();
    }
}