package digitalTwin;


//import Telemetry;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class csvReader {

    public List<telemetry> readFile(String filePath) {

        List<telemetry> telemetryList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(filePath))) {

            String line;

            // Skip header row
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String timestamp = data[0];
                int cpuUsage = Integer.parseInt(data[1]);
                int ramUsage = Integer.parseInt(data[2]);
                int gpuUsage = Integer.parseInt(data[3]);
                int temperature = Integer.parseInt(data[4]);
                int fanRpm = Integer.parseInt(data[5]);
                double battery = Double.parseDouble(data[6]);
                //int fanRpm = Integer.parseInt(data[5]);
                double powerWatts = Double.parseDouble(data[7]);
                double diskUsage = Double.parseDouble(data[8]);
                double networkMbps = Double.parseDouble(data[9]);

                telemetry t = new telemetry(
                    timestamp,
                    cpuUsage,
                    ramUsage,
                    gpuUsage,
                    temperature,fanRpm,
                    battery,
                    
                    powerWatts,
                    diskUsage,
                    networkMbps
                );

                telemetryList.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return telemetryList;
    }
}
