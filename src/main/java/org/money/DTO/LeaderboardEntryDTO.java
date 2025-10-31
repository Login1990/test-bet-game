package org.money.DTO;

public class LeaderboardEntryDTO {
    public String login;
    public long totalWins;

    public LeaderboardEntryDTO(String login, long totalWins) {
        this.login = login;
        this.totalWins = totalWins;
    }
}