package org.money.resource;


import java.util.UUID;

import org.money.entity.Player;
import org.money.service.LoginService;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/login")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LoginResource {

    public static class LoginRequest {
        public String username;
        public String password;
    }

    public static class LoginResponse {
        public String token;
        public UUID uuid;
    }

    @Inject
    LoginService loginService;

    @POST
    public Response login(LoginRequest loginRequest) {
       return loginService.login(loginRequest);
    }
}
