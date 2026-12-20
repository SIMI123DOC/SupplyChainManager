
package com.hexaware.service.impl;

import com.hexaware.dao.CustomerDAO;
import com.hexaware.model.Customer;
import com.hexaware.service.CustomerService;

import java.sql.SQLException;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    public void addCustomer(Customer customer) throws SQLException {

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null!");
        }

        if (customer.getCustomerName() == null
                || customer.getCustomerName().isBlank()) {
            throw new IllegalArgumentException(
                    "Customer name is required!");
        }

        if (customer.getEmail() == null
                || customer.getEmail().isBlank()) {
            throw new IllegalArgumentException(
                    "Customer email is required!");
        }

        customerDAO.addCustomer(customer);

        System.out.println("Customer added successfully!");
    }

    @Override
    public Customer getCustomerById(int customerId)
            throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID!");
        }

        return customerDAO.getCustomerById(customerId);
    }

    @Override
    public List<Customer> getAllCustomers()
            throws SQLException {

        return customerDAO.getAllCustomers();
    }
}
