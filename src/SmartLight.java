public class SmartLight implements SmartDevice {

    public String getName() {
        return "Smart Light";
    }

    public void operate() {
        System.out.println("Light is turned ON");
    }
}
