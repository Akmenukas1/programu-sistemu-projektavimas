import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GenericHibernateMultiTenancyTest {
    private EntityManagerFactory entityManagerFactory;
    private GenericHibernate genericHibernate;
    private User firstTenant;
    private User secondTenant;

    @BeforeEach
    void setUp() {
        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.driver", "org.sqlite.JDBC");
        properties.put("jakarta.persistence.jdbc.url", "jdbc:sqlite::memory:");
        properties.put("hibernate.dialect", "org.hibernate.community.dialect.SQLiteDialect");
        properties.put("hibernate.hbm2ddl.auto", "create-drop");
        properties.put("hibernate.show_sql", "false");
        entityManagerFactory = Persistence.createEntityManagerFactory("Persistence", properties);
        genericHibernate = new GenericHibernate(entityManagerFactory);

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        entityManager.getTransaction().begin();
        firstTenant = user("tenant-one");
        secondTenant = user("tenant-two");
        entityManager.persist(firstTenant);
        entityManager.persist(secondTenant);
        entityManager.persist(transaction("first tenant transaction", firstTenant));
        entityManager.persist(transaction("second tenant transaction", secondTenant));
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @AfterEach
    void tearDown() {
        if (genericHibernate != null && genericHibernate.entityManager.isOpen()) {
            genericHibernate.entityManager.close();
        }
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
    }

    @Test
    void getAllUserReturnsOnlyTransactionsForRequestedTenant() {
        List<Irasas> firstTenantTransactions = genericHibernate.getAllUser(Irasas.class, firstTenant);
        List<Irasas> secondTenantTransactions = genericHibernate.getAllUser(Irasas.class, secondTenant);

        assertEquals(List.of("first tenant transaction"),
                firstTenantTransactions.stream().map(Irasas::getPavadinimas).toList());
        assertEquals(List.of("second tenant transaction"),
                secondTenantTransactions.stream().map(Irasas::getPavadinimas).toList());
        assertTrue(firstTenantTransactions.stream().noneMatch(t -> t.getUser().getId() == secondTenant.getId()));
        assertTrue(secondTenantTransactions.stream().noneMatch(t -> t.getUser().getId() == firstTenant.getId()));
    }

    private static User user(String username) {
        User user = new User();
        user.setUsername(username);
        user.setPassword("test-password");
        return user;
    }

    private static Irasas transaction(String name, User user) {
        Irasas transaction = new Irasas();
        transaction.setPavadinimas(name);
        transaction.setKategorija("test");
        transaction.setSuma(10.0);
        transaction.setData(LocalDate.now().toString());
        transaction.setTipas(IrasoTipas.PAJAMOS);
        transaction.setUser(user);
        return transaction;
    }
}
