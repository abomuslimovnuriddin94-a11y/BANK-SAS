package UzBank.Model;

public class Tranzaksiya {

    private String id;
    private String turi;
    private double summa;
    private String sana;

    public Tranzaksiya() {
    }

    public Tranzaksiya(String id, String turi, double summa, String sana) {
        this.id = id;
        this.turi = turi;
        this.summa = summa;
        this.sana = sana;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTuri() {
        return turi;
    }

    public void setTuri(String turi) {
        this.turi = turi;
    }

    public double getSumma() {
        return summa;
    }

    public void setSumma(double summa) {
        this.summa = summa;
    }

    public String getSana() {
        return sana;
    }

    public void setSana(String sana) {
        this.sana = sana;
    }

    @Override
    public String toString() {
        return "Tranzaksiya{" +
                "id='" + id + '\'' +
                ", turi='" + turi + '\'' +
                ", summa=" + summa +
                ", sana='" + sana + '\'' +
                '}';
    }
}
