package com.koushik.crm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.koushik.crm_project.entity.Customer;
import com.koushik.crm_project.service.CustomerService;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    @GetMapping("/list")
    public String listCustomers(Model theModel) {
        List<Customer> theCustomers = customerService.getCustomers();
        theModel.addAttribute("customers", theCustomers);
        return "list-customers";
    }
    
    // --- NEW METHOD 1: Show the form for adding a customer ---
    @GetMapping("/showFormForAdd")
    public String showFormForAdd(Model theModel) {
        
        // Create a new Customer object to bind form data
        Customer theCustomer = new Customer();
        
        theModel.addAttribute("customer", theCustomer);
        
        return "customer-form";
    }
    
    // --- NEW METHOD 2: Process the form and save the customer ---
    @PostMapping("/saveCustomer")
    public String saveCustomer(@ModelAttribute("customer") Customer theCustomer) {
        
        // Save the customer using our service
        customerService.saveCustomer(theCustomer);
        
        // Redirect back to the customer list page
        return "redirect:/customer/list";
    }
}

