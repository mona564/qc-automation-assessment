package com.assessment.api.services;

import com.assessment.api.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * Parent of all service objects. Builds the shared request specification
 * (base URI, content type, logging) once, so no service repeats it.
 */
public abstract class BaseService {

    private static final RequestSpecification BASE_SPEC = new RequestSpecBuilder()
            .setBaseUri(ConfigReader.getBaseUri())
            .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
            .build();

    static {
        // Print full request/response only when an assertion fails, keeping the console clean.
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    protected RequestSpecification request() {
        return RestAssured.given().spec(BASE_SPEC);
    }
}
