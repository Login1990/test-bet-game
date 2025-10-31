package org.money.resource;

import java.util.List;

import org.money.DTO.LeaderboardEntryDTO;
import org.money.service.LeaderboardService;
import org.money.enums.Timeframe;

import jakarta.inject.Inject;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/leaderboard")
@Produces(MediaType.APPLICATION_JSON)
public class LeaderboardResource {
    @Inject
    LeaderboardService leaderboardService;

    @GET
    public List<LeaderboardEntryDTO> getLeaderboard(
        @QueryParam("timeframe") @DefaultValue("ALL_TIME") Timeframe timeframe, 
        @QueryParam("limit") @DefaultValue("10")int limit
        ) {
        return leaderboardService.getLeaderboard(timeframe, limit);
    }
}
