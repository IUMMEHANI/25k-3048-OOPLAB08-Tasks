package ABSTRACT_CLASSES;

abstract class Appliance {
    abstract void start();
}
interface RemoteControl {
    void controlRemotely();
}
class SmartWashingMachine extends Appliance implements RemoteControl {
    void start() {
        System.out.println("Washing Machine started");
    }
    public void controlRemotely() {
        System.out.println("Washing Machine controlled remotely");
    }
}
class SmartRefrigerator extends Appliance {

    void start() {
        System.out.println("Refrigerator started cooling");
    }
}
class SmartAirConditioner extends Appliance implements RemoteControl {
    void start() {
        System.out.println("Air Conditioner started");
    }
    public void controlRemotely() {
        System.out.println("Air Conditioner controlled remotely");
    }
}
class Main5 {
    public static void main(String[] args) {
        Appliance a1 = new SmartWashingMachine();
        Appliance a2 = new SmartRefrigerator();
        Appliance a3 = new SmartAirConditioner();
        a1.start();
        a2.start();
        a3.start();
        System.out.println();
        RemoteControl r1 = new SmartWashingMachine();
        RemoteControl r2 = new SmartAirConditioner();
        r1.controlRemotely();
        r2.controlRemotely();
    }
}
