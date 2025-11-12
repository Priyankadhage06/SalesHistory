package com.saleshistory.serviceDao;

import com.saleshistory.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerServiceDao {

    public List<Customer> getAllCustomers();
    public Customer saveCustomer(Customer customer);
    public Customer updateCustomer(Customer customer);
    public void deleteCustomers(Integer id);
    public List<Customer> getCustomerByFirstName(String Firstname);
    public List<Customer> getCustomersByCity(String City);
    public List<Customer> getByCustomerByIncomeLevel(String income);
    public List<Customer> findByCustomerCreditLimitBetween(int minLimit, int maxLimit);
    public void updateCreditLimit(int customerId, int creditLimit);
    public Optional<Customer> getById(Integer id);

}
