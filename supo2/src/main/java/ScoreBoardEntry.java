package main.java;

public record ScoreBoardEntry (String playerName, int guessesUsed) {
    public boolean isBetterThan(ScoreBoardEntry other) {
        if (guessesUsed == -1) return false;
        if (guessesUsed != -1 && other.guessesUsed == -1) return true;
        return guessesUsed < other.guessesUsed;
    }
}
