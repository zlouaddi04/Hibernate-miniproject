package DAO;

import ENTITY.Employe;
import ENTITY.Machine;
import ENTITY.Panne;
import ENTITY.Personne;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;


public class ServiceDao {

    public static boolean addEmployee(Employe employee) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            session.save(employee);  // This saves both Personne and Employe due to inheritance
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }
    public static Personne getPersonne(String email, String motPasse) {
        Session session = HibernateUtil.getSession();
        try {
            String hql = "FROM Personne p WHERE p.email = :email AND p.motPasse = :motPasse";
            Query<Personne> query = session.createQuery(hql, Personne.class);
            query.setParameter("email", email);
            query.setParameter("motPasse", motPasse);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Get Personne by email only
    public static Personne getPersonne(String email) {
        Session session = HibernateUtil.getSession();
        try {
            String hql = "FROM Personne p WHERE p.email = :email";
            Query<Personne> query = session.createQuery(hql, Personne.class);
            query.setParameter("email", email);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Get Machine by ID
    public static Machine getMachine(String idMachine) {
        Session session = HibernateUtil.getSession();
        try {
            String hql = "FROM Machine m WHERE m.id_machine = :idMachine";
            Query<Machine> query = session.createQuery(hql, Machine.class);
            query.setParameter("idMachine", idMachine);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Add Panne to database
    public static boolean addPanne(Panne panne) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            session.save(panne);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    // Get all machines (for dropdown)
    public static List<Machine> getAllMachine() {
        Session session = HibernateUtil.getSession();
        try {
            String hql = "FROM Machine";
            Query<Machine> query = session.createQuery(hql, Machine.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Get unresolved pannes for a person
    public static List<Panne> getPannePersonneNonResolu(String email) {
        Session session = HibernateUtil.getSession();
        try {
            // Use JOIN FETCH to load relationships eagerly
            String hql = "SELECT p FROM Panne p " +
                    "LEFT JOIN FETCH p.machine " +
                    "LEFT JOIN FETCH p.employe " +
                    "WHERE p.employe.email = :email AND p.finPan IS NULL";

            Query<Panne> query = session.createQuery(hql, Panne.class);
            query.setParameter("email", email);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    public static boolean addMachine(Machine machine) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            session.save(machine);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }
}
