import models.Player;
import services.Game;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the board dimension (n for n x n board): ");
        int n = scanner.nextInt();

        System.out.print("Enter number of dice: ");
        int numberOfDice = scanner.nextInt();

        Player p1 = new Player("Alice");
        Player p2 = new Player("Bob");
        Player p3 = new Player("Charlie");

        Game game = new Game(n, numberOfDice, Arrays.asList(p1, p2, p3));
        game.play();
        
    }
}