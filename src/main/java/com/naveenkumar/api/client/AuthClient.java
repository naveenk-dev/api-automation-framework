package com.naveenkumar.api.client;

import com.naveenkumar.api.endpoints.Endpoints;
import com.naveenkumar.api.models.request.AuthRequest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthClient {

    public Response generateToken(AuthRequest authRequest) {

        return given()
                .contentType("application/json")
                .body(authRequest)
                .when()
                .post(RestAssured.baseURI + Endpoints.AUTH);
    }
}