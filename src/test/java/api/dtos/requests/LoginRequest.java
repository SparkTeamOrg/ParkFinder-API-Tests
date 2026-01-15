package api.dtos.requests;

public class LoginRequest {

    private String email;
    private String password;
    private Boolean adminApp;

    public LoginRequest() {};

    public LoginRequest(String email, String password, Boolean adminApp) {
        this.email = email;
        this.password = password;
        this.adminApp = adminApp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getAdminApp() {
        return adminApp;
    }

    public void setAdminApp(Boolean adminApp) {
        this.adminApp = adminApp;
    }
}
