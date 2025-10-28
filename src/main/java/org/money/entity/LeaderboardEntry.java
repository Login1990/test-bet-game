package org.money.entity;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;
import org.money.enums.BetOptions;
import org.money.enums.BetResult;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class LeaderboardEntry extends PanacheEntityBase {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    public UUID id;

    public Instant createdAt;

    public BetOptions playerBet;

    public BetOptions systemRoll;

    public BetResult betResult;

    @ManyToOne
    @JoinColumn(name="userId")
    public Player user;
}


