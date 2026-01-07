import java.util.UUID;

public class Film extends Prodotto{

    private String produttore;
    private String genere;
    private String anno;

    public Film(UUID id, String nome_prodotto, String disponibile, String data_acquisto, double prezzo, String produttore, String genere, String anno) {
        super(id, nome_prodotto, disponibile, data_acquisto, prezzo);
        this.produttore = produttore;
        this.genere = genere;
        this.anno = anno;
    }

    public void setProduttore(String produttore) {
        this.produttore = produttore;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public void setAnno(String anno) {
        this.anno = anno;
    }

    public String getProduttore() {
        return produttore;
    }

    public String getGenere() {
        return genere;
    }

    public String getAnno() {
        return anno;
    }
}
