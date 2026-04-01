package ticket.booking.entities;
import java.util.List;
import java.util.Map;

public class Train {
    private String trainId;
    private String trainNo;
    private List<List<Integer>> trainSeats;
    private Map<String,String> stationTimes;
    private List<String> stations;

    public Train(){};

    public Train(String trainId, String trainNo, List<List<Integer>> trainSeats, Map<String,String> stationTimes, List<String> stations){
        this.trainId = trainId;
        this.trainNo = trainNo;
        this.trainSeats = trainSeats;
        this.stationTimes = stationTimes;
        this.stations = stations;
    };

    public String getTrainId() {
        return trainId;
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public String getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public Map<String, String> getStationTimes() {
        return stationTimes;
    }

    public void setStationTimes(Map<String, String> stationTimes) {
        this.stationTimes = stationTimes;
    }

    public List<List<Integer>> getTrainSeats() {
        return trainSeats;
    }

    public void setTrainSeats(List<List<Integer>> trainSeats) {
        this.trainSeats = trainSeats;
    }

    public List<String> getStations() {
        return stations;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }

    public String grtTrainInfo(){
        return String.format("Train ID: %s Train No: %s", trainId, trainNo);
    }
}
