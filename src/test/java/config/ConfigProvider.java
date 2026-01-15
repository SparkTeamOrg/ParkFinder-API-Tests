package config;

import io.github.cdimascio.dotenv.Dotenv;

public class ConfigProvider {

    private static final Dotenv env = Dotenv.load();

    public static String BASE_URI = env.get("BASE_URI");
    public static String USER_EMAIL = env.get("USER_EMAIL");
    public static String USER_PASSWORD = env.get("USER_PASSWORD");
    public static String ADMIN_EMAIL = env.get("ADMIN_EMAIL");
    public static String ADMIN_PASSWORD = env.get("ADMIN_PASSWORD");
}