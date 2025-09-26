package appliances;

import java.util.Collection;

public interface Powerable {
    void powerOn() throws PowerException;
    void powerOff();
    boolean isOn();

    default String powerStatus() {
        return isOn() ? "ON" : "OFF";
    }

    static void safeShutdownAll(Collection<? extends Powerable> items) {
        for (Powerable p : items) {
            if (p.isOn()) p.powerOff();
        }
    }
}
