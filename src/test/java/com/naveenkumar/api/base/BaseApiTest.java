package com.naveenkumar.api.base;
import com.naveenkumar.api.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeSuite;

public class BaseApiTest
{
    protected static RequestSpecification requestSpecification;

    @BeforeSuite
    public void setup() {

        RestAssured.baseURI =
                ConfigManager.getProperty("base.url");

        requestSpecification =
                new RequestSpecBuilder()
                        .setBaseUri(RestAssured.baseURI)
                        .setContentType(ContentType.JSON)
                        .setAccept(ContentType.JSON)
                        .build();
    }
}
