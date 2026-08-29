package com.tests;

import io.restassured.RestAssured;

import io.restassured.response.Response;

import org.junit.jupiter.api.BeforeAll;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class AccountsApiTest {

    private static String accessToken;

    @BeforeAll

    static void setup() {

        accessToken = AuthHelper.getAuth0Token();

        RestAssured.baseURI = ConfigLoader.get("API_BASE_URL");

    }

    @Test

    void shouldFetchSelfInformation() {

        Response response = given()

            .header("Authorization", "Bearer " + accessToken)

            .header("Accept", "application/vnd.api+json")

            .when()

            .get("/accounts/me/usergroups?page%5Bsize%5D=20")

            .then()

            .statusCode(200)

            .extract().response();

        String contentType = response.getHeader("content-type");

        String requestId = response.getHeader("x-amzn-requestid");

        if (requestId == null) requestId = response.getHeader("x-request-id");

        System.out.println("STATUS: " + response.statusCode());

        System.out.println("CONTENT-TYPE: " + contentType);

        System.out.println("REQUEST-ID: " + requestId);

        System.out.println("BODY: " + response.getBody().asString());

        var data = response.jsonPath().getList("data");

        assertNotNull(data);

        assertTrue(data.size() > 0);

        var first = response.jsonPath().getMap("data[0]");

        assertEquals("UserGroup", first.get("type"));

        assertNotNull(first.get("id"));

        getAttributesMap(first);

    }

    private void getAttributesMap(Map<Object, Object> first) {

        Object attributes = first.get("attributes");

        assertTrue(attributes instanceof Map);

        @SuppressWarnings("unchecked")

        Map<String, Object> attributesMap = (Map<String, Object>) attributes;

        assertNotNull(attributesMap.get("name"));

    }

}