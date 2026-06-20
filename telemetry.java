package digitalTwin;

public class telemetry {

    private String timestamp;
    private int cpuUsage;
    private int ramUsage;
    private int gpuUsage;
    private int temperature;
    private double battery;
    private int fanRpm;
    private double powerWatts;
    private double diskUsage;
    private double networkMbps;

    public telemetry(String timestamp,
                     int cpuUsage,
                     int ramUsage,
                     int gpuUsage,
                     int temperature,int fanRpm,
                     double battery,
                     
                     double powerWatts,
                     double diskUsage,
                     double networkMbps) {

        this.timestamp = timestamp;
        this.cpuUsage = cpuUsage;
        this.ramUsage = ramUsage;
        this.gpuUsage = gpuUsage;
        this.temperature = temperature;
        this.battery = battery;
        this.fanRpm = fanRpm;
        this.powerWatts = powerWatts;
        this.diskUsage = diskUsage;
        this.networkMbps = networkMbps;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public int getCpuUsage() {
        return cpuUsage;
    }

    public int getRamUsage() {
        return ramUsage;
    }

    public int getGpuUsage() {
        return gpuUsage;
    }

    public int getTemperature() {
        return temperature;
    }

    public double getBattery() {
        return battery;
    }

    public int getFanRpm() {
        return fanRpm;
    }

    public double getPowerWatts() {
        return powerWatts;
    }

    public double getDiskUsage() {
        return diskUsage;
    }

    public double getNetworkMbps() {
        return networkMbps;
    }

    @Override
    public String toString() {
        return "Telemetry{" +
                "timestamp='" + timestamp + '\'' +
                ", cpuUsage=" + cpuUsage +
                ", ramUsage=" + ramUsage +
                ", gpuUsage=" + gpuUsage +
                ", temperature=" + temperature +
                ", battery=" + battery +
                ", fanRpm=" + fanRpm +
                ", powerWatts=" + powerWatts +
                ", diskUsage=" + diskUsage +
                ", networkMbps=" + networkMbps +
                '}';
    }
}