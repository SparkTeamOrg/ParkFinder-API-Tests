package data_providers;

import org.testng.annotations.DataProvider;

import static utility.RandomUtility.generateRandomString;

public class VehicleBrandDataProvider {

    @DataProvider(name = "invalidBrandNames")
    public static Object[][] invalidUpdateInputs() {
        return new Object[][] {
                { ""},
                { "J" },
                { generateRandomString(51) }
        };
    }
}
