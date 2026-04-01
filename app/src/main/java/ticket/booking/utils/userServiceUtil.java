package ticket.booking.utils;

import org.mindrot.jbcrypt.BCrypt;

import com.fasterxml.jackson.databind.ObjectMapper;


public class userServiceUtil {

    ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public static String hashPassword(String plainPassword){
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }

    public static Boolean checkPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }

        public static void getTrain(String sourceStation, String destinationStation){
            System.out.println("Fetching trains from " + sourceStation + " to " + destinationStation);
            // Simulate fetching train data (you can replace this with actual logic)
            
        }
}
