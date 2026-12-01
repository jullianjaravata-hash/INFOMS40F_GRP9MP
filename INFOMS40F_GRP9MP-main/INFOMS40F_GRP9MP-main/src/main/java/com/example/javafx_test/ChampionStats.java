package com.example.javafx_test;

public class ChampionStats {
    private final int code;
    private final int championCode;
    private final String championName;
    private final String patchNumber;
    private final String lane;
    private final int gamesPlayed;
    private final int wins;
    private final int bans;

    public ChampionStats(int code, int championCode, String championName, String patchNumber,
                         String lane, int gamesPlayed, int wins, int bans) {
        this.code = code;
        this.championCode = championCode;
        this.championName = championName;
        this.patchNumber = patchNumber;
        this.lane = lane;
        this.gamesPlayed = gamesPlayed;
        this.wins = wins;
        this.bans = bans;
    }

    public int getCode() {
        return code;
    }

    public int getChampionCode() {
        return championCode;
    }

    public String getChampionName() {
        return championName;
    }

    public String getPatchNumber() {
        return patchNumber;
    }

    public String getLane() {
        return lane;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getWins() {
        return wins;
    }

    public int getBans() {
        return bans;
    }

    public String getWinRate() {
        return gamesPlayed > 0 ? String.format("%.1f%%", 100.0 * wins / gamesPlayed) : "-";
    }
}
