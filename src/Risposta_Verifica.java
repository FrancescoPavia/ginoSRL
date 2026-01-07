import java.io.Serializable;

public class Risposta_Verifica implements Serializable {

    private Integer SatusCode;
    private String Text;

    public Risposta_Verifica(Integer satusCode, String text) {
        SatusCode = satusCode;
        Text = text;
    }

    public void setSatusCode(Integer satusCode) {
        SatusCode = satusCode;
    }

    public void setText(String text) {
        Text = text;
    }

    public Integer getSatusCode() {return SatusCode;}
    public String getText() {return Text;}
}
