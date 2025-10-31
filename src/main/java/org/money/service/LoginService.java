package org.money.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.mindrot.jbcrypt.BCrypt;
import org.money.entity.Player;
import org.money.repository.PlayerRepository;
import org.money.resource.LoginResource.LoginRequest;
import org.money.resource.LoginResource.LoginResponse;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class LoginService {
    @Inject
    PlayerRepository playerRepository;

    public Response login(LoginRequest request) {
        List<Player> candidates = playerRepository.findAllByUsername(request.username);
        
        if (candidates.isEmpty()) {
            return Response.status(Response.Status.UNAUTHORIZED)
                           .entity("Invalid username or password")
                           .build();
        }

        Optional<Player> matchedPlayer = candidates.stream()
            .filter(p -> BCrypt.checkpw(request.password, p.hashPass))
            .findFirst();

        if (matchedPlayer.isEmpty()) {
            return Response.status(Response.Status.UNAUTHORIZED)
                           .entity("Invalid username or password")
                           .build();
        }

        Player player = matchedPlayer.get();


        String token = Jwt.claims()
                    .issuer("my-app")
                    .upn(player.userId.toString())
                    .claim("username", player.username)
                    .groups(Set.of("player"))
                    .sign();

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.uuid = player.userId;
        loginResponse.token = token;

        return Response.ok(loginResponse).build();
    }
}
