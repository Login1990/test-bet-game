package org.money.resource;

import java.util.ArrayList;
import java.util.List;

import org.money.entity.LeaderboardEntry;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/leaderboard")
@Produces(MediaType.APPLICATION_JSON)
public class LeaderboardResource {
    @GET
    public List<LeaderboardEntry> getLeaderboard(@QueryParam("timeframe") String timeframe, @QueryParam("limit") int limit) {
        if (limit <= 0) {
            limit = 10;
        }
        //stub
        return new ArrayList<LeaderboardEntry>();
    }
}
