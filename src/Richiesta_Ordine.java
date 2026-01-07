import java.io.Serializable;

public class Richiesta_Ordine implements Serializable {

    private String nomeProdotto;

    public Richiesta_Ordine(String nomeProdotto) {
        this.nomeProdotto = nomeProdotto;
    }

    public String getNomeProdotto() {
        return nomeProdotto;
    }

}
