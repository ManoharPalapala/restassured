package service;

import client.RestClient;
import dto.requests.TokenRequest;
import dto.responses.TokenResponse;
import factory.RequestSpecificationFactory;
import io.restassured.response.Response;

public class AuthService {

    private static final String LOGIN_ENDPOINT = "";

    private final RestClient client = RestClient.getInstance();

    public TokenResponse login(TokenRequest request) {

        Response response = client.post(
                RequestSpecificationFactory.loginSpec(),
                LOGIN_ENDPOINT,
                request
        );
        return response.as(TokenResponse.class);
    }
}
