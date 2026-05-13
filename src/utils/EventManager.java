package utils;

import java.util.Random;

public class EventManager {
    private static Random rand = new Random();


    public static int throwDice() {
        return rand.nextInt(4) + 1;
    }


    public static int limit(int value) {
        if (value > 100) return 100;
        if (value < 0) return 0;
        return value;
    }
}