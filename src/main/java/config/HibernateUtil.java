package config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Utilitas singleton untuk mengelola SessionFactory Hibernate.
 */
public class HibernateUtil {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure() // otomatis mencari hibernate.cfg.xml di classpath
                    .addAnnotatedClass(Model.AlatMusik.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Gagal membuat SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
