import java.io.Serializable;

public class Richiesta_Recupero_Password implements Serializable {
    private static final long serialVersionUID = 1L;
    private String email;

    public Richiesta_Recupero_Password(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
