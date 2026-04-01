package ticket.booking.services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ticket.booking.entities.Train;

public class TrainService {
    
    private  List<Train> trainList;

    private ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    
    private static final String trains_path = "app/src/main/java/ticket/booking/localDB/trains.json";

    public TrainService () throws IOException {
        File trains = new File(trains_path);
        trainList = OBJECT_MAPPER.readValue(trains, new TypeReference<List<Train>>() {});
    }

    public List<Train> searchTrains(String sourceStation, String destinationStation){
        try {
            return trainList.stream()
                    .filter(t -> validTrain( t,sourceStation, destinationStation)).collect(Collectors.toList());
        }catch (Exception ex){
            System.out.println("Error searching trains: " + ex.getMessage());
            return null;
        }
    }

    public void addTrain(Train train){
        Optional<Train> existingTrain = trainList.stream()
                .filter(t -> t.getTrainId().equalsIgnoreCase(train.getTrainId()))
                .findFirst();

                if (existingTrain.isPresent()) {
                    updateTrain(train);
                }
                else{
                    trainList.add(train);
                    saveTrainToLocalFile();
                }
    }

    public void updateTrain(Train train){
        OptionalInt index = IntStream.range(0, trainList.size())
                .filter(i -> trainList.get(i).getTrainId().equalsIgnoreCase(train.getTrainId()))
                .findFirst();

                if (index.isPresent()) {
                    trainList.set(index.getAsInt(), train);
                    saveTrainToLocalFile();
                }else{
                    addTrain(train);
                }
    }

    public void saveTrainToLocalFile(){
        try {
            OBJECT_MAPPER.writeValue(new File(trains_path), trainList);
        }catch(IOException ex){
            System.out.println("Error saving train data: " + ex.getMessage());
        }
    }

    public boolean validTrain(Train train, String sourceStation, String destinationStation){
        List<String> stationOrder = train.getStations();

        int sourceIndex = stationOrder.indexOf(sourceStation.toLowerCase());
        int destIndex = stationOrder.indexOf(destinationStation.toLowerCase());

        return sourceIndex != -1 && destIndex != -1 && sourceIndex < destIndex;
    }

}
