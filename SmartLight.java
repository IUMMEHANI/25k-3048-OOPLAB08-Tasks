package ABSTRACT_CLASSES;

interface SmartDevice {
    void turnOn();
    void turnOff();
}
class SmartLight implements SmartDevice {
    public void turnOn() {
        System.out.println("Smart Light is ON");
    }

    public void turnOff() {
        System.out.println("Smart Light is OFF");
    }
}
class SmartFan implements SmartDevice {
    public void turnOn() {
        System.out.println("Smart Fan is ON");
    }

    public void turnOff() {
        System.out.println("Smart Fan is OFF");
    }
}
class Main2 {
    public static void main(String[] args) {
        SmartDevice d;
        d = new SmartLight();
        d.turnOn();
        d.turnOff();
        d = new SmartFan();
        d.turnOn();
        d.turnOff();
    }
}
