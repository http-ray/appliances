package appliances;

import java.awt.Color;

public class AirPurifier extends Appliance implements SmartDevice {
    private int fanLevel = 1;

    public AirPurifier(String model, Color color, int voltage) {
        super(model, color, voltage);
    }

    public void setFanLevel(int lvl) {
        if (lvl < 1 || lvl > 5) throw new InvalidSetting("Fan level must be 1–5");
        this.fanLevel = lvl;
    }

    @Override
    public void runCycle() throws PowerException {
        if (!on) throw new PowerException("AirPurifier is off");
        System.out.println(model + " purifying at level " + fanLevel);
    }

    @Override
    public double watts() {
        return on ? 60 + fanLevel * 10 : 1;
    }

    @Override
    public void connectWifi(String ssid, String password) throws NetworkException {
        if (password == null || password.length() < 8)
            throw new NetworkException("Password must be at least 8 chars");
        System.out.println(model + " connected to WiFi " + ssid);
    }

    @Override
    public void disconnectWifi() {
        System.out.println(model + " WiFi disconnected.");
    }

    @Override
    public void powerOn() { on = true; }
    @Override
    public void powerOff() { on = false; }
    @Override
    public boolean isOn() { return on; }
}
