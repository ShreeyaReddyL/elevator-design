package services;

import models.Board;
import models.Dice;
import models.Player;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Game {
    private Board board;
    private Dice dice;
    private Queue<Player> players;

    public Game(int n, int numberOfDice, List<Player> playerList) {
        this.board = new Board(n);
        this.dice = new Dice(numberOfDice);
        this.players = new LinkedList<>(playerList);
    }

    public void play() {
        System.out.println("=== Game Started ===");
        System.out.println("Board Size: " + board.getTarget() + " cells");

        while (players.size() > 1) {
            Player currentPlayer = players.poll();
            takeTurn(currentPlayer);

            if (currentPlayer.getPosition() == board.getTarget()) {
                System.out.println("*** " + currentPlayer.getName() + " HAS WON THE GAME! ***");
            } else {
                players.add(currentPlayer); 
            }
        }
        System.out.println("=== Game Over ===");
    }

    private void takeTurn(Player player) {
        int consecutiveMaxRolls = 0;
        int maxDiceValue = dice.getMaxValue();
        boolean extraTurn = true;

        while (extraTurn) {
            int rollValue = dice.roll();
            System.out.println(player.getName() + " rolled a " + rollValue);

            if (rollValue == maxDiceValue) {
                consecutiveMaxRolls++;
                if (consecutiveMaxRolls == 3) {
                    System.out.println(player.getName() + " rolled three consecutive max values! Turn cancelled.");
                    return; 
                }
                System.out.println(player.getName() + " gets an extra turn!");
            } else {
                extraTurn = false; 
            }

            int currentPosition = player.getPosition();
            int nextPosition = currentPosition + rollValue;

            if (nextPosition > board.getTarget()) {
                System.out.println("   --> Invalid move. Needs exactly " + (board.getTarget() - currentPosition) + " to win.");
            } else {
                nextPosition = board.getNewPosition(nextPosition);
                player.setPosition(nextPosition);
                System.out.println("   --> " + player.getName() + " moved to position " + player.getPosition());
            }

            if (player.getPosition() == board.getTarget()) {
                return; 
            }
        }
    }
}