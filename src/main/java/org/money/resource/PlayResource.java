package org.money.resource;

import org.money.DTO.BetDTO;
import org.money.enums.BetOptions;
import org.money.service.PlayService;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/play")
public class PlayResource {

    @Inject
    PlayService playService;

    @GET
    public BetDTO play(){
        return playService.play("john", BetOptions.RED);
    }
}
