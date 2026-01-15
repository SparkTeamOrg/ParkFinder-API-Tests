package utility;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;

import java.util.Base64;
import java.util.Date;

public class TokenUtility {

    public static String ACCESS_TOKEN;
    public static String REFRESH_TOKEN;

    public static void setTokens(String accessToken, String refreshToken) {
        ACCESS_TOKEN = accessToken;
        REFRESH_TOKEN = refreshToken;
    }

    public static boolean validateToken(String token) {
        try {
            DecodedJWT decodedJWT = JWT.decode(token);
            Date expirationDate = decodedJWT.getExpiresAt();
            return expirationDate != null && !expirationDate.before(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isValidBase64(String token) {
        try {
            Base64.getDecoder().decode(token);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
