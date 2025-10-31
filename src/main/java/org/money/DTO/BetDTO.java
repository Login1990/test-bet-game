package org.money.DTO;

import org.money.enums.BetOptions;
import org.money.enums.BetResult;

public class BetDTO {
    public String username;
    public BetOptions playerBet;
    public BetOptions systemRoll;
    public BetResult result;

    public BetDTO(String username, BetOptions playerBet, BetOptions systemRoll, BetResult result) {
        this.username = username;
        this.playerBet = playerBet;
        this.systemRoll = systemRoll;
        this.result = result;
    }
}
