package requestConfig;

import io.restassured.builder.RequestSpecBuilder;

public interface RequestConfig {

    void apply(RequestSpecBuilder builder);
}
