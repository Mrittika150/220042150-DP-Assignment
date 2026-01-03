public class Main {

    public static void main(String[] args) {

        SmartDevice device = SmartDeviceFactory.createDevice("light");
        device = new EnergyMonitorDecorator(device);
        device = new VoiceControlDecorator(device);

        ControlStrategy strategy = new MobileAppControl();
        DeviceSetupTemplate setup = new SmartDeviceSetup(strategy);

        setup.setupDevice(device);
    }
}
