package ENTITY;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Employe extends Personne{

    private String job;
    private List<Panne> Pannes;

    public Employe(String email, String nomPrenom, String motPasse, String job) {
        super(email,nomPrenom, motPasse);
        this.job=job;
        this.Pannes=new ArrayList<>();

    }

    public Employe() {

    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public List<Panne> getPannes() {
        return Pannes;
    }

    public void setPannes(List<Panne> pannes) {
        Pannes = pannes;
    }

    @Override
    public String toString() {
        return "Personne{" +
                "email='" + this.getEmail() + '\'' +
                ", nomPrenom='" + this.getNomPrenom() + '\'' +
                ", motPasse='" + this.getMotPasse() + '\'' +
                ", job='" + job + '\'' +
                '}';
    }
}
