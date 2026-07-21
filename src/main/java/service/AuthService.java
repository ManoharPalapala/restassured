package service;

import builder.ApiRequestSpecBuilder;
import client.RestClient;
import config.ConfigManager;
import constant.AuthEndpoint;
import dto.requests.TokenRequest;
import dto.responses.TokenResponse;
import factory.RequestSpecificationFactory;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import manager.SessionManager;
import requestConfig.BaseUriConfig;
import requestConfig.BasicAuthConfig;
import requestConfig.ContentTypeConfig;
import requestConfig.LoggingConfig;

import java.util.Map;

public class AuthService {


    private final RestClient client = RestClient.getInstance();
    private final ConfigManager config = ConfigManager.getInstance();

    public void generateAccessToken() {

        Response response = client.post(
                ApiRequestSpecBuilder.spec()
                        .add(new BaseUriConfig(config.getProperty("paypal.base.uri")))
                        .add(new ContentTypeConfig(ContentType.URLENC))
                        .add(new BasicAuthConfig(config.getProperty("paypal.client.id"),config.getProperty("paypal.client.secret")))
                        .add(new LoggingConfig())
                .build(),
                AuthEndpoint.PAYPAL_TOKEN,
                Map.of("grant_type","client_credentials"));

        TokenResponse token = response.as(TokenResponse.class);
        SessionManager.setAccessToken(token.getAccessToken());
    }
}
