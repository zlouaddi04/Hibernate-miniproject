package ENTITY;

import java.util.Date;
import java.util.Objects;

public class Panne {
    private int numPan;
    private Date datePan;
    private String descriptif;
    private Date finPan;
    private Employe employe;
    private Machine machine;


    public Panne(int numPan, Date datePan, String descriptif,Employe employe,Machine machine) {
        this.numPan = numPan;
        this.datePan = new Date();
        this.descriptif = descriptif;
        this.employe = employe;
        this.machine = machine;
    }

    public Panne() {

    }

    public int getNumPan() {
        return numPan;
    }

    public void setNumPan(int numPan) {
        this.numPan = numPan;
    }

    public Date getDatePan() {
        return datePan;
    }

    public void setDatePan(Date datePan) {
        this.datePan = datePan;
    }

    public String getDescriptif() {
        return descriptif;
    }

    public void setDescriptif(String descriptif) {
        this.descriptif = descriptif;
    }

    public Date getFinPan() {
        return finPan;
    }

    public void setFinPan(Date finPan) {
        this.finPan = finPan;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public Machine getMachine() {
        return machine;
    }

    public void setMachine(Machine machine) {
        this.machine = machine;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Panne panne = (Panne) o;
        return numPan == panne.numPan;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numPan);
    }

    @Override
    public String toString() {
        return "Panne{" +
                "numPan=" + numPan +
                ", datePan=" + datePan +
                ", descriptif='" + descriptif + '\'' +
                ", finPan=" + finPan +
                ", employe=" + employe +
                ", machine=" + machine +
                '}';
    }
}
