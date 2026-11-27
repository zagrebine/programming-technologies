package bridge;

import bridge.device.Radio;
import bridge.device.TV;
import bridge.remote.RemoteControl;
import bridge.remote.AdvancedRemoteControl;

public class BridgeMain {
    public static void main(String[] args) {
        RemoteControl tvRemote = new RemoteControl(new TV());

        tvRemote.turnOn();
        tvRemote.turnOff();

        System.out.println();

        AdvancedRemoteControl radioRemote = new AdvancedRemoteControl(new Radio());

        radioRemote.turnOn();
        radioRemote.changeVolume(30);
        radioRemote.mute();
        radioRemote.turnOff();
    }
}