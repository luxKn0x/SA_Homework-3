interface Device {
    void turnOn();

    void turnOff();
}


class TV implements Device {
    @Override
    public void turnOn() {
        System.out.println("TV is ON");
    }

    @Override
    public void turnOff() {
        System.out.println("TV is OFF");
    }
}


abstract class RemoteControl {
    protected Device device;

    protected RemoteControl(Device device) {
        this.device = device;
    }

    abstract void togglePower();
}


class BasicRemote extends RemoteControl {
    private boolean powerOn = false;

    public BasicRemote(Device device) {
        super(device);
    }

    @Override
    void togglePower() {
        if (powerOn) {
            device.turnOff();
        } else {
            device.turnOn();
        }
        powerOn = !powerOn;
    }
}

public class BridgeDemo {
    public static void main(String[] args) {
        Device tv = new TV();
        RemoteControl remote = new BasicRemote(tv);

        remote.togglePower();
        remote.togglePower();
    }
}
