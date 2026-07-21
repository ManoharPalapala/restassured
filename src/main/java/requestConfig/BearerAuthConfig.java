package requestConfig;

import io.restassured.builder.RequestSpecBuilder;

import java.util.Objects;

public final class BearerAuthConfig implements RequestConfig{

    private final String token;

    public BearerAuthConfig(String token) {
        this.token = Objects.requireNonNull(token);
    }

    @Override
    public void apply(RequestSpecBuilder builder) {
        builder.addHeader("Authorization","Bearer "+token);
    }
}
