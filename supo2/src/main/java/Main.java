package main.java;

import java.util.Scanner;

public class Main {
    static final int MAX_GUESSSES = 10;
    static final int MAX_NUMBER = 100;
    static Scanner consoleScanner = new Scanner(System.in);

    private static String getName() {
        System.out.println("Enter your name:");
        return consoleScanner.nextLine();
    }

    private static GameState getMode() {
        while (true) {
            System.out.println("Do you want to play Hard Mode? (Y/N):");
            String userInput = consoleScanner.nextLine();
            if (userInput.equals("Y")) return new HardGameState(MAX_GUESSSES, MAX_NUMBER);
            if (userInput.equals("N")) return new EasyGameState(MAX_GUESSSES, (int)(1 + MAX_NUMBER*Math.random()));
            System.out.println("Invalid Input"); 
        }
    }

    private static int getGuess() {
        while (true) {
            System.out.println("Make a guess (1 to " + MAX_NUMBER + ")");

            try {
                String userInput = consoleScanner.nextLine();
                int guess = Integer.parseInt(userInput);
                if (1 <= guess && guess <= MAX_NUMBER) return guess;
            } catch (Exception e) { }

            System.out.println("Invalid Input");
        }
    }

    private static void gameLoop(GameState gameState, ScoreBoard scoreBoard, String playerName) {
        System.out.println("You may make at most " + MAX_GUESSSES + " guesses.");
        while (true) {
            int guess = getGuess();
            GameState.GuessResult guessResult = gameState.makeGuess(guess);
            if (guessResult == GameState.GuessResult.CORRECT) {
                System.out.println("correct");
                scoreBoard.addRecord(playerName, gameState.getNumberOfGuesses());
                break;
            } else if (guessResult == GameState.GuessResult.GUESS_EXCEED) {
                System.out.println("Game Over");
                scoreBoard.addRecord(playerName, -1);
                break;
            }
            else if (guessResult == GameState.GuessResult.GO_HIGHER) System.out.println("go higher");
            else if (guessResult == GameState.GuessResult.GO_LOWER) System.out.println("go lower");
        }
    }

    public static void main(String[] args) {
        String playerName = getName();
        ScoreBoard scoreBoard = new ScoreBoard();
        while (true) {
            GameState gameState = getMode();
            gameLoop(gameState, scoreBoard, playerName);
            System.out.println("Starting new game");
            System.out.println("---------");
        }
    }
}
