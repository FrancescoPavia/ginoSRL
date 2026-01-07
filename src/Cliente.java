import java.io.Serializable;

public class Cliente extends Thread implements Serializable {

    private String codice_fiscale;
    private String nome;
    private String cognome;
    private String telefono;
    private String email;
    private String via;
    private String civico;
    private String CAP;
    private String comune;
    private String password;

    public Cliente(String codice_fiscale, String nome, String cognome, String telefono, String email, String via, String civico, String CAP, String comune, String password) {
        this.codice_fiscale = codice_fiscale;
        this.nome = nome;
        this.cognome = cognome;
        this.telefono = telefono;
        this.email = email;
        this.via = via;
        this.civico = civico;
        this.CAP = CAP;
        this.comune = comune;
        this.password = password;
    }

    public void setCodice_fiscale(String codice_fiscale) {
        this.codice_fiscale = codice_fiscale;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public void setCivico(String civico) {
        this.civico = civico;
    }

    public void setCAP(String CAP) {
        this.CAP = CAP;
    }

    public void setComune(String comune) {
        this.comune = comune;
    }

    public void setPassword(String password) {this.password = password;}

    public String getCodice_fiscale() {
        return codice_fiscale;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public String getVia() {
        return via;
    }

    public String getCivico() {
        return civico;
    }

    public String getCAP() {
        return CAP;
    }

    public String getComune() {
        return comune;
    }

    public String getPassword() {return password;}

}
