package dat;

import dat.config.HibernateConfig;
import dat.entities.Person;
import dat.entities.PersonDetail;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Dolphin");

        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory("dolphin");
        try (EntityManager em = emf.createEntityManager()) {
            Person p1 = new Person("Hanzi");
            PersonDetail pd1 = new PersonDetail("Algade 2", 4300, "Holbæk", 45);
            p1.addPersonDetail(pd1);

            em.getTransaction().begin();
                em.persist(p1);
            em.getTransaction().commit();
        }
    }
}