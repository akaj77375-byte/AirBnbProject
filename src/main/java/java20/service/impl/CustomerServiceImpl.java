package java20.service.impl;

import java20.dao.CustomerDao;
import java20.dao.daoImpl.CustomerDaoImpl;
import java20.entity.Customer;
import java20.service.CustomerService;

import java.time.LocalDate;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {
    CustomerDao customerDao=new CustomerDaoImpl();
    @Override
    public String saveCustomer(Customer customer) {
        return customerDao.saveCustomer(customer);
    }

    @Override
    public String saveCustomerWithRent(Customer customer, Long houseId, Long agencyId, LocalDate checkIn, LocalDate checkOut) {
        return customerDao.saveCustomerWithRent(customer,houseId,agencyId,checkIn,checkOut);
    }

    @Override
    public String rentHouse(Long customerId, Long houseId, Long agencyId, LocalDate checkIn, LocalDate checkOut) {
        return customerDao.rentHouse(customerId,houseId,agencyId,checkIn,checkOut);
    }

    @Override
    public Customer getById(Long id) {
        return customerDao.getById(id);
    }

    @Override
    public List<Customer> getAll() {
        return getAll();
    }

    @Override
    public String updateCustomer(Long id, Customer newCustomer) {
        return updateCustomer(id,newCustomer);
    }

    @Override
    public String deleteCustomer(Long customerId) {
        return "";
    }
}
