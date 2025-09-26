package appliances;

import java.awt.Color;

public class WashingMachine extends Appliance {
    private int rpm = 800;

    public WashingMachine(String model, Color color, int voltage) {
        super(model, color, voltage);
    }

    public void setSpinRpm(int rpm) {
        if (rpm < 400 || rpm > 1600) throw new InvalidSetting("RPM out of range");
        this.rpm = rpm;
    }

    @Override
    public void runCycle() throws PowerException {
        if (!on) throw new PowerException("WashingMachine is off");
        System.out.println(model + " spinning at " + rpm + " rpm");
    }

    @Override
    public double watts() {
        return on ? 500 : 1;
    }

    @Override
    public void powerOn() { on = true; }
    @Override
    public void powerOff() { on = false; }
    @Override
    public boolean isOn() { return on; }
}
