package utility;

import java.util.Date;
import java.util.Random;

public class RandomUtility {

    private static final Random random = new Random();

    public static int generateRandomNumber(int from, int to) {
        return random.nextInt(from, to);
    }

    public static String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder builder = new StringBuilder(length);

        for(int i=0; i<length; i++) {
            int index = random.nextInt(0, characters.length()-1);
            builder.append(characters.charAt(index));
        }

        return builder.toString();
    }

    public static String generateRandomParkingZoneName() {
        return "Parking_Zone_" + (new Date()).getTime();
    }

    public static String generateRandomVehicleBrandName() {
        return "Vehicle_Brand_" + (new Date()).getTime();
    }

    public static String generateRandomVehicleModelName() {
        return "Vehicle_Model_" + (new Date()).getTime();
    }
}