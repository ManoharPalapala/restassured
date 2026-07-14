package requestConfig;

import io.restassured.builder.RequestSpecBuilder;
import java.util.Objects;

public final class BaseUriConfig implements RequestConfig {

    private final String baseUri;
    private final String basePath;

    public BaseUriConfig(String baseUri) {
        this(baseUri, null);
    }

    public BaseUriConfig(String baseUri, String basePath) {

        this.baseUri = Objects.requireNonNull(baseUri, "Base URI cannot be null").trim();
        this.basePath = basePath == null ? "" : basePath.trim();
    }

    @Override
    public void apply(RequestSpecBuilder builder) {

        Objects.requireNonNull(builder, "RequestSpecBuilder cannot be null");
        builder.setBaseUri(baseUri);

        if (!basePath.isEmpty()) {
            builder.setBasePath(basePath);
        }
    }
}
