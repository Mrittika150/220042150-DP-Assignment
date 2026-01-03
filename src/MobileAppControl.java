public class MobileAppControl implements ControlStrategy {

    public void control(SmartDevice device) {
        System.out.println("Controlling via Mobile App");
        device.operate();
    }
}
