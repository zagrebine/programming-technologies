package bridge.device;

public class TV implements Device {
    @Override
    public void turnOn() {
        System.out.println("Телевизор включён");
    }

    @Override
    public void turnOff() {
        System.out.println("Телевизор выключен");
    }

    @Override
    public void setVolume(int volume) {
        System.out.println("Громкость телевизора: " + volume);
    }
}