package factory;

import builder.ApiRequestSpecBuilder;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import requestConfig.*;
import config.ConfigManager;

import java.util.Map;

public final class RequestSpecificationFactory {

    private RequestSpecificationFactory() {
    }

    public static RequestSpecification defaultSpec() {

        ConfigManager config = ConfigManager.getInstance();
        return new ApiRequestSpecBuilder()
                .add(new BaseUriConfig(config.getProperty("base.uri")))
                .add(new ContentTypeConfig(ContentType.JSON))
                .add(new HeaderConfig(Map.of("Accept-Language","en-US","User-Agent","RestAssured Framework")))
                .add(new LoggingConfig())
                .build();
    }


   public static RequestSpecification paypalOAuthSpec() {

        ConfigManager config = ConfigManager.getInstance();

        return new ApiRequestSpecBuilder()
                .add(new BaseUriConfig(config.getProperty("paypal.base.uri")))
                .add(new ContentTypeConfig(ContentType.URLENC))
                .add(new BasicAuthConfig(config.getProperty("paypal.client.id"),config.getProperty("paypal.client.secret")))
//                .add(new LoggingConfig())
                .build();
   }


}