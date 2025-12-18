package com.snakeandladders;

import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class SnakeAndLadders {

    static HashMap<Integer, Integer> snakes = new HashMap<>();
    static HashMap<Integer, Integer> ladders = new HashMap<>();

    public static void main(String[] args) {

        // Define snakes
        snakes.put(99, 54);
        snakes.put(70, 55);
        snakes.put(52, 42);
        snakes.put(25, 2);
        snakes.put(95, 72);

        // Define ladders
        ladders.put(6, 25);
        ladders.put(11, 40);
        ladders.put(60, 85);
        ladders.put(46, 90);
        ladders.put(17, 69);

        int player1 = 0;
        int player2 = 0;

        Random dice = new Random();
        Scanner sc = new Scanner(System.in);

        while (true) {

            // Player 1 turn
            System.out.println("Player 1 turn. Press Enter to roll dice...");
            sc.nextLine();
            int roll = dice.nextInt(6) + 1;
            player1 += roll;
            System.out.println("Player 1 rolled: " + roll);

            player1 = checkSnakeOrLadder(player1);
            System.out.println("Player 1 position: " + player1);

            if (player1 >= 100) {
                System.out.println("🎉 Player 1 wins!");
                break;
            }

            // Player 2 turn
            System.out.println("\nPlayer 2 turn. Press Enter to roll dice...");
            sc.nextLine();
            roll = dice.nextInt(6) + 1;
            player2 += roll;
            System.out.println("Player 2 rolled: " + roll);

            player2 = checkSnakeOrLadder(player2);
            System.out.println("Player 2 position: " + player2);

            if (player2 >= 100) {
                System.out.println("🎉 Player 2 wins!");
                break;
            }

            System.out.println("----------------------------------");
        }

        sc.close();
    }

    static int checkSnakeOrLadder(int position) {
        if (snakes.containsKey(position)) {
            System.out.println("🐍 Snake bite! Go down to " + snakes.get(position));
            return snakes.get(position);
        }
        if (ladders.containsKey(position)) {
            System.out.println("🪜 Ladder! Climb up to " + ladders.get(position));
            return ladders.get(position);
        }
        return position;
    }
}

