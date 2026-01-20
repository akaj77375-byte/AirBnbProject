package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.dao.CustomerDao;
import java20.entity.Agency;
import java20.entity.Customer;
import java20.entity.House;
import java20.entity.RentInfo;
import org.hibernate.HibernateException;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class CustomerDaoImpl implements CustomerDao {
EntityManager em= HibernateConfig.getEntityManagerFactory().createEntityManager();
    @Override
    public String saveCustomer(Customer customer) {
        try {
            em.getTransaction().begin();
            em.persist(customer);
            em.getTransaction().commit();
        }catch (HibernateException e){
            System.out.println(e.getMessage());
        }finally {
            em.close();
        }
        return "";
    }

    @Override
    public String saveCustomerWithRent(Customer customer, Long houseId, Long agencyId, LocalDate checkIn, LocalDate checkOut) {
        try {
            em.getTransaction().begin();

            House house = em.find(House.class, houseId);
            Agency agency = em.find(Agency.class, agencyId);

            RentInfo rentInfo = new RentInfo();
            rentInfo.setCustomer(customer);
            rentInfo.setHouse(house);
            rentInfo.setAgency(agency);
            rentInfo.setCheckin(checkIn);
            rentInfo.setCheckOut(checkOut);

            customer.getRentInfos().add(rentInfo);

            em.persist(customer);
            em.getTransaction().commit();

            return "Customer created with rent";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Error";
        } finally {
            em.close();
        }
    }

    @Override
    public String rentHouse(Long customerId, Long houseId, Long agencyId, LocalDate checkIn, LocalDate checkOut) {
        try {
            em.getTransaction().begin();

            Customer customer = em.find(Customer.class, customerId);
            House house = em.find(House.class, houseId);
            Agency agency = em.find(Agency.class, agencyId);

            if (customer == null || house == null || agency == null) {
                em.getTransaction().rollback();
                return "Customer / House / Agency not found";
            }

            RentInfo rentInfo = new RentInfo();
            rentInfo.setCustomer(customer);
            rentInfo.setHouse(house);
            rentInfo.setAgency(agency);
            rentInfo.setCheckin(checkIn);
            rentInfo.setCheckOut(checkOut);

            customer.getRentInfos().add(rentInfo);

            em.getTransaction().commit();
            return "House rented successfully";

        } catch (Exception e) {
            em.getTransaction().rollback();
            return "Error while renting house";
        } finally {
            em.close();
        }
    }

    @Override
    public Customer getById(Long id) {
        Customer customer=em.find(Customer.class,id);
        em.close();
        return customer;
    }

    @Override
    public List<Customer> getAll() {
        List<Customer>customers=em.createQuery("from Customer ", Customer.class).getResultList();
        em.close();
        return customers;
    }

    @Override
    public String updateCustomer(Long id, Customer newCustomer) {
        try {
            em.getTransaction().begin();
           Customer customer= em.find(Customer.class,id);
            if (customer!=null){
                customer.setFirstname(newCustomer.getFirstname());
                customer.setLastname(newCustomer.getLastname());
                customer.setEmail(newCustomer.getNationality());
                customer.setGender(newCustomer.getGender());
                customer.setDateOfBirth(newCustomer.getDateOfBirth());
                customer.setFamilyStatus(newCustomer.getFamilyStatus());
                customer.setRentInfos(newCustomer.getRentInfos());
            }
        }catch (HibernateException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return "";
    }

    @Override
    public String deleteCustomer(Long customerId) {
        try {
            em.getTransaction().begin();

            Agency agency = em.find(Agency.class, customerId);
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
