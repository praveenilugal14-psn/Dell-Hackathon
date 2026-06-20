package digitalTwin;



public class healthService {

    public static int calculateHealth(telemetry t) {

        int score = 100;

        // CPU impact
        score -= t.getCpuUsage() / 5;

        // RAM impact
        score -= t.getRamUsage() / 10;

        // Temperature impact
        score -= t.getTemperature() / 4;

        // Battery impact
        score -= (100 - t.getBattery()) / 5;

        if(score < 0) {
            score = 0;
        }

        return score;
    }

    public static String getHealthStatus(int score) {

        if(score >= 80) {
            return "Excellent";
        }

        if(score >= 60) {
            return "Good";
        }

        if(score >= 40) {
            return "Warning";
        }

        return "Critical";
    }
}

