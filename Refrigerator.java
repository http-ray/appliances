package appliances;

import java.awt.Color;

public class Refrigerator extends Appliance implements SmartDevice {
    private int temperature = 4;

    public Refrigerator(String model, Color color, int voltage) {
        super(model, color, voltage);
    }

    public void setTemperature(int c) {
        if (c < -30 || c > 10) throw new InvalidSetting("Temperature out of range");
        this.temperature = c;
    }

    @Override
    public void runCycle() throws PowerException {
        if (!on) throw new PowerException("Refrigerator is off");
        System.out.println(model + " chilling at " + temperature + "°C");
    }

    @Override
    public double watts() {
        return on ? 120 : 2;
    }

    @Override
    public void connectWifi(String ssid, String password) throws NetworkException {
        if (ssid == null || ssid.isBlank()) throw new NetworkException("SSID required");
        System.out.println(model + " connected to WiFi: " + ssid);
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
