import java.io.Serializable;

public class Risposta_Token implements Serializable {
    private static final long serialVersionUID = 1L;
    private String token;
    private String cf;

    public Risposta_Token(String token, String cf) {
        this.token = token;
        this.cf = cf;
    }

    public String getToken() {
        return token;
    }

    public String getCf() {
        return cf;
    }
}
