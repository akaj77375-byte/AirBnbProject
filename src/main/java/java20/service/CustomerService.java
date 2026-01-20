package java20.service;

import java20.entity.Customer;

import java.time.LocalDate;
import java.util.List;

public interface CustomerService {
    String saveCustomer(Customer customer);

    String saveCustomerWithRent(
            Customer customer,
            Long houseId,
            Long agencyId,
            LocalDate checkIn,
            LocalDate checkOut
    );
    String rentHouse(
            Long customerId,
            Long houseId,
            Long agencyId,
            LocalDate checkIn,
            LocalDate checkOut
    );
    Customer getById(Long id);

    List<Customer> getAll();
    String updateCustomer(Long id, Customer newCustomer);

    String deleteCustomer(Long customerId);
}
