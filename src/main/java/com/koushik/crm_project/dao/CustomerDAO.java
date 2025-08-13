package com.koushik.crm_project.dao;

import java.util.List;

import com.koushik.crm_project.entity.Customer;

public interface CustomerDAO {

	public List<Customer> getCustomers();

	public void saveCustomer(Customer theCustomer);

	public Customer getCustomer(int theId);

	public void deleteCustomer(int theId);

	//public void saveCustomer(Customer theCustomer);

	//public void saveCustomer(Customer theCustomer);
}
