package battleship;

import java.util.Random;

public class RandomGenerator {
    private static final Random rand = new Random();

    public static int nextInt(int bound) {
        return rand.nextInt(bound);
    }

    public static boolean nextBoolean() {
        return rand.nextBoolean();
    }
}