package com.game.snakeandladder;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the size of the board (n for nxn):");
        int n = scanner.nextInt();
        
        System.out.println("Enter the number of players (x):");
        int playersCount = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        System.out.println("Enter the difficulty level (easy/hard):");
        String difficulty = scanner.nextLine().trim();

        System.out.println("Starting Snake and Ladder Game...");
        Game game = GameFactory.createGame(n, playersCount, difficulty);
        game.startGame();
        
        scanner.close();
    }
}
