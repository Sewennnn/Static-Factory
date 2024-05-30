package game.utilities;

import java.util.Random;

/**
 * Utility class is a class which generates a random integer based on the range given
 * @author Choong Yu Xin
 * @version 1.0.0
 */

public class Utility {
    /**
     * Returns a random integer in the given range
     * @param lower The lower bound of the range(inclusive)
     * @param upper The upper bound of the range(exclusive)
     * @return A random integer in the given range as an int
     */
    public static int generateRandomInt(int lower, int upper) {

        Random random = new Random();
        return random.nextInt(upper - lower + 1) + lower;
    }
}