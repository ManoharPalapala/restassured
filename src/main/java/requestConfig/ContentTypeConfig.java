package requestConfig;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import java.util.Objects;

public final class ContentTypeConfig implements RequestConfig {

    private final ContentType contentType;
    private final ContentType acceptType;

    public ContentTypeConfig(ContentType contentType, ContentType acceptType) {

        this.contentType = Objects.requireNonNull(contentType, "Content-Type cannot be null");
        this.acceptType = acceptType;
    }

    @Override
    public void apply(RequestSpecBuilder builder) {

        Objects.requireNonNull(builder, "RequestSpecBuilder cannot be null");
        builder.setContentType(contentType);

        if (acceptType != null) {
            builder.setAccept(acceptType);
        }
    }
}

