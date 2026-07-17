package manager;

public final class SessionManager {

    private SessionManager() {
        throw new AssertionError("Utility class cannot be instantiated.");
    }

    private static final ThreadLocal<String> ACCESS_TOKEN = new ThreadLocal<>();
    private static final ThreadLocal<String> REFRESH_TOKEN = new ThreadLocal<>();

    public static void setAccessToken(String token) {
        ACCESS_TOKEN.set(token);
    }

    public static String getAccessToken() {
        return ACCESS_TOKEN.get();
    }

    public static void setRefreshToken(String token) {
        REFRESH_TOKEN.set(token);
    }

    public static String getRefreshToken() {
        return REFRESH_TOKEN.get();
    }

    public static void clearToken() {
        ACCESS_TOKEN.remove();
        REFRESH_TOKEN.remove();
    }

}
