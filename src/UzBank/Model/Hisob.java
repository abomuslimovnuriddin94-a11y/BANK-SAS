package UzBank.Model;

import UzBank.Model.Foydalanuvchi;
public class Hisob {
    private String hisobRaqami;
    private Foydalanuvchi egasi;
    private double balans;

    public Hisob() {
    }

    public Hisob(String hisobRaqami, Foydalanuvchi egasi, double balans) {
        this.hisobRaqami = hisobRaqami;
        this.egasi = egasi;
        this.balans = balans;
    }

    public String getHisobRaqami() {
        return hisobRaqami;
    }

    public void setHisobRaqami(String hisobRaqami) {
        this.hisobRaqami = hisobRaqami;
    }

    public Foydalanuvchi getEgasi() {
        return egasi;
    }

    public void setEgasi(Foydalanuvchi egasi) {
        this.egasi = egasi;
    }

    public double getBalans() {
        return balans;
    }

    public void setBalans(double balans) {
        this.balans = balans;
    }

    @Override
    public String toString() {
        return "Hisob{" +
                "hisobRaqami='" + hisobRaqami + '\'' +
                ", egasi=" + egasi +
                ", balans=" + balans +
                '}';
    }
}