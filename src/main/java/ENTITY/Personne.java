package ENTITY;

public class Personne {

    private String email;
    private String nomPrenom;
    private String motPasse;

    public Personne(String email,String nomPrenom, String motPasse){
        this.motPasse = motPasse;
        this.email = email;
        this.nomPrenom = nomPrenom;
    }

    public Personne() {

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotPasse() {
        return motPasse;
    }

    public void setMotPasse(String motPasse) {
        this.motPasse = motPasse;
    }

    public String getNomPrenom() {
        return nomPrenom;
    }

    public void setNomPrenom(String nomPrenom) {
        this.nomPrenom = nomPrenom;
    }

    @Override
    public String toString() {
        return "Personne{" +
                "email='" + email + '\'' +
                ", nomPrenom='" + nomPrenom + '\'' +
                ", motPasse='" + motPasse + '\'' +
                '}';
    }
}
