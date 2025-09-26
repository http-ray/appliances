package appliances;

import java.awt.Color;
import java.util.*;

public class AppliancesTester {
    public static void main(String[] args) {
        try {
            Refrigerator r = new Refrigerator("LG123", Color.WHITE, 110);
            WashingMachine w = new WashingMachine("WhirlpoolX", Color.WHITE, 220);
            AirPurifier a = new AirPurifier("DysonAir", Color.WHITE, 110);

            // Test Power & Cycles
            r.powerOn();
            r.runCycle();

            try {
                w.runCycle(); // should throw
            } catch (PowerException ex) {
                System.out.println("Expected: " + ex.getMessage());
            }

            try {
                a.connectWifi("HomeNet", "123"); // too short
            } catch (NetworkException ex) {
                System.out.println("Network fail: " + ex.getMessage());
            }

            try {
                w.setSpinRpm(2000);
            } catch (InvalidSetting | ClassCastException ex) {
                System.out.println("Multi-catch handled: " + ex.getMessage());
            }

            // Polymorphism
            List<Appliance> appliances = List.of(r, w, a);
            for (Powerable p : appliances) {
                System.out.println(p + ": status=" + p.powerStatus() + ", watts=" + ((MeasurableEnergy)p).watts());
            }

            Powerable.safeShutdownAll(appliances);

            // Report
            InventoryIO.saveEnergyReport("energy_report.txt", appliances);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("Finally: All devices should be off now.");
        }
    }
}
