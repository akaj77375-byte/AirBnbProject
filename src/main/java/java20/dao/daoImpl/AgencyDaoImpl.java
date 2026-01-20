package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.dao.AgencyDao;
import java20.entity.Agency;
import org.hibernate.HibernateException;

import java.util.List;

public class AgencyDaoImpl implements AgencyDao {
        EntityManager em= HibernateConfig.getEntityManagerFactory().createEntityManager();
    @Override
    public String saveAgency(Agency agency) {
        try {
            em.getTransaction().begin();
            em.persist(agency); // Address автоматтык сакталат (CascadeType.ALL)
            em.getTransaction().commit();
            return "Agency saved successfully";
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return "Error while saving agency";
        } finally {
            em.close();
        }

    }

    @Override
    public Agency getById(Long id) {
        Agency agency=em.find(Agency.class,id);
        em.close();
        return agency;
    }

    @Override
    public List<Agency> getAll() {
        List<Agency>agencies=em.createQuery("FROM Agency ",Agency.class).getResultList();
        em.close();
        return agencies;
    }

    @Override
    public String update(Long id, Agency newAgency) {
        try{
            em.getTransaction().begin();
            Agency agency=em.find(Agency.class,id);
            if(agency!=null){
                agency.setName(newAgency.getName());
                agency.setPhoneNumber(newAgency.getPhoneNumber());
                agency.setAddress(newAgency.getAddress());
                agency.setOwners(newAgency.getOwners());
                agency.setRentInfo(newAgency.getRentInfo());
                em.getTransaction().commit();
                em.close();
            return "Address updated successfully";
        } else {
            return "Address not found";
        }
    } catch (
    HibernateException e) {
        if (em.getTransaction().isActive()) em.getTransaction().rollback();
        throw new RuntimeException(e);
    } finally {
        em.close();
    }
    }

    @Override
    public String delete(Long id) {
        try {
            em.getTransaction().begin();

            Agency agency = em.find(Agency.class, id);
            if (agency == null) {
                return "Agency not found";
            }

            em.remove(agency);
            em.getTransaction().commit();
            return "Agency deleted successfully";
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return "Error while deleting agency";
        } finally {
            em.close();
        }
    }
}
