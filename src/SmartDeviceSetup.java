public class SmartDeviceSetup extends DeviceSetupTemplate {

    private ControlStrategy controlStrategy;

    public SmartDeviceSetup(ControlStrategy controlStrategy) {
        this.controlStrategy = controlStrategy;
    }

    protected void configureDevice(SmartDevice device) {
        System.out.println("Configuring: " + device.getName());
        controlStrategy.control(device);
    }
}
