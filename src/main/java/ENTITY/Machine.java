package ENTITY;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Machine {
    private String id_machine;
    private String Libelle;
    private String Emplacement;
    private List<Panne> pannes;

    public Machine(String idmachine, String idMachine, String libelle, String emplacement) {
        id_machine = idMachine;
        Libelle = libelle;
        Emplacement = emplacement;
        pannes=new ArrayList<>();
    }

    public Machine() {

    }

    public String getId_machine() {
        return id_machine;
    }

    public void setId_machine(String id_machine) {
        this.id_machine = id_machine;
    }

    public String getLibelle() {
        return Libelle;
    }

    public void setLibelle(String libelle) {
        Libelle = libelle;
    }

    public String getEmplacement() {
        return Emplacement;
    }

    public void setEmplacement(String emplacement) {
        Emplacement = emplacement;
    }

    public List<Panne> getPannes() {
        return pannes;
    }

    public void setPannes(List<Panne> pannes) {
        this.pannes = pannes;
    }

    @Override
    public String toString() {
        return "Machine{" +
                "Idmachine='" + id_machine + '\'' +
                ", Libelle='" + Libelle + '\'' +
                ", Emplacement='" + Emplacement + '\'' +
                '}';
    }
}
