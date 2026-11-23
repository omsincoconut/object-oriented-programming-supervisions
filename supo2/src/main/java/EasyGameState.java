package main.java;

public class EasyGameState extends GameState {
    private int targetNumber;

    EasyGameState (int maxGuesses, int targetNumber) {
        super(maxGuesses);
        this.targetNumber = targetNumber;
    }

    @Override
    public GuessResult makeGuess(int guess) {
        if (!incrementGuess()) return GuessResult.GUESS_EXCEED;

        if (guess == targetNumber) return GuessResult.CORRECT;
        if (getNumberOfGuesses() == maxGuesses) return GuessResult.GUESS_EXCEED;
        if (guess < targetNumber) return GuessResult.GO_HIGHER;
        return GuessResult.GO_LOWER;
    }
}
