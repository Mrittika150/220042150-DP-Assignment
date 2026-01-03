public abstract class DeviceDecorator implements SmartDevice {
    protected SmartDevice device;

    protected DeviceDecorator(SmartDevice device) {
        this.device = device;
    }
}
