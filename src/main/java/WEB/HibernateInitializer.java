package WEB;

import javax.servlet.*;
import DAO.HibernateUtil;
import org.hibernate.SessionFactory;

public class HibernateInitializer implements ServletContextListener {

    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("=== Initializing Hibernate ===");
        try {
            // Just test the SessionFactory creation - don't open/close session
            // This will reveal mapping errors
            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
            System.out.println("✓ Hibernate SessionFactory created successfully");

        } catch (Exception e) {
            System.err.println("✗ Hibernate initialization FAILED: " + e.getMessage());
            e.printStackTrace();
            // DON'T rethrow the exception - this causes deployment to fail
            // Just log it and let the app try to continue
        }
    }

    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("=== Shutting down Hibernate ===");
        HibernateUtil.shutdown();
    }
}
