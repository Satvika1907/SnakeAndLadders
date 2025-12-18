package com.snakeandladders;

import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class SnakeLadderBoard {

    static HashMap<Integer, Integer> snakes = new HashMap<>();
    static HashMap<Integer, Integer> ladders = new HashMap<>();

    public static void main(String[] args) {

        // Snakes
        snakes.put(99, 54);
        snakes.put(70, 55);
        snakes.put(52, 42);
        snakes.put(25, 2);
        snakes.put(95, 72);

        // Ladders
        ladders.put(6, 25);
        ladders.put(11, 40);
        ladders.put(60, 85);
        ladders.put(46, 90);
        ladders.put(17, 69);

        int p1 = 1, p2 = 1;

        Random dice = new Random();
        Scanner sc = new Scanner(System.in);

        while (true) {

            // Player 1
            System.out.println("\nPlayer 1 turn (Press Enter)");
            sc.nextLine();
            int roll = dice.nextInt(6) + 1;
            System.out.println("Dice: " + roll);
            p1 = movePlayer(p1, roll);
            printBoard(p1, p2);

            if (p1 == 100) {
                System.out.println("🎉 Player 1 Wins!");
                break;
            }

            // Player 2
            System.out.println("\nPlayer 2 turn (Press Enter)");
            sc.nextLine();
            roll = dice.nextInt(6) + 1;
            System.out.println("Dice: " + roll);
            p2 = movePlayer(p2, roll);
            printBoard(p1, p2);

            if (p2 == 100) {
                System.out.println("🎉 Player 2 Wins!");
                break;
            }
        }

        sc.close();
    }

    static int movePlayer(int pos, int roll) {
        if (pos + roll <= 100) {
            pos += roll;
        }

        if (snakes.containsKey(pos)) {
            System.out.println("🐍 Snake! Down to " + snakes.get(pos));
            pos = snakes.get(pos);
        } else if (ladders.containsKey(pos)) {
            System.out.println("🪜 Ladder! Up to " + ladders.get(pos));
            pos = ladders.get(pos);
        }
        return pos;
    }

    static void printBoard(int p1, int p2) {
        System.out.println("\n===== BOARD =====");
        for (int i = 100; i >= 1; i--) {

            if (i == p1 && i == p2)
                System.out.printf("[B ] ");
            else if (i == p1)
                System.out.printf("[P1] ");
            else if (i == p2)
                System.out.printf("[P2] ");
            else
                System.out.printf("[%2d] ", i);

            if ((i - 1) % 10 == 0)
                System.out.println();
        }
        System.out.println("=================\n");
    }
}

