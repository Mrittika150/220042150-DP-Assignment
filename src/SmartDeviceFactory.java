public class SmartDeviceFactory {

    public static SmartDevice createDevice(String type) {
        return switch (type.toLowerCase()) {
            case "light" -> new SmartLight();
            case "fan" -> new SmartFan();
            default -> throw new IllegalArgumentException("Invalid device type");
        };
    }
}
