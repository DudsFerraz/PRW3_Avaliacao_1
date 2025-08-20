package Util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    public static final EntityManagerFactory factory = Persistence.createEntityManagerFactory("school");

    public static EntityManager getEntityManager() {
        return factory.createEntityManager();
    }
}
