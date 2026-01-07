import java.util.UUID;

public class VideoGame extends Prodotto{

    private String titolo;
    private String piattaforma;
    private String azienda;

    public VideoGame(UUID id, String nome_prodotto, String disponibile, String data_acquisto, double prezzo, String titolo, String piattaforma, String azienda) {
        super(id, nome_prodotto, disponibile, data_acquisto, prezzo);
        this.titolo = titolo;
        this.piattaforma = piattaforma;
        this.azienda = azienda;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public void setPiattaforma(String piattaforma) {
        this.piattaforma = piattaforma;
    }

    public void setAzienda(String azienda) {
        this.azienda = azienda;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getPiattaforma() {
        return piattaforma;
    }

    public String getAzienda() {
        return azienda;
    }
}
