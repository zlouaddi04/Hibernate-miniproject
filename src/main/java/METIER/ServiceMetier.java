package METIER;

import DAO.ServiceDao;
import ENTITY.Employe;
import ENTITY.Machine;
import ENTITY.Panne;
import ENTITY.Personne;

import java.util.Date;
import java.util.List;

public class ServiceMetier {

    public static boolean addEmployee(Employe employee) {

        if (employee == null || employee.getEmail() == null || employee.getEmail().isEmpty()) {
            return false;
        }


        Personne existing = ServiceDao.getPersonne(employee.getEmail());
        if (existing != null) {
            return false;
        }

        return ServiceDao.addEmployee(employee);
    }

    public static boolean authentifierEmploye(String email, String motPasse) {
        Personne personne = ServiceDao.getPersonne(email, motPasse);
        return (personne != null && personne instanceof Employe);
    }

    public static Employe getEmployeByEmail(String email) {
        Personne personne = ServiceDao.getPersonne(email);
        return (personne instanceof Employe) ? (Employe) personne : null;
    }

    public static boolean declarerPanne(String emailEmploye, String idMachine, String descriptif) {
        try {
            Employe employe = getEmployeByEmail(emailEmploye);
            Machine machine = ServiceDao.getMachine(idMachine);

            if (employe == null || machine == null) {
                return false;
            }

            Panne nouvellePanne = new Panne();
            nouvellePanne.setDatePan(new Date());
            nouvellePanne.setDescriptif(descriptif);
            nouvellePanne.setEmploye(employe);
            nouvellePanne.setMachine(machine);

            return ServiceDao.addPanne(nouvellePanne);
        } catch (Exception e) {
            return false;
        }
    }

    public static List<Machine> getAllMachine() {
        return ServiceDao.getAllMachine();
    }

    public static List<Panne> getPannePersonneNonResolu(String email) {
        return ServiceDao.getPannePersonneNonResolu(email);
    }
    public static boolean addMachine(Machine machine) {
        // Validate machine data
        if (machine == null ||
                machine.getId_machine() == null || machine.getId_machine().isEmpty() ||
                machine.getLibelle() == null || machine.getLibelle().isEmpty() ||
                machine.getEmplacement() == null || machine.getEmplacement().isEmpty()) {
            return false;
        }

        // Check if machine ID already exists
        Machine existing = ServiceDao.getMachine(machine.getId_machine());
        if (existing != null) {
            return false; // Machine ID already exists
        }

        // Call DAO to save machine
        return ServiceDao.addMachine(machine);
    }


}
