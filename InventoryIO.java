package appliances;

import java.io.*;
import java.util.Collection;

public class InventoryIO {
    public static void saveEnergyReport(String path, Collection<? extends MeasurableEnergy> items) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (MeasurableEnergy m : items) {
                String line = m.getClass().getSimpleName() + " -> "
                        + String.format("%.2f", m.kWhPerDay()) + " kWh/day";
                bw.write(line);
                bw.newLine();
            }
        }
    }
}
