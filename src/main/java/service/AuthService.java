package service;

import client.RestClient;
import constant.AuthEndpoint;
import dto.requests.TokenRequest;
import dto.responses.TokenResponse;
import factory.RequestSpecificationFactory;
import io.restassured.response.Response;

public class AuthService {


    private final RestClient client = RestClient.getInstance();

    public TokenResponse login(TokenRequest request) {

        Response response = client.post(
                RequestSpecificationFactory.loginSpec(),
                AuthEndpoint.LOGIN,
                request
        );
        return response.as(TokenResponse.class);
    }
}
