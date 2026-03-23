package com.snakeladder;

import java.util.*;

/**
 * Represents the game board with snakes and ladders.
 */
public class Board {
    private int totalCells;
    private Map<Integer, Integer> jumps; // head/start -> tail/end mapping

    public Board(int n, String difficulty) {
        this.totalCells = n * n;
        this.jumps = new HashMap<>();
        initializeBoard(n, difficulty);
    }

    private void initializeBoard(int n, String difficulty) {
        Random random = new Random();
        Set<Integer> occupied = new HashSet<>();

        // We need n snakes and n ladders.
        // Rule: A cell can be part of at most one snake or ladder (as start or end)
        // to simplify cycle detection and keep it student-friendly.

        // Place Ladders first
        int laddersPlaced = 0;
        while (laddersPlaced < n) {
            int start = random.nextInt(totalCells - 1) + 1; // 1 to n^2 - 1
            int end = random.nextInt(totalCells - 1) + 1;

            if (start < end && !occupied.contains(start) && !occupied.contains(end)) {
                jumps.put(start, end);
                occupied.add(start);
                occupied.add(end);
                laddersPlaced++;
            }
        }

        // Place Snakes
        int snakesPlaced = 0;
        while (snakesPlaced < n) {
            int head = random.nextInt(totalCells - 1) + 2; // 2 to n^2
            int tail = random.nextInt(totalCells - 1) + 1;

            // In Hard mode, make snakes more likely to be near the end
            if (difficulty.equalsIgnoreCase("hard") && head < (totalCells * 0.7)) {
                if (random.nextDouble() < 0.5)
                    continue; // Skip 50% of low heads in hard mode
            }

            if (head > tail && !occupied.contains(head) && !occupied.contains(tail)) {
                jumps.put(head, tail);
                occupied.add(head);
                occupied.add(tail);
                snakesPlaced++;
            }
        }
    }

    public int getNewPosition(int pos) {
        if (jumps.containsKey(pos)) {
            int next = jumps.get(pos);
            if (next < pos) {
                System.out.println("Oops! Bitten by a snake at " + pos + ". Going down to " + next);
            } else {
                System.out.println("Yay! Climbed a ladder at " + pos + ". Going up to " + next);
            }
            return next;
        }
        return pos;
    }

    public int getTotalCells() {
        return totalCells;
    }
}
