package com.naveenkumar.api.tests.auth;

import com.naveenkumar.api.base.BaseApiTest;
import com.naveenkumar.api.client.AuthClient;
import com.naveenkumar.api.models.response.AuthResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.naveenkumar.api.config.ConfigManager;
import com.naveenkumar.api.models.request.AuthRequest;

public class AuthTests extends BaseApiTest
{
    @Test(description = "Verify authentication token is generated successfully")
    public void shouldGenerateAuthTokenSuccessfully() {

        AuthClient authClient = new AuthClient();

        AuthRequest authRequest = new AuthRequest(
                ConfigManager.getProperty("username"),
                ConfigManager.getProperty("password")
        );

        Response response = authClient.generateToken(authRequest);

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected HTTP status code should be 200."
        );

        AuthResponse authResponse = response.as(AuthResponse.class);

        Assert.assertNotNull(
                authResponse.getToken(),
                "Authentication token should not be null."
        );

        Assert.assertFalse(
                authResponse.getToken().isBlank(),
                "Authentication token should not be empty."
        );
    }
}