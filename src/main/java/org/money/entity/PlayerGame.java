package org.money.entity;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;
import org.money.enums.BetOptions;
import org.money.enums.BetResult;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="app_match_history")
public class PlayerGame extends PanacheEntityBase {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    public UUID id;

    public Instant createdAt;

    @Enumerated(EnumType.STRING)
    public BetOptions playerBet;

    @Enumerated(EnumType.STRING)
    public BetOptions systemRoll;
    
    @Enumerated(EnumType.STRING)
    public BetResult betResult;

    @ManyToOne
    @JoinColumn(name="userId")
    public Player user;
}


