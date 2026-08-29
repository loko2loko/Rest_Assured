package com.tests;

import io.restassured.RestAssured;

import io.restassured.response.Response;

import java.util.HashMap;

import java.util.Map;

public class AuthHelper {

    public static String getAuth0Token() {

        String tokenUrl     = ConfigLoader.get("AUTH0_TOKEN_URL");

        String clientId     = ConfigLoader.get("AUTH0_CLIENT_ID");

        String clientSecret = ConfigLoader.get("AUTH0_CLIENT_SECRET");

        String audience     = ConfigLoader.get("AUTH0_AUDIENCE");

        Map<String, String> body = new HashMap<>();

        body.put("client_id",     clientId);

        body.put("client_secret", clientSecret);

        body.put("audience",      audience);

        body.put("grant_type",    "client_credentials");

        Response response = RestAssured

                .given()

                .contentType("application/json")

                .accept("application/json")

                .body(body)

                .post(tokenUrl)

                .then()

                .statusCode(200)

                .extract().response();

        String accessToken = response.jsonPath().getString("access_token");

        System.out.println("Auth0 token (masked): "

                + accessToken.substring(0, 12) + "..."

                + accessToken.substring(accessToken.length() - 8));

        return accessToken;

    }

}