package api.dtos.requests;

public class UploadImageRequest {

    public String ProfileImage;

    public UploadImageRequest(String profileImage) {
        ProfileImage = profileImage;
    }

    public String getProfileImage() {
        return ProfileImage;
    }

    public void setProfileImage(String profileImage) {
        ProfileImage = profileImage;
    }
}
