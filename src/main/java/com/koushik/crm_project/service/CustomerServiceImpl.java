package com.koushik.crm_project.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.koushik.crm_project.dao.CustomerDAO;
import com.koushik.crm_project.entity.Customer;

@Service
public class CustomerServiceImpl implements CustomerService {

    // Need to inject the Customer DAO
    @Autowired
    private CustomerDAO customerDAO;

    @Override
    @Transactional
    public List<Customer> getCustomers() {
        // Delegate the call to the DAO
        return customerDAO.getCustomers();
    }

    @Override
    @Transactional
    public void saveCustomer(Customer theCustomer) {
        // Delegate the call to the DAO
        customerDAO.saveCustomer(theCustomer);
    }

    @Override
    @Transactional
    public Customer getCustomer(int theId) {
        // Delegate the call to the DAO
        return customerDAO.getCustomer(theId);
    }

    @Override
    @Transactional
    public void deleteCustomer(int theId) {
        // Delegate the call to the DAO
        customerDAO.deleteCustomer(theId);
    }
}

