package bridge.device;

public class Radio implements Device {
    @Override
    public void turnOn() {
        System.out.println("Радио включено");
    }

    @Override
    public void turnOff() {
        System.out.println("Радио выключено");
    }

    @Override
    public void setVolume(int volume) {
        System.out.println("Громкость радио: " + volume);
    }
}