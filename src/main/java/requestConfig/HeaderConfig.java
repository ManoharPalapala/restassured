package requestConfig;

import io.restassured.builder.RequestSpecBuilder;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class HeaderConfig implements RequestConfig{

    private final Map<String, String> headers;

    public HeaderConfig(Map<String, String> headers) {
        this.headers = new LinkedHashMap<>(Objects.requireNonNull(headers));
    }


    @Override
    public void apply(RequestSpecBuilder builder) {
        headers.forEach(builder::addHeader);
    }
}
