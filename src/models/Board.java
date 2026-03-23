package models;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class Board {
    private int size;
    private int target;
    private Map<Integer, Jump> jumps;

    public Board(int n) {
        this.size = n;
        this.target = n * n;
        this.jumps = new HashMap<>();
        generateSnakesAndLadders(n);
    }

    public int getTarget() { return target; }

    public int getNewPosition(int position) {
        if (jumps.containsKey(position)) {
            Jump jump = jumps.get(position);
            String type = (jump.getStart() > jump.getEnd()) ? "SNAKE" : "LADDER";
            System.out.println("   --> Hit a " + type + "! Moving from " + jump.getStart() + " to " + jump.getEnd());
            return jump.getEnd();
        }
        return position;
    }

    private void generateSnakesAndLadders(int count) {
        int laddersAdded = 0;
        int snakesAdded = 0;

        while (laddersAdded < count) {
            int start = ThreadLocalRandom.current().nextInt(2, target - 1);
            int end = ThreadLocalRandom.current().nextInt(start + 1, target);
            if (!jumps.containsKey(start)) {
                jumps.put(start, new Jump(start, end));
                laddersAdded++;
            }
        }

        while (snakesAdded < count) {
            int head = ThreadLocalRandom.current().nextInt(2, target);
            int tail = ThreadLocalRandom.current().nextInt(1, head);
            if (!jumps.containsKey(head)) {
                jumps.put(head, new Jump(head, tail));
                snakesAdded++;
            }
        }
    }
}