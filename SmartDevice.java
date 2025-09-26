package appliances;

public interface SmartDevice {
    void connectWifi(String ssid, String password) throws NetworkException;
    void disconnectWifi();
    default String ping() { return "pong"; }
}
