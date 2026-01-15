package utility;

import api.constants.StatusCodes;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.HttpURLConnection;
import java.util.Objects;

public class ImageUtility {

    public static Boolean checkUrlResponseCode(String path) {
        try {
            var localPath = path.replace("10.0.2.2", "localhost");
            URL url = new URL(localPath);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            return connection.getResponseCode() == StatusCodes.SUCCESS;
        } catch (IOException e) {
            return false;
        }
    }

    public static File getImage(String imageName) {
        return new File(Objects.requireNonNull(ImageUtility.class.getClassLoader().getResource(imageName)).getFile());
    }
}
