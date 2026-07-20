package constant;

public final class AuthEndpoint {

    private AuthEndpoint() {
        throw new AssertionError("Utility class cannot be instantiated.");
    }

    public static final String PAYPAL_TOKEN = "/v1/oauth2/token";

}
