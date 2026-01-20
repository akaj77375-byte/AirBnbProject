package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.dao.AddressDao;
import java20.entity.Address;
import java20.entity.Agency;
import org.hibernate.HibernateException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AddressDaoImpl implements AddressDao {
    EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();
    @Override
    public List<Address> getAll() {
        List<Address>addresses=em.createQuery("FROM Address ",Address.class).getResultList();
        em.close();
        return addresses;
    }

    @Override
    public Address getById(Long id) {
        Address address=em.find(Address.class,id);
        em.close();
        return address;
    }

    @Override
    public String update(Long id, Address newAddress) {
        try {
            em.getTransaction().begin();
            Address address = em.find(Address.class, id);
            if (address != null) {
                address.setStreet(newAddress.getStreet());
                address.setCity(newAddress.getCity());
                address.setRegion(newAddress.getRegion());
                em.merge(address);
                em.getTransaction().commit();
                return "Address updated successfully";
            } else {
                return "Address not found";
            }
        } catch (HibernateException e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    @Override
    public Map<Address, List<Agency>> getAddressesWithAgencies() {
        List<Agency>agencies=em.createQuery("SELECT a FROM Agency a JOIN FETCH a.address ",Agency.class).getResultList();
        em.close();
        return agencies.stream()
                .collect(Collectors.groupingBy(Agency::getAddress));
    }

    @Override
    public Long countAgenciesByCity(String city) {
Long count=em.createQuery("SELECT COUNT(a) FROM Agency a WHERE a.address.city = :city",Long.class).setParameter("city",city).getSingleResult();
em.close();
        return count;
    }

    @Override
    public Map<String, List<Agency>>  groupByRegion(){

        List<Agency> agencies = em.createQuery(
                "SELECT a FROM Agency a JOIN FETCH a.address",
                Agency.class
        ).getResultList();

        em.close();

        return agencies.stream()
                .collect(Collectors.groupingBy(
                        a -> a.getAddress().getRegion()
                ));
    }
}
