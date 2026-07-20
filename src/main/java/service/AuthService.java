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

public class AuthService {


    private final RestClient client = RestClient.getInstance();
    private final ConfigManager config = ConfigManager.getInstance();

    public TokenResponse generateAccessToken() {

        Response response = client.post(
                RequestSpecificationFactory.paypalOAuthSpec(),
                AuthEndpoint.PAYPAL_TOKEN,
                "grant_type=client_credentials");

        TokenResponse token = response.as(TokenResponse.class);
        SessionManager.setAccessToken(token.getAccessToken());
        return token;
    }
}
