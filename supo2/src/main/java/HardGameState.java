package main.java;

public class HardGameState extends GameState {
    private int leftBound, rightBound;

    HardGameState (int maxGuesses, int maxNumber) {
        super(maxGuesses);
        leftBound = 1;
        rightBound = maxNumber;
    }

    @Override
    public GuessResult makeGuess(int guess) {
        if (!incrementGuess()) return GuessResult.GUESS_EXCEED;

        if (leftBound == rightBound && guess == leftBound) return GuessResult.CORRECT;
        if (getNumberOfGuesses() == maxGuesses) return GuessResult.GUESS_EXCEED;
        if (guess < leftBound) return GuessResult.GO_HIGHER;
        if (guess > rightBound) return GuessResult.GO_LOWER;

        int leftRange = guess-leftBound;
        int rightRange = rightBound-guess;

        if (leftRange > rightRange ||
            (leftRange == rightRange && Math.random() < 0.5)
        ) {
            rightBound = guess-1;
            return GuessResult.GO_LOWER;
        } else {
            leftBound = guess+1;
            return GuessResult.GO_HIGHER;
        }
    }
}
