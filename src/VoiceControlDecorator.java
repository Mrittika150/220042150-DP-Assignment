public class VoiceControlDecorator extends DeviceDecorator {

    public VoiceControlDecorator(SmartDevice device) {
        super(device);
    }

    public String getName() {
        return device.getName() + " with Voice Control";
    }

    public void operate() {
        device.operate();
        System.out.println("Voice commands enabled");
    }
}
