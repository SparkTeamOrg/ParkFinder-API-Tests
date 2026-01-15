package data_providers;

import org.testng.annotations.DataProvider;

import static config.ConfigProvider.*;
import static config.ConfigProvider.ADMIN_PASSWORD;

public class LoginDataProvider {

    @DataProvider(name = "validLoginData")
    public static Object[][] validLoginData() {
        return new Object[][] {
                { USER_EMAIL, USER_PASSWORD, false },
                { ADMIN_EMAIL, ADMIN_PASSWORD, true }
        };
    }

    @DataProvider(name = "invalidEmailData")
    public static Object[][] invalidEmailData() {
        return new Object[][] {
                { "invalid-email@gmail.com", USER_PASSWORD, false },
                { "invalid-email@gmail.com", ADMIN_PASSWORD, true },
        };
    }

    @DataProvider(name = "invalidPasswordData")
    public static Object[][] invalidPasswordData() {
        return new Object[][] {
                { USER_EMAIL, "invalidPassword123", false },
                { ADMIN_EMAIL, "invalidPassword123", true },
        };
    }
}
