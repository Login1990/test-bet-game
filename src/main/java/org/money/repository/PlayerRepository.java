package org.money.repository;

import java.util.List;
import java.util.UUID;

import org.money.entity.Player;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PlayerRepository implements PanacheRepositoryBase<Player, UUID> {

    public Player findByUsername(String username) {
        return find("username", username).firstResult();
    }

    public List<Player> findAllByUsername(String username) {
        return list("username", username);
    }
}