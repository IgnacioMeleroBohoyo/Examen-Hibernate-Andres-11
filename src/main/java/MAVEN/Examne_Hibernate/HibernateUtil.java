package MAVEN.Examne_Hibernate;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.EntityManagerFactory;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    private static final EntityManagerFactory entityManagerFactory;

    static {

        try {

            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();

            entityManagerFactory = sessionFactory;

        } catch (Throwable e) {

            System.err.println("Error al crear SessionFactory:");

            e.printStackTrace();

            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {

        return sessionFactory;
    }

    public static EntityManagerFactory getEntityManagerFactory() {

        return entityManagerFactory;
    }

    public static void shutdown() {

        if (sessionFactory != null) {

            sessionFactory.close();
        }
    }
}