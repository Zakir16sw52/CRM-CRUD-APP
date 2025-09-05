package com.crm.service;

import com.crm.dao.ICustomerRepo;
import com.crm.enity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerMgmtService implements ICustomerService{

    @Autowired
    ICustomerRepo repo;

    @Override


    public List<Customer> getAllCustomers() {
       return repo.findAll();
    }

    @Override
    public void addCustomer(Customer customer) {
        repo.save(customer);
    }

    @Override
    public String deleteCustomer(Long id) {
        return "";
    }

    @Override
    public Customer getCustomerById(Long id) {
        return null;
    }
}
