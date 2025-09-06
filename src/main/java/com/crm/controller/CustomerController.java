package com.crm.controller;

import com.crm.enity.Customer;
import com.crm.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    ICustomerService service;

  @GetMapping("/home")
    public String homePage(Map<String,Object> model){
    List<Customer> customers= service.getAllCustomers();
        model.put("customers",customers);
      return "home";
    }
    @GetMapping("/add")
    public String addCustomerForm(@ModelAttribute("customer") Customer customer, Map<String,Object> model){
        model.put("customer",customer);
        System.out.println(customer);
        return "add_customer";
    }

    @PostMapping("/add")
    public String addCustomer(@ModelAttribute("customer") Customer customer, Map<String,Object> model){
        System.out.println("customer="+customer);
        service.addCustomer(customer);
        return "redirect:/customer/home";
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Map<String,Object> model){
      Customer customer= service.getCustomerById(id);
      model.put("customer",customer);
      return "/add_customer";
    }

    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable("id") Long id){
        service.deleteCustomer(id);
        return "redirect:/customer/home";
    }

}
