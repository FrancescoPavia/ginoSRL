import java.util.UUID;

public class Prodotto {

    public UUID id;
    public String nome_prodotto;
    public String disponibile;
    public String data_acquisto;
    public double prezzo;

    public Prodotto(UUID id, String nome_prodotto, String disponibile, String data_acquisto, double prezzo) {
        this.id = id;
        this.nome_prodotto = nome_prodotto;
        this.disponibile = disponibile;
        this.data_acquisto = data_acquisto;
        this.prezzo = prezzo;

    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setNome_prodotto(String nome_prodotto) {this.nome_prodotto = nome_prodotto;}

    public void setDisponibile(String disponibile) {
        this.disponibile = disponibile;
    }

    public void setData_acquisto(String data_acquisto) {
        this.data_acquisto = data_acquisto;
    }

    public void setPrezzo(float prezzo) {
        this.prezzo = prezzo;
    }

    public UUID getId() {
        return id;
    }

    public String getNome_prodotto() {return nome_prodotto;}

    public String isDisponibile() {
        return disponibile;
    }

    public String getData_acquisto() {
        return data_acquisto;
    }

    public double getPrezzo() {
        return prezzo;
    }

    // a. Cliente ordina
    public void ordina(String nomeCliente) {
        System.out.println(nomeCliente + " ha ordinato " + nome_prodotto);
        while (disponibile.equals("False")) {
            try {
                wait(); // attende fornitura
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        consegna(nomeCliente);
    }

    // b. Fornitore fornisce
    public void fornisci() {
        disponibile = "True";
        System.out.println("Prodotto " + nome_prodotto + " fornito al magazzino");
        notifyAll();
    }

    // c. Consegna
    public void consegna(String nomeCliente) {
        disponibile = "False";
        System.out.println("Prodotto " + nome_prodotto + " consegnato a " + nomeCliente);
    }

}
