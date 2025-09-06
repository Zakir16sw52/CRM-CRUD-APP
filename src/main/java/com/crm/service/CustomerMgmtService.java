package com.crm.service;

import com.crm.dao.ICustomerRepo;
import com.crm.enity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
        Optional<Customer> opt = repo.findById(id);
        opt.ifPresent(customer ->{ repo.delete(customer);
        });
        opt.orElseThrow(()->new RuntimeException("Customer not found"));
        return "Customer deleted successfully";

    }

    @Override
    public Customer getCustomerById(Long id) {
         Optional<Customer> opt=repo.findById(id);
         return opt.orElse(null);
    }
}
