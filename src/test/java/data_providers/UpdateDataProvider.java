package data_providers;

import org.testng.annotations.DataProvider;

public class UpdateDataProvider {

    @DataProvider(name = "invalidUpdateInputs")
    public static Object[][] invalidUpdateInputs() {
        return new Object[][] {
                { "john", "doe" },
                { "Jo123", "Doe123" },
                { "Jo_/*", "Do@*#" },
                { "Longfirstnameeeeeeeeeeeeeeeeeee", "Longlastnameeeeeeeeeeeeeeeeeeee"}
        };
    }
}
