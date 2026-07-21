package factory;

import builder.ApiRequestSpecBuilder;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import manager.SessionManager;
import requestConfig.*;
import config.ConfigManager;

import java.util.Map;

public final class RequestSpecificationFactory {

    private RequestSpecificationFactory() {
    }


   public static RequestSpecification paypalOAuthSpec() {

        ConfigManager config = ConfigManager.getInstance();

        return ApiRequestSpecBuilder.spec()
                .add(new BaseUriConfig(config.getProperty("paypal.base.uri")))
                .add(new ContentTypeConfig(ContentType.URLENC))
                .add(new BasicAuthConfig(config.getProperty("paypal.client.id"),config.getProperty("paypal.client.secret")))
//                .add(new LoggingConfig())
                .build();
   }

   public static RequestSpecification userInfoSpec() {

        ConfigManager config = ConfigManager.getInstance();

        return ApiRequestSpecBuilder.spec()
                .add(new BaseUriConfig(config.getProperty("paypal.base.uri")))
                .add(new BearerAuthConfig(SessionManager.getAccessToken()))
                .add(new QueryParamConfig(Map.of("schema","paypalv1.1")))
                .add(new LoggingConfig())
                .build();
   }


}