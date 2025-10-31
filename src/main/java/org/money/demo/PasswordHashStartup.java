package org.money.demo;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import org.mindrot.jbcrypt.BCrypt;
import org.money.entity.Player;
import org.money.repository.PlayerRepository;

import java.util.List;

@ApplicationScoped
public class PasswordHashStartup {

    @Inject
    PlayerRepository playerRepo;

    @Transactional
    void onStart(@Observes StartupEvent ev) {
        List<Player> plain = playerRepo.list("hashPass not like '$2%'");
        
        for (Player p : plain) {
            p.hashPass = BCrypt.hashpw(p.hashPass, BCrypt.gensalt());
            p.persist();
        }
    }
}
