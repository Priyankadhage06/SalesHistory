package com.saleshistory.repository;

import com.saleshistory.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {


    List<Customer> findByCustomerFirstName(String customerFirstName);
    List<Customer> findByCustomerCity(String customerCity);
    List<Customer> findByCustomerIncomeLevel(String customerIncomeLevel);
    List<Customer> findByCustomerCreditLimitBetween(int minLimit, int maxLimit);

    Customer findById(int id);
}
