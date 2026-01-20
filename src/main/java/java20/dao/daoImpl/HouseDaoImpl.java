package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.dao.HouseDao;
import java20.entity.House;
import java20.entity.Owner;
import java20.entity.RentInfo;
import org.hibernate.HibernateException;

import java.time.LocalDate;
import java.util.List;

public class HouseDaoImpl implements HouseDao {
    EntityManager em= HibernateConfig.getEntityManagerFactory().createEntityManager();
    @Override
    public String saveHouse(House house, Long ownerId) {
        try{
            em.getTransaction().begin();

            Owner owner = em.find(Owner.class, ownerId);
            house.setOwner(owner);

            em.persist(house);
            em.getTransaction().commit();

            return "House saved";
        }catch(HibernateException e){
            System.out.println(e.getMessage());
        }
        return "";
    }

    @Override
    public House getById(Long id) {
        House house=em.find(House.class,id);
        em.close();
        return house;
    }

    @Override
    public List<House> getAll() {
        List<House>houses=em.createQuery("FROM House ", House.class).getResultList();
        em.close();
        return houses;
    }

    @Override
    public String deleteHouse(Long houseId) {
        try {
            em.getTransaction().begin();

            House house = em.find(House.class, houseId);
            if (house == null) return "House not found";


            RentInfo rentInfo = em.createQuery(
                            "select r from RentInfo r where r.house.id = :houseId",
                            RentInfo.class
                    ).setParameter("houseId", houseId)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);


            if (rentInfo == null) {
                em.remove(house); // address удалится через Cascade.ALL
                em.getTransaction().commit();
                return "House deleted (no rent)";
            }


            LocalDate today = LocalDate.now();

            if (rentInfo.getCheckOut().isBefore(today)) {
                em.remove(rentInfo); // ❗ вручную
                em.remove(house);
                em.getTransaction().commit();
                return "House and rent info deleted (rent expired)";
            } else {
                em.getTransaction().rollback();
                return "House has active rent, cannot delete";
            }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            return "Error while deleting house";
        } finally {
            em.close();
        }

    }

    @Override
    public List<House> getHousesByRegion(String region) {
        return em.createQuery(
                        "select h from House h where h.address.region = :region",
                        House.class
                ).setParameter("region", region)
                .getResultList();
    }

    @Override
    public List<House> getHousesByAgency(Long agencyId) {
        return em.createQuery(
                        "select r.house from RentInfo r where r.agency.id = :agencyId",
                        House.class
                ).setParameter("agencyId", agencyId)
                .getResultList();
    }

    @Override
    public List<House> getHousesByOwner(Long ownerId) {
        return em.createQuery(
                        "select h from House h where h.owner.id = :ownerId",
                        House.class
                ).setParameter("ownerId", ownerId)
                .getResultList();
    }

    @Override
    public List<House> getHousesByCheckInBetween(LocalDate start, LocalDate end) {
        return em.createQuery(
                        "select r.house from RentInfo r " +
                                "where r.checkin between :start and :end",
                        House.class
                ).setParameter("start", start)
                .setParameter("end", end)
                .getResultList();
    }
}
