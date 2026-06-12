package UzBank.Model;
public class Foydalanuvchi {
        private String id;
        private String ism;
        private String login;
        private String parol;
        private Rol rol;

    public Foydalanuvchi() {
    }

    public Foydalanuvchi(String id, String ism, String login, String parol, Rol rol) {
        this.id = id;
        this.ism = ism;
        this.login = login;
        this.parol = parol;
        this.rol = rol;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIsm() {
        return ism;
    }

    public void setIsm(String ism) {
        this.ism = ism;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getParol() {
        return parol;
    }

    public void setParol(String parol) {
        this.parol = parol;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "Foydalanuvchi{" +
                "id='" + id + '\'' +
                ", ism='" + ism + '\'' +
                ", login='" + login + '\'' +
                ", parol='" + parol + '\'' +
                ", rol=" + rol +
                '}';
    }
}
