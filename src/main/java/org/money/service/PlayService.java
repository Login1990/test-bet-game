package org.money.service;

import java.util.Random;

import org.money.DTO.BetDTO;
import org.money.enums.BetOptions;
import org.money.enums.BetResult;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PlayService {

    private final Random random;

    public PlayService() {
        this.random = new Random();
    }

    public BetDTO play(String username, BetOptions playerBet){
        boolean systemRoll = random.nextBoolean();
        BetOptions systemBet;

        if (systemRoll) {
            systemBet = BetOptions.BLACK;
        } else {
            systemBet = BetOptions.RED;
        }

        BetDTO betDTO;

        if (playerBet == systemBet) {
            betDTO = new BetDTO(
                username,
                playerBet,
                systemBet,
                BetResult.WIN
            );
        } else {
            betDTO = new BetDTO(
                username,
                playerBet,
                systemBet,
                BetResult.LOSE
            );
        }

        return betDTO;
    }
}
