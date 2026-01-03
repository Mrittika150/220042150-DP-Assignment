public abstract class DeviceSetupTemplate {

    public final void setupDevice(SmartDevice device) {
        connectToNetwork();
        configureDevice(device);
        finalizeSetup();
    }

    protected abstract void configureDevice(SmartDevice device);

    private void connectToNetwork() {
        System.out.println("Connecting device to network...");
    }

    private void finalizeSetup() {
        System.out.println("Device setup completed");
    }
}
