package org.money.entity;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="app_player")
public class Player extends PanacheEntityBase{
    @Id
    @UuidGenerator(style = UuidGenerator.Style.RANDOM)
    public UUID userId;
    
    public String username;
    
    public String hashPass;
}
