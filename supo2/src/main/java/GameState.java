package main.java;

public abstract class GameState {
    private int numberOfGuesses;
    public final int maxGuesses;

    public static enum GuessResult {
        GO_HIGHER,
        GO_LOWER,
        CORRECT,
        GUESS_EXCEED
    }

    GameState (int maxGuesses) {
        this.numberOfGuesses = 0;
        this.maxGuesses = maxGuesses;
    }

    public int getNumberOfGuesses() {
        return numberOfGuesses;
    }

    public boolean incrementGuess() {
        numberOfGuesses++;
        return numberOfGuesses <= maxGuesses;
    }

    abstract public GuessResult makeGuess(int guess);
}