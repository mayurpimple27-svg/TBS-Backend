package ticket.booking.services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import ticket.booking.utils.userServiceUtil;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class UserBookingService {

    private User user;
    
    private  List<User> userList;

    private ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private static final String users_path = "app/src/main/java/ticket/booking/localDB/users.json";

    public UserBookingService (User user1) throws IOException {
        this.user = user1;
        loadUsers();
    }

    public UserBookingService()throws IOException {
        loadUsers();
    }

    public List<User> loadUsers() throws IOException {
        System.out.println(new File(users_path).getAbsolutePath());
        System.out.println(new File(users_path).exists());
        File users = new File(users_path);

        System.out.println("File exists: " + users.exists());
        System.out.println("Absolute path: " + users.getAbsolutePath());

        return userList = OBJECT_MAPPER.readValue(users, new TypeReference<List<User>>() {});
    }

    public boolean loginUser(){
        Optional<User> foundUser = userList.stream()
                .filter(u -> u.getName().equals(user.getName()))
                .filter(u -> userServiceUtil.checkPassword(user.getPassword(), u.getHashedPassword()))
                .findFirst();
        return foundUser.isPresent();
    }

    public boolean signUp(User user1){
        try {
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }catch (IOException e) {
            return Boolean.FALSE;
        }
    }

    private void saveUserListToFile() throws IOException {
        File users = new File(users_path);
        OBJECT_MAPPER.writeValue(users, userList);
    }

    public void fetchBooking(){
        Optional<User> foundUser = userList.stream()
                .filter(u -> u.getName().equals(user.getName()) && userServiceUtil.checkPassword(user.getPassword(), u.getHashedPassword()))
                .findFirst();
        if (foundUser.isPresent()){
            foundUser.get().printTickets();
        }
    }

    public boolean cancelBooking(){
        try (Scanner s = new Scanner(System.in)) {
            System.out.println("Enter the ticket id to cancel: ");
            String ticketId = s.next();

            if (ticketId == null || ticketId.isEmpty()){
                System.out.println("Ticket Id can't be empty or null");
                return Boolean.FALSE;
            }

            boolean removed = user.getTicketsBooked().removeIf(ticket -> ticket.getTicketId().equals(ticketId));

            if (removed) {
                try {
                    saveUserListToFile();
                    System.out.println("Ticket cancelled successfully");
                    return Boolean.TRUE;
                } catch (IOException e) {
                    System.out.println("Error saving user data: " + e.getMessage());
                    return Boolean.FALSE;
                }
            } else {
                System.out.println("Ticket not found with the given ID");
                return Boolean.FALSE;
            }
        }
    }

    public List<Train> getTrain(String sourceStation, String destinationStation){
        try{
            TrainService trainService = new TrainService();
            return trainService.searchTrains(sourceStation, destinationStation);

        }catch(IOException ex){
            System.out.println("Error fetching train data: " + ex.getMessage());
            return null;
        }
    }

    public List<List<Integer>> fetchSeats(Train train){
        return train.getTrainSeats();
    }

     public Boolean bookTrainSeat(Train train, int row, int seat) {
        try{
            TrainService trainService = new TrainService();
            List<List<Integer>> seats = train.getTrainSeats();
            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {
                if (seats.get(row).get(seat) == 0) {
                    seats.get(row).set(seat, 1);
                    train.setTrainSeats(seats);
                    trainService.addTrain(train);
                    return true; // Booking successful
                } else {
                    return false; // Seat is already booked
                }
            } else {
                return false; // Invalid row or seat index
            }
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }
}
