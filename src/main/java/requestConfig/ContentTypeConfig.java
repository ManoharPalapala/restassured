package requestConfig;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import java.util.Objects;

public final class ContentTypeConfig implements RequestConfig {

    private final ContentType contentType;

    public ContentTypeConfig(ContentType contentType) {
        this.contentType = Objects.requireNonNull(contentType, "Content-Type cannot be null");
    }

    @Override
    public void apply(RequestSpecBuilder builder) {

        Objects.requireNonNull(builder, "RequestSpecBuilder cannot be null");
        builder.setContentType(contentType);
    }
}

