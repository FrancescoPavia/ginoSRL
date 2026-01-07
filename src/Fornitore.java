public class Fornitore  extends Thread implements Runnable{

    private String piva;
    private String nome;
    private String telefono;
    private String email;
    private Prodotto prodotto;

    public Fornitore(String piva, String nome, String telefono, String email) {
        this.piva = piva;
        this.nome = nome;
        this.telefono = telefono;
        this.email = email;
    }

    public void setPiva(String piva) {
        this.piva = piva;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPiva() {
        return piva;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public void run() {

        try{

            Thread.sleep(3000);

        } catch (InterruptedException e){

            e.printStackTrace();

        }

        prodotto.fornisci();

    }

}
