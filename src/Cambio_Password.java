import java.io.Serializable;

public class Cambio_Password implements Serializable {
    private static final long serialVersionUID = 1L;
    private String cf;
    private String token;
    private String nuovaPassword;

    public Cambio_Password(String cf, String token, String nuovaPassword) {
        this.cf = cf;
        this.token = token;
        this.nuovaPassword = nuovaPassword;
    }

    public String getCf() {
        return cf;
    }

    public String getToken() {
        return token;
    }

    public String getNuovaPassword() {
        return nuovaPassword;
    }
}
