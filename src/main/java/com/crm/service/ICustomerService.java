package com.crm.service;

import com.crm.enity.Customer;

import java.util.List;

public interface ICustomerService {
    public List<Customer> getAllCustomers();
    public void addCustomer(Customer customer);
    public  String deleteCustomer(Long id);
    public Customer getCustomerById(Long id);
}
