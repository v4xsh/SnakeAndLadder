package com.snakeladder;

import java.util.*;

/**
 * Entry point for the Snake and Ladder game.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Welcome to Snake and Ladder ===");
        
        System.out.print("Enter board size (n for n x n board): ");
        int n = scanner.nextInt();
        
        System.out.print("Enter number of players: ");
        int numPlayers = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        List<String> playerNames = new ArrayList<>();
        for (int i = 1; i <= numPlayers; i++) {
            System.out.print("Enter name for player " + i + ": ");
            playerNames.add(scanner.nextLine());
        }
        
        System.out.print("Enter difficulty level (easy/hard): ");
        String difficulty = scanner.nextLine();
        
        Game game = new Game(n, playerNames, difficulty);
        game.play();
        
        scanner.close();
    }
}
