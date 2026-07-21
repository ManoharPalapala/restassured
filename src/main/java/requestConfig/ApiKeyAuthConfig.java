package requestConfig;

import io.restassured.builder.RequestSpecBuilder;
import org.apache.http.client.methods.RequestBuilder;

import java.util.Collections;
import java.util.Objects;

public final class ApiKeyAuthConfig implements RequestConfig{

    private final String headerName;
    private final String headerLocation;
    private final String apiKey;

    public ApiKeyAuthConfig(String headerName, String headerLocation, String apiKey) {
        this.headerName = Objects.requireNonNull(headerName);
        this.headerLocation = Objects.requireNonNull(headerLocation);
        this.apiKey = Objects.requireNonNull(apiKey);
    }

    @Override
    public void apply(RequestSpecBuilder builder) {
        switch (headerLocation) {
            case "HEADER":

                builder.addHeader(
                        headerName,
                        apiKey
                );
                break;

            case "QUERY":

                builder.addQueryParams(
                        Collections.singletonMap(
                                headerName,
                                apiKey
                        )
                );
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported API Key Location : " + headerLocation
                );
        }



    }
}
