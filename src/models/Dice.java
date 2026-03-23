package models;
import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    private int numberOfDice;

    public Dice(int numberOfDice) {
        this.numberOfDice = numberOfDice;
    }

    public int roll() {
        int totalSum = 0;
        for (int i = 0; i < numberOfDice; i++) {
            totalSum += ThreadLocalRandom.current().nextInt(1, 7);
        }
        return totalSum;
    }

    public int getMaxValue() {
        return numberOfDice * 6; 
    }
}