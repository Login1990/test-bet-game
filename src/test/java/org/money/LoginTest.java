package org.money;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.notNullValue;

@QuarkusTest
public class LoginTest {

    private static class Credential {
        String username;
        String password;
        boolean shouldSucceed;

        Credential(String username, String password, boolean shouldSucceed) {
            this.username = username;
            this.password = password;
            this.shouldSucceed = shouldSucceed;
        }
    }

    @Test
    public void testMultipleLogins() {
        List<Credential> credentials = new ArrayList<>();

        // Correct credential - manually added
        credentials.add(new Credential("alice", "alice123", true));

        // Add 9 random invalid credentials
        for (int i = 0; i < 9; i++) {
            credentials.add(new Credential(
                    "user_" + UUID.randomUUID(),
                    "pass_" + UUID.randomUUID(),
                    false
            ));
        }

        // Test each credential
        for (Credential c : credentials) {
            Response response = RestAssured
                    .given()
                    .contentType("application/json")
                    .body("{\"username\":\"" + c.username + "\", \"password\":\"" + c.password + "\"}")
                    .post("/login");

            if (c.shouldSucceed) {
                // Expect success
                response.then().statusCode(200);
                String token = response.jsonPath().getString("token");
                assertThat(token, notNullValue());
            } else {
                // Expect 401 Unauthorized
                response.then().statusCode(401);
            }
        }
    }
}
