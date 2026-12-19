package controller.constant;

public class CommonConst {

    public static final String SESSION_ACCOUNT = "account";

    public static final String GOOGLE_LINK_GET_TOKEN = "https://oauth2.googleapis.com/token";
    public static final String GOOGLE_LINK_GET_USER_INFO = "https://www.googleapis.com/oauth2/v3/userinfo?access_token=";
    public static final String GOOGLE_GRANT_TYPE = "authorization_code";
    public static final String GOOGLE_CLIENT_ID = System.getenv().getOrDefault("GOOGLE_CLIENT_ID", "");
    public static final String GOOGLE_CLIENT_SECRET = System.getenv().getOrDefault("GOOGLE_CLIENT_SECRET", "");
    public static final String GOOGLE_REDIRECT_URI = System.getenv().getOrDefault("GOOGLE_REDIRECT_URI", "");

    private CommonConst() {
    }
}
