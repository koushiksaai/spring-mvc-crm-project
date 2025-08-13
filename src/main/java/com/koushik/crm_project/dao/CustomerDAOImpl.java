package com.koushik.crm_project.dao;

import com.koushik.crm_project.entity.Customer;
import java.util.List; // Corrected the import from java.util.* to be more specific
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerDAOImpl implements CustomerDAO { // <--- FIX IS HERE

    // need to inject the session factory
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Customer> getCustomers() {
        
        // get the current hibernate session
        Session currentSession = sessionFactory.getCurrentSession();
                
        // create a query and add sorting by last name
        Query<Customer> theQuery = 
                currentSession.createQuery("from Customer order by lastName", Customer.class); // <--- IMPROVEMENT IS HERE
        
        // execute query and get result list
        List<Customer> customers = theQuery.getResultList();
                
        // return the results        
        return customers;
    }

    @Override
    public void saveCustomer(Customer theCustomer) {

        // get current hibernate session
        Session currentSession = sessionFactory.getCurrentSession();
        
        // save or update the customer
        currentSession.saveOrUpdate(theCustomer);
        
    }

    @Override
    public Customer getCustomer(int theId) {
        
        Session currentSession = sessionFactory.getCurrentSession();

        // now retrieve/read from database using the primary key
        Customer theCustomer = currentSession.get(Customer.class, theId);
        
        return theCustomer;
        
    }

    @Override
    public void deleteCustomer(int theId) {
        Session currentSession = sessionFactory.getCurrentSession();

        //delete obj with primary key
        Query theQuery = currentSession.createQuery("delete from Customer where id=:customerId");
        theQuery.setParameter("customerId", theId);
        
        theQuery.executeUpdate();
    }
}