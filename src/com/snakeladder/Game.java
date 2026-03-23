package com.snakeladder;

import java.util.*;

/**
 * Main Game engine.
 */
public class Game {
    private Board board;
    private Queue<Player> players;
    private Dice dice;
    private List<Player> winners;

    public Game(int n, List<String> playerNames, String difficulty) {
        this.board = new Board(n, difficulty);
        this.dice = new Dice();
        this.winners = new ArrayList<>();
        this.players = new LinkedList<>();
        for (String name : playerNames) {
            this.players.add(new Player(name));
        }
    }

    public void play() {
        System.out.println("--- Game Started ---");

        while (players.size() > 1) {
            // Keep playing until all but one reach the end.

            Player currentPlayer = players.poll();
            System.out.println(
                    "\n" + currentPlayer.getName() + "'s turn. Current position: " + currentPlayer.getPosition());

            int roll = dice.roll();
            System.out.println(currentPlayer.getName() + " rolled a " + roll);

            int newPos = currentPlayer.getPosition() + roll;

            if (newPos > board.getTotalCells()) {
                System.out.println(currentPlayer.getName() + " needs exactly "
                        + (board.getTotalCells() - currentPlayer.getPosition()) + " to win. Move skipped.");
                players.add(currentPlayer);
            } else if (newPos == board.getTotalCells()) {
                currentPlayer.setPosition(newPos);
                System.out.println(currentPlayer.getName() + " reached the end! WINNER!");
                winners.add(currentPlayer);
                // Player does not go back into the queue
            } else {
                int finalPos = board.getNewPosition(newPos);
                currentPlayer.setPosition(finalPos);
                System.out.println(currentPlayer.getName() + " moved to " + finalPos);
                players.add(currentPlayer);
            }

            // Check if we should stop
            // If only 1 player left and winners exist, stop.
            if (players.size() <= 1 && !winners.isEmpty()) {
                break;
            }
        }

        System.out.println("\n--- Game Over ---");
        System.out.println("Leaderboard:");
        for (int i = 0; i < winners.size(); i++) {
            System.out.println((i + 1) + ". " + winners.get(i).getName());
        }
        if (!players.isEmpty()) {
            System.out.println("Players still on board: " + players.peek().getName());
        }
    }
}
