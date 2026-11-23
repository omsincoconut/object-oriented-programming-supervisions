package main.java;

import java.util.ArrayList;

public class ScoreBoard {
    private ArrayList<ScoreBoardEntry> entries;

    public ScoreBoard () {
        entries = new ArrayList<ScoreBoardEntry>();
    }

    public void addRecord(ScoreBoardEntry entry) {
        entries.add(entry);
    }

    public void addRecord(String playerName, int numberOfGuesses) {
        addRecord(new ScoreBoardEntry(playerName, numberOfGuesses));
    }

    public ScoreBoardEntry getBestRecord() {
        ScoreBoardEntry bestRecord = new ScoreBoardEntry("None", -1);
        for (int i = 0; i < entries.size(); i++) {
            ScoreBoardEntry curRecord = entries.get(i);
            if (curRecord.isBetterThan(bestRecord)) bestRecord = curRecord;
        }

        return bestRecord;
    }
}
