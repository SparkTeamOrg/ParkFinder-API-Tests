package data_providers;

import org.testng.annotations.DataProvider;

public class ImagesDataProvider {

    @DataProvider(name = "validImages")
    public static Object[][] validLoginData() {
        return new Object[][] {
                { "kotlin_logo_jpeg.jpeg" },
                { "kotlin_logo_jpg.jpg" },
                { "kotlin_logo_png.png" }
        };
    }
}
