package service;

import builder.ApiRequestSpecBuilder;
import client.RestClient;
import config.ConfigManager;
import constant.AuthEndpoint;
import factory.RequestSpecificationFactory;
import io.restassured.response.Response;
import manager.SessionManager;
import requestConfig.BaseUriConfig;
import requestConfig.BearerAuthConfig;
import requestConfig.LoggingConfig;
import requestConfig.QueryParamConfig;

import java.util.Map;

public class UserService {

    private final RestClient client = RestClient.getInstance();
    private final ConfigManager config = ConfigManager.getInstance();

    public Response getUser() {
        return client
                .get(
                        ApiRequestSpecBuilder.spec()
                                .add(new BaseUriConfig(config.getProperty("paypal.base.uri")))
                                .add(new BearerAuthConfig(SessionManager.getAccessToken()))
                                .add(new QueryParamConfig(Map.of("schema","paypalv1.1")))
                                .add(new LoggingConfig())
                                .build(),
                        AuthEndpoint.USER_INFO
                );
    }
}
