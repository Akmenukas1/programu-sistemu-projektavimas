import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//KLASE SU BAZINIAI CRUD, reikia tik reikiamoje vietoje pakviesti
public class GenericHibernate {

    protected EntityManager entityManager;

    public GenericHibernate(EntityManagerFactory entityManagerFactory) {
        this.entityManager = entityManagerFactory.createEntityManager();
    }

    public <T> void create(T entity) {
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(entity); //INSERT
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public <T> void update(T entity) {
        try {
            entityManager.getTransaction().begin();
            entityManager.merge(entity); //UPDATE
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Sis variantas ne visada veiks
    //Veikia puikiai, kai neturim jokiu rysiu
    public <T> void delete(T entity) {
        try {
            entityManager.getTransaction().begin();
            entityManager.remove(entity); //DELETE
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //READ operacija, visiems visiems duomenims

    public <T> List<T> getAll(Class<T> entityClass) {
        List<T> list = new ArrayList<>();
        try {
            CriteriaQuery criteriaQuery = entityManager.getCriteriaBuilder().createQuery();
            criteriaQuery.select(criteriaQuery.from(entityClass));
            Query q = entityManager.createQuery(criteriaQuery);
            list = q.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public <T> List<T> getAllUser(Class<T> entityClass, User user) {
        List<T> list = new ArrayList<>();
        try {
            CriteriaQuery<T> criteriaQuery = entityManager.getCriteriaBuilder().createQuery(entityClass);
            Root<T> root = criteriaQuery.from(entityClass);
            criteriaQuery.select(root);
            criteriaQuery.where(
                    entityManager.getCriteriaBuilder().and(
                            entityManager.getCriteriaBuilder().equal(
                                    root.get("user").get("id"), user.getId()
                            ),
                            entityManager.getCriteriaBuilder().lessThanOrEqualTo(
                                     root.get("data"), LocalDate.now().toString()
                            )
                    )
            );

            Query q = entityManager.createQuery(criteriaQuery);
            list = q.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public <T> T getEntityById(Class<T> entityClass, int id) {
        T result = null;
        try {
            entityManager.getTransaction().begin();
            result = entityManager.find(entityClass, id);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}
