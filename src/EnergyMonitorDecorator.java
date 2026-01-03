public class EnergyMonitorDecorator extends DeviceDecorator {

    public EnergyMonitorDecorator(SmartDevice device) {
        super(device);
    }

    public String getName() {
        return device.getName() + " with Energy Monitoring";
    }

    public void operate() {
        device.operate();
        System.out.println("Tracking energy consumption");
    }
}
