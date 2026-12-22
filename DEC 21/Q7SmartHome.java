abstract class Device {
    final String deviceId;
    Device(String deviceId) { this.deviceId = deviceId; }
    void switchOff() { System.out.println(deviceId + " switched OFF"); }
    abstract void switchOn();
}
class Light extends Device {
    Light(String id) { super(id); }
    void switchOn() { System.out.println(deviceId + " light switched ON; brightness set"); }
}
class Fan extends Device {
    Fan(String id) { super(id); }
    void switchOn() { System.out.println(deviceId + " fan switched ON; speed set"); }
}
class AirConditioner extends Device {
    AirConditioner(String id) { super(id); }
    void switchOn() { System.out.println(deviceId + " air conditioner switched ON; cooling started"); }
}
public class Q7SmartHome {
    public static void main(String[] args) {
        Device[] devices = { new Light("L1"), new Fan("F1"), new AirConditioner("AC1") };
        for (Device device : devices) { device.switchOn(); device.switchOff(); }
    }
}
