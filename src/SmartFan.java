public class SmartFan implements SmartDevice {

    public String getName() {
        return "Smart Fan";
    }

    public void operate() {
        System.out.println("Fan is running");
    }
}
