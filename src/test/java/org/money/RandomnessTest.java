package org.money;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;

import java.util.HashMap;
import java.util.Map;

//This test insures that our app is just - fair 50/50
@QuarkusTest
public class RandomnessTest {

    @Test
    public void testPlayDistribution() {
        // Login
        Map<String, String> loginPayload = new HashMap<>();
        loginPayload.put("username", "alice");
        loginPayload.put("password", "alice123");

        Response loginResponse = RestAssured
            .given()
            .contentType("application/json")
            .body(loginPayload)
            .post("/login");

        String token = loginResponse.jsonPath().getString("token");
        assert token != null;

        // Play 1000 times
        int winCount = 0;
        int loseCount = 0;

        for (int i = 0; i < 1000; i++) {
            Map<String, String> playPayload = new HashMap<>();
            playPayload.put("betOption", "RED"); // or choose randomly, but you can just test RED

            Response playResponse = RestAssured
                .given()
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .body(playPayload)
                .post("/play");

            String result = playResponse.jsonPath().getString("result"); // assume result is "RED" or "BLACK"

            if ("WIN".equals(result)) winCount++;
            else if ("LOSE".equals(result)) loseCount++;
        }

        System.out.println("RED: " + winCount + ", BLACK: " + loseCount);

        // Check distribution
        double winRatio = winCount / 1000.0;
        double loseRatio = loseCount / 1000.0;

        // Expect roughly 50/50, with 5% tolerance
        assertThat(winRatio, closeTo(0.5, 0.05));
        assertThat(loseRatio, closeTo(0.5, 0.05));
    }
}
