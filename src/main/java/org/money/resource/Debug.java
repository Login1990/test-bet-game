package org.money.resource;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/debug")
public class Debug {
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response debug(String rawJson) {
        System.out.println("RAW JSON: " + rawJson);
        return Response.ok(rawJson).build();
    }
}
