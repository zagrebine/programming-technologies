package bridge.remote;

import bridge.device.Device;

public class AdvancedRemoteControl extends RemoteControl {
    public AdvancedRemoteControl(Device device) {
        super(device);
    }

    public void changeVolume(int volume) {
        device.setVolume(volume);
    }

    public void mute() {
        device.setVolume(0);
    }
}