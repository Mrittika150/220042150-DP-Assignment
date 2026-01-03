public class VoiceAssistantControl implements ControlStrategy {

    public void control(SmartDevice device) {
        System.out.println("Controlling via Voice Assistant");
        device.operate();
    }
}
