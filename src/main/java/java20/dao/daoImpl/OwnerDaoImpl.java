package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.dao.OwnerDao;
import java20.entity.Agency;
import java20.entity.House;
import java20.entity.Owner;
import java20.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public class OwnerDaoImpl implements OwnerDao {
    @Override
    public String saveOwner(Owner owner) {
        EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();
        em.getTransaction().begin();
        em.persist(owner);
        em.getTransaction().commit();
        em.close();
        return "Owner saved";
    }

    @Override
    public String saveOwnerWithHouse(Owner owner, House house) {
        EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();
        em.getTransaction().begin();
        house.setOwner(owner);
        em.persist(owner);
        em.persist(house);
        em.getTransaction().commit();
        em.close();
        return "Owner with house saved";
    }

    @Override
    public String assignOwnerToAgency(Long ownerId, Long agencyId) {
        EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();
        em.getTransaction().begin();

        Owner owner = em.find(Owner.class, ownerId);
        Agency agency = em.find(Agency.class, agencyId);

        owner.getAgency().add(agency);
        agency.getOwners().add(owner);

        em.getTransaction().commit();
        em.close();
        return "Owner assigned to agency";
    }

    @Override
    public String deleteOwner(Long ownerId) {
        EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();
        em.getTransaction().begin();

        Owner owner = em.find(Owner.class, ownerId);

        List<House> houses = em.createQuery(
                "select h from House h where h.owner.id = :id",
                House.class
        ).setParameter("id", ownerId).getResultList();

        LocalDate today = LocalDate.now();

        for (House house : houses) {
            RentInfo rent = em.createQuery(
                            "select r from RentInfo r where r.house.id = :houseId",
                            RentInfo.class
                    ).setParameter("houseId", house.getId())
                    .getResultStream()
                    .findFirst()
                    .orElse(null);

            if (rent == null) {
                em.remove(house);
            } else if (rent.getCheckOut().isBefore(today)) {
                em.remove(rent);
                em.remove(house);
            } else {
                em.getTransaction().rollback();
                em.close();
                return "Owner has active rent";
            }
        }

        em.remove(owner);
        em.getTransaction().commit();
        em.close();
        return "Owner deleted";
    }

    @Override
    public List<Owner> getOwnersByAgency(Long agencyId) {
        EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();
        List<Owner> owners = em.createQuery(
                "select o from Owner o join o.agency a where a.id = :id",
                Owner.class
        ).setParameter("id", agencyId).getResultList();
        em.close();
        return owners;
    }

    @Override
    public List<Object[]> getOwnerNamesAndAges() {
        EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();
        List<Object[]> result = em.createQuery(
                "select o.firstname, (year(current_date) - year(o.dateOfBirth)) from Owner o",
                Object[].class
        ).getResultList();
        em.close();
        return result;
    }
}
