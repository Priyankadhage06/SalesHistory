package com.saleshistory.serviceImpl;

import com.saleshistory.entity.Customer;
import com.saleshistory.repository.CustomerRepository;
import com.saleshistory.serviceDao.CustomerServiceDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerServiceDao {

    @Autowired
    private CustomerRepository customerRepository;
    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public void deleteCustomers(Integer id) {
        customerRepository.deleteById(id);
    }

    @Override
    public List<Customer> getCustomerByFirstName(String firstname) {
        return customerRepository.findByCustomerFirstName(firstname);
    }

    @Override
    public List<Customer> getCustomersByCity(String city) {
        return customerRepository.findByCustomerCity(city);
    }

    @Override
    public List<Customer> getByCustomerByIncomeLevel(String income) {
        return customerRepository.findByCustomerIncomeLevel(income);
    }

    @Override
    public List<Customer> findByCustomerCreditLimitBetween(int minLimit, int maxLimit) {
        if (minLimit < 0 || maxLimit < 0 || minLimit > maxLimit) {
            throw new IllegalArgumentException("Invalid credit limit range");
        }
        List<Customer> customers = customerRepository.findByCustomerCreditLimitBetween(minLimit, maxLimit);
        return customers;
    }

    @Override
    public void updateCreditLimit(int customerId, int creditLimit) {
        Customer customer = customerRepository.getReferenceById(customerId);
        customer.setCustomerCreditLimit(creditLimit);
    }

    @Override
    public Optional<Customer> getById(Integer id) {
        return customerRepository.findById(id);
    }

}
