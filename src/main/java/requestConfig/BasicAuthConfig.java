package requestConfig;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import static io.restassured.RestAssured.preemptive;

import java.util.Objects;


public final class BasicAuthConfig implements RequestConfig{

    private final String username;
    private final String password;

    public BasicAuthConfig(String username, String password) {
        this.username = Objects.requireNonNull(username);
        this.password = Objects.requireNonNull(password);
    }

    @Override
    public void apply(RequestSpecBuilder builder) {
        builder.setAuth(preemptive().basic(username,password));
    }
}
