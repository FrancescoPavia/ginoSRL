import java.util.UUID;

public class Tv extends Prodotto{

    private String marca;
    private String modello;

    public Tv(UUID id, String nome_prodotto, String disponibile, String data_acquisto, double prezzo, String marca, String modello) {
        super(id, nome_prodotto, disponibile, data_acquisto, prezzo);
        this.marca = marca;
        this.modello = modello;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public String getMarca() {
        return marca;
    }

    public String getModello() {
        return modello;
    }
}
