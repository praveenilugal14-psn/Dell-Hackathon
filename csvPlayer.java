package digitalTwin;

import java.util.List;

public class csvPlayer {

    private List<telemetry> data;
    private int index = 0;

    public csvPlayer(List<telemetry> data) {
        this.data = data;
    }

    public telemetry getCurrentTelemetry() {
        return data.get(index);
    }

    public void next() {
        if(index < data.size() - 1) {
            index++;
        }
    }
}
