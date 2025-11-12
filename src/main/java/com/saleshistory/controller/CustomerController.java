package com.saleshistory.controller;

import com.saleshistory.entity.Customer;
import com.saleshistory.exception.NotFoundException;
import com.saleshistory.serviceImpl.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/api/v1/customers")
public class CustomerController {

    @Autowired
    private CustomerServiceImpl customerService;

    @GetMapping("{id}")
    public Optional<Customer> getById(@PathVariable(value = "id") int id){
        if(customerService.getAllCustomers().isEmpty()){
            throw new NotFoundException("Customers not found with" + id + "id" );
        }
        return customerService.getById(id);
    }

    @GetMapping
    public List<Customer> getAll(){
        if(customerService.getAllCustomers().isEmpty()){
            throw new NotFoundException("Customers not found");
        }else {
            return customerService.getAllCustomers();
        }
    }


    @PostMapping
    public String addCustomer(@RequestBody Customer customer){
        if(customerService.getById(customer.getCustomerId()).isPresent()){
            return String.valueOf(new ResponseEntity<>("Customer with Id "+ customer.getCustomerId() + "already exist", HttpStatus.ALREADY_REPORTED));
        }else {
            customerService.saveCustomer(customer);
            return "Record Created Successfully";
        }
    }

    @PutMapping("")
    public String updateCustomer(@RequestBody Customer customer){
        Customer c = customerService.updateCustomer(customer);
        if(c == null){
            throw new IllegalArgumentException("Record updation failed");
        }else {
            return "Record Updated Successfully";
        }
    }

    @DeleteMapping("{id}")
    public String deleteCustomerById(@PathVariable(value = "id") int id){
        if(customerService.getById(id).isEmpty()){
            return String.valueOf(new ResponseEntity<>("Customer with Id "+ id + " does not exist", HttpStatus.NOT_FOUND));
        }else {
            customerService.deleteCustomers(id);
            return "Record deleted Successfully";
        }
    }

    @GetMapping("/firstname/{firstname}")
    public List<Customer> getCustomerByFirstName(@PathVariable("firstname") String firstName) {
        if (customerService.getCustomerByFirstName(firstName).isEmpty()) {
            throw new NotFoundException("Cannot find customer with this FirstName");
        } else {
            return customerService.getCustomerByFirstName(firstName);
        }
    }

    @GetMapping("/city/{city}")
    public List<Customer> getCustomerByCity(@PathVariable("city") String city){
        if(city.isBlank() || city.isEmpty()){
            throw new IllegalArgumentException("Insert the correct city name");
        } else if(customerService.getCustomersByCity(city).isEmpty()){
            throw  new NotFoundException("Cannot find customer in this city");
        }else {
            return customerService.getCustomersByCity(city);
        }
    }

    @GetMapping("/income/{income}")
    public  List<Customer> getCustomerByIncome(@PathVariable("income") String IncomeLevel){
        if(customerService.getByCustomerByIncomeLevel(IncomeLevel).isEmpty()){
            throw new NotFoundException("Cannot find Customer with this income Level");
        }else {
            return customerService.getByCustomerByIncomeLevel(IncomeLevel);
        }
    }

    @GetMapping("/limit/creditlimit")
    public List<Customer> searchCustomersByCreditLimit(@RequestParam("minLimit") int minLimit, @RequestParam("maxLimit") int maxLimit) {
        List<Customer> customers = customerService.findByCustomerCreditLimitBetween(maxLimit,maxLimit);

        if(minLimit > maxLimit){
            throw new IllegalArgumentException("Wrong credit limit");
        }else if (customers.isEmpty()) {
            throw new NotFoundException("No customer in this credit limit range");
        } else {
            return customers;
        }

    }

    @PutMapping("/{customerId}/creditlimit")
    public String updateCreditLimit(@PathVariable("customerId") int customerId, @RequestParam("creditLimit") int creditLimit){
        customerService.updateCreditLimit(customerId,creditLimit);
        return "Customer credit limit updated successfully.";
    }


}
