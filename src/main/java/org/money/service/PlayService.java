package org.money.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.eclipse.microprofile.jwt.JsonWebToken;
import org.money.DTO.BetDTO;
import org.money.entity.Player;
import org.money.entity.PlayerGame;
import org.money.enums.BetOptions;
import org.money.enums.BetResult;
import org.money.repository.PlayerRepository;

import io.smallrye.config.SmallRyeConfig;

import java.time.Instant;
import java.util.Random;
import java.util.UUID;

@ApplicationScoped
public class PlayService {

    private final Random random;

    @Inject
    JsonWebToken jwt; // injected JWT of authenticated user

    @Inject
    PlayerRepository playerRepository; // for finding player by UPN/ID

    public PlayService() {
        this.random = new Random();
    }

    @Transactional
    public BetDTO play(BetOptions playerBet) {
        String userIdStr = jwt.getName();
        if (userIdStr == null) {
            throw new RuntimeException("Invalid JWT: userId not present");
        }
        UUID userId = UUID.fromString(userIdStr);

        Player player = playerRepository.findById(userId);
        if (player == null) {
            throw new RuntimeException("Player not found");
        }

        // System roll
        boolean systemRollBool = random.nextBoolean();
        BetOptions systemBet = systemRollBool ? BetOptions.BLACK : BetOptions.RED;

        BetResult result = (playerBet == systemBet) ? BetResult.WIN : BetResult.LOSE;

        PlayerGame game = new PlayerGame();
        //game.id = UUID.randomUUID(); // or rely on Panache @UuidGenerator
        game.createdAt = Instant.now();
        game.playerBet = playerBet;
        game.systemRoll = systemBet;
        game.betResult = result;
        game.user = player;

        game.persist();
        
        return new BetDTO(player.username, playerBet, systemBet, result);
    }
}
