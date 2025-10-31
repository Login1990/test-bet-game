package org.money.resource;

import org.money.DTO.BetDTO;
import org.money.DTO.BetRequestDTO;
import org.money.enums.BetOptions;
import org.money.service.PlayService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.SecurityContext;

@Path("/play")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PlayResource {

    @Inject
    PlayService playService;

    @POST
    @RolesAllowed("player")
    public BetDTO play(BetRequestDTO betRequest, @Context SecurityContext securityContext){
        return playService.play(betRequest.betOption);
    }
}
